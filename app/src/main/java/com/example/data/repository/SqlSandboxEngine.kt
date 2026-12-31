package com.example.data.repository

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

data class SqlTableSchema(
    val tableName: String,
    val columns: List<String>,
    val rowCount: Int,
)

data class SqlExecutionResult(
    val query: String,
    val success: Boolean,
    val columns: List<String> = emptyList(),
    val rows: List<List<String>> = emptyList(),
    val message: String,
    val elapsedMs: Long,
    val tables: List<SqlTableSchema> = emptyList(),
)

/**
 * REAL sandboxed SQLite query engine backed by Android's built-in SQLiteDatabase.
 * Completely isolated from the app's internal Room database.
 */
class SqlSandboxEngine(context: Context) {
    private val helper = SandboxHelper(context.applicationContext)

    suspend fun getSchema(): List<SqlTableSchema> = withContext(Dispatchers.IO) {
        readSchema(helper.readableDatabase)
    }

    suspend fun execute(rawSql: String): SqlExecutionResult = withContext(Dispatchers.IO) {
        val cleaned = rawSql.trim().trimEnd(';').trim()
        if (cleaned.isEmpty()) {
            return@withContext SqlExecutionResult(
                query = rawSql,
                success = false,
                message = "اكتب استعلام SQL أولاً حتى ننفذه إلك على قاعدة البيانات التجريبية.",
                elapsedMs = 0L,
                tables = readSchema(helper.readableDatabase),
            )
        }
        val db = helper.writableDatabase
        val start = System.nanoTime()
        return@withContext try {
            val upper = cleaned.uppercase()
            val isReadQuery = upper.startsWith("SELECT") ||
                upper.startsWith("PRAGMA") ||
                upper.startsWith("WITH") ||
                upper.startsWith("EXPLAIN")

            if (isReadQuery) {
                db.rawQuery(cleaned, null).use { cursor ->
                    val cols = cursor.columnNames.toList()
                    val rows = mutableListOf<List<String>>()
                    var count = 0
                    while (cursor.moveToNext() && count < 200) {
                        rows.add(cols.indices.map { idx ->
                            if (cursor.isNull(idx)) "NULL" else cursor.getString(idx) ?: ""
                        })
                        count++
                    }
                    val elapsed = (System.nanoTime() - start) / 1_000_000L
                    SqlExecutionResult(
                        query = rawSql,
                        success = true,
                        columns = cols,
                        rows = rows,
                        message = "تم تنفيذ الاستعلام الحقيقي بنجاح — رجّع ${rows.size} صف خلال ${elapsed}ms.",
                        elapsedMs = elapsed,
                        tables = readSchema(db),
                    )
                }
            } else {
                db.execSQL(cleaned)
                val elapsed = (System.nanoTime() - start) / 1_000_000L
                val changes = db.compileStatement("SELECT changes()").simpleQueryForLong()
                SqlExecutionResult(
                    query = rawSql,
                    success = true,
                    message = "تم تنفيذ الأمر بنجاح (${changes} صف متأثر) خلال ${elapsed}ms.",
                    elapsedMs = elapsed,
                    tables = readSchema(db),
                )
            }
        } catch (e: Exception) {
            val elapsed = (System.nanoTime() - start) / 1_000_000L
            SqlExecutionResult(
                query = rawSql,
                success = false,
                message = "خطأ في استعلام SQLite: ${e.localizedMessage ?: "صيغة غير صحيحة"}",
                elapsedMs = elapsed,
                tables = runCatching { readSchema(db) }.getOrDefault(emptyList()),
            )
        }
    }

    suspend fun resetSandbox(): SqlExecutionResult = withContext(Dispatchers.IO) {
        val db = helper.writableDatabase
        helper.resetTables(db)
        SqlExecutionResult(
            query = "-- RESET SANDBOX",
            success = true,
            message = "تم إعادة ضبط قاعدة البيانات التجريبية للوضع الافتراضي مع جميع الجداول.",
            elapsedMs = 0L,
            tables = readSchema(db),
        )
    }

    private fun readSchema(db: SQLiteDatabase): List<SqlTableSchema> {
        val tableNames = mutableListOf<String>()
        db.rawQuery(
            "SELECT name FROM sqlite_master WHERE type='table' AND name NOT LIKE 'sqlite_%' AND name NOT LIKE 'android_%' ORDER BY name",
            null,
        ).use { cursor ->
            while (cursor.moveToNext()) {
                tableNames.add(cursor.getString(0))
            }
        }
        return tableNames.map { name ->
            val cols = mutableListOf<String>()
            db.rawQuery("PRAGMA table_info(`$name`)", null).use { c ->
                while (c.moveToNext()) {
                    cols.add("${c.getString(1)} (${c.getString(2)})")
                }
            }
            val rowCount = runCatching {
                db.compileStatement("SELECT COUNT(*) FROM `$name`").simpleQueryForLong().toInt()
            }.getOrDefault(0)
            SqlTableSchema(tableName = name, columns = cols, rowCount = rowCount)
        }
    }

    private class SandboxHelper(context: Context) :
        SQLiteOpenHelper(context, "iraqi_sql_sandbox.db", null, 1) {

        override fun onCreate(db: SQLiteDatabase) {
            seedTables(db)
        }

        override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
            resetTables(db)
        }

        fun resetTables(db: SQLiteDatabase) {
            val existing = mutableListOf<String>()
            db.rawQuery(
                "SELECT name FROM sqlite_master WHERE type='table' AND name NOT LIKE 'sqlite_%'",
                null,
            ).use { cursor ->
                while (cursor.moveToNext()) existing.add(cursor.getString(0))
            }
            db.execSQL("PRAGMA foreign_keys = OFF")
            existing.forEach { db.execSQL("DROP TABLE IF EXISTS `$it`") }
            db.execSQL("PRAGMA foreign_keys = ON")
            seedTables(db)
        }

        private fun seedTables(db: SQLiteDatabase) {
            db.execSQL(
                """
                CREATE TABLE students (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    full_name TEXT NOT NULL,
                    city TEXT NOT NULL,
                    level TEXT NOT NULL,
                    xp INTEGER NOT NULL DEFAULT 0
                )
                """.trimIndent()
            )
            db.execSQL(
                """
                CREATE TABLE courses (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    title TEXT NOT NULL,
                    language TEXT NOT NULL,
                    difficulty TEXT NOT NULL,
                    hours INTEGER NOT NULL
                )
                """.trimIndent()
            )
            db.execSQL(
                """
                CREATE TABLE enrollments (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    student_id INTEGER NOT NULL,
                    course_id INTEGER NOT NULL,
                    progress_pct INTEGER NOT NULL DEFAULT 0,
                    FOREIGN KEY(student_id) REFERENCES students(id),
                    FOREIGN KEY(course_id) REFERENCES courses(id)
                )
                """.trimIndent()
            )
            db.execSQL(
                """
                CREATE TABLE projects (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    title TEXT NOT NULL,
                    student_id INTEGER NOT NULL,
                    tech_stack TEXT NOT NULL,
                    stars INTEGER NOT NULL DEFAULT 0,
                    FOREIGN KEY(student_id) REFERENCES students(id)
                )
                """.trimIndent()
            )

            db.execSQL(
                """
                INSERT INTO students (full_name, city, level, xp) VALUES
                ('أحمد الكعبي', 'بغداد', 'متقدم', 2450),
                ('زينب الربيعي', 'البصرة', 'متوسط', 1680),
                ('مصطفى العاني', 'الموصل', 'مبتدئ', 720),
                ('نور الشمري', 'أربيل', 'متقدم', 2890),
                ('حيدر الخفاجي', 'النجف', 'متوسط', 1430),
                ('مريم الدليمي', 'كربلاء', 'مبتدئ', 950)
                """.trimIndent()
            )
            db.execSQL(
                """
                INSERT INTO courses (title, language, difficulty, hours) VALUES
                ('بايثون من الصفر للاحتراف', 'Python', 'مبتدئ', 24),
                ('تطوير أندرويد بـ Kotlin و Compose', 'Kotlin', 'متوسط', 36),
                ('قواعد البيانات وهندسة SQL', 'SQL', 'مبتدئ', 18),
                ('تطوير الويب الحديث بـ React', 'TypeScript', 'متوسط', 30),
                ('الأمن السيبراني الأخلاقي', 'Linux/Bash', 'متقدم', 40)
                """.trimIndent()
            )
            db.execSQL(
                """
                INSERT INTO enrollments (student_id, course_id, progress_pct) VALUES
                (1, 2, 92), (1, 3, 100), (2, 1, 78), (2, 4, 54),
                (3, 1, 35), (4, 5, 88), (4, 2, 95), (5, 3, 66), (6, 4, 42)
                """.trimIndent()
            )
            db.execSQL(
                """
                INSERT INTO projects (title, student_id, tech_stack, stars) VALUES
                ('نظام إدارة صيدلية بغداد', 1, 'Kotlin + Room', 48),
                ('لوحة تحليل بيانات الموانئ', 2, 'Python + SQL', 37),
                ('موقع سياحة إقليم كردستان', 4, 'TypeScript + React', 61),
                ('تطبيق متابعة المصاريف اليومية', 5, 'Flutter + SQLite', 29)
                """.trimIndent()
            )
        }
    }
}
