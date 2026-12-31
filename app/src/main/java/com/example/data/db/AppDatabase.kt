package com.example.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        LessonProgressEntity::class,
        StudioProjectEntity::class,
        ProjectSnapshotEntity::class,
        SqlHistoryEntity::class,
        AiChatMessageEntity::class,
        ChallengeAttemptEntity::class,
        MasteredTermEntity::class,
        UserProfileEntity::class,
    ],
    version = 1,
    exportSchema = false,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun lessonProgressDao(): LessonProgressDao
    abstract fun studioProjectDao(): StudioProjectDao
    abstract fun projectSnapshotDao(): ProjectSnapshotDao
    abstract fun sqlHistoryDao(): SqlHistoryDao
    abstract fun aiChatDao(): AiChatDao
    abstract fun challengeAttemptDao(): ChallengeAttemptDao
    abstract fun masteredTermDao(): MasteredTermDao
    abstract fun userProfileDao(): UserProfileDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "iraqi_code_universe.db",
                ).build().also { INSTANCE = it }
            }
        }
    }
}
