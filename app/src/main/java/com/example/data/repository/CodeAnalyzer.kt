package com.example.data.repository

data class CodeIssue(
    val line: Int,
    val severity: String, // "خطأ", "تحذير", "ملاحظة"
    val message: String,
)

data class CodeAnalysisReport(
    val totalLines: Int,
    val nonEmptyLines: Int,
    val commentLines: Int,
    val functionCount: Int,
    val classCount: Int,
    val bracketsBalanced: Boolean,
    val issues: List<CodeIssue>,
    val qualityScore: Int,
)

data class DiffLine(
    val lineNumber: Int,
    val type: DiffType,
    val text: String,
)

enum class DiffType { SAME, ADDED, REMOVED }

object CodeAnalyzer {

    fun analyze(code: String, language: String): CodeAnalysisReport {
        val lines = code.lines()
        val nonEmpty = lines.count { it.isNotBlank() }
        val comments = lines.count {
            val t = it.trim()
            t.startsWith("//") || t.startsWith("#") || t.startsWith("/*") || t.startsWith("*") || t.startsWith("--") || t.startsWith("<!--")
        }
        val fnRegex = Regex("""\b(fun|def|function|func|fn|sub|void|public|private)\b\s+[A-Za-z_][A-Za-z0-9_]*\s*\(""")
        val clsRegex = Regex("""\b(class|interface|object|struct|enum|record)\s+[A-Za-z_][A-Za-z0-9_]*""")
        val fnCount = lines.count { fnRegex.containsMatchIn(it) }
        val clsCount = lines.count { clsRegex.containsMatchIn(it) }

        val issues = mutableListOf<CodeIssue>()
        val stack = ArrayDeque<Pair<Char, Int>>()
        var inSingle = false
        var inDouble = false

        lines.forEachIndexed { idx, line ->
            val lineNo = idx + 1
            val trimmed = line.trim()

            // Skip pure comment lines for bracket matching
            val isComment = trimmed.startsWith("//") || trimmed.startsWith("#") || trimmed.startsWith("--")
            if (!isComment) {
                var prev = ' '
                for (ch in line) {
                    if (ch == '\'' && !inDouble && prev != '\\') inSingle = !inSingle
                    else if (ch == '"' && !inSingle && prev != '\\') inDouble = !inDouble
                    else if (!inSingle && !inDouble) {
                        when (ch) {
                            '(', '{', '[' -> stack.addLast(ch to lineNo)
                            ')', '}', ']' -> {
                                val expected = when (ch) {
                                    ')' -> '('
                                    '}' -> '{'
                                    else -> '['
                                }
                                if (stack.isEmpty() || stack.last().first != expected) {
                                    issues.add(
                                        CodeIssue(
                                            line = lineNo,
                                            severity = "خطأ",
                                            message = "قوس إغلاق غير متطابق '$ch' بالسطر $lineNo.",
                                        )
                                    )
                                } else {
                                    stack.removeLast()
                                }
                            }
                        }
                    }
                    prev = ch
                }
            }

            if (trimmed.contains("TODO", ignoreCase = true) || trimmed.contains("FIXME", ignoreCase = true)) {
                issues.add(CodeIssue(lineNo, "ملاحظة", "أكو مهمة معلقة (TODO/FIXME) تحتاج تكميل."))
            }
            if (Regex("""(password|api_key|secret|token)\s*=\s*["'][^"']+["']""", RegexOption.IGNORE_CASE).containsMatchIn(line)) {
                issues.add(CodeIssue(lineNo, "تحذير", "تجنّب كتابة المفاتيح أو كلمات المرور مباشرة داخل الكود (Hardcoded Secret)."))
            }
            if (line.length > 110) {
                issues.add(CodeIssue(lineNo, "ملاحظة", "السطر طويل (${line.length} حرف) — الأفضل تقسمه حتى يصير أسهل بالقراءة."))
            }
            if (language.equals("HTML", true) && trimmed.contains("<script", true) && trimmed.contains("eval(")) {
                issues.add(CodeIssue(lineNo, "تحذير", "استخدام eval() يشكل خطر أمني (XSS) — استخدم بدائل آمنة."))
            }
        }

        while (stack.isNotEmpty()) {
            val (open, lineNo) = stack.removeLast()
            issues.add(CodeIssue(lineNo, "خطأ", "القوس المفتوح '$open' بالسطر $lineNo ما مسدود."))
        }
        if (inDouble) {
            issues.add(CodeIssue(lines.size, "خطأ", "أكو علامة تنصيص مزدوجة (\") مفتوحة وما مسدودة."))
        }

        val errors = issues.count { it.severity == "خطأ" }
        val warnings = issues.count { it.severity == "تحذير" }
        val score = (100 - errors * 20 - warnings * 8 - if (comments == 0 && nonEmpty > 8) 6 else 0).coerceIn(10, 100)

        return CodeAnalysisReport(
            totalLines = lines.size,
            nonEmptyLines = nonEmpty,
            commentLines = comments,
            functionCount = fnCount,
            classCount = clsCount,
            bracketsBalanced = errors == 0,
            issues = issues,
            qualityScore = score,
        )
    }

    fun formatCode(code: String, language: String): String {
        val lines = code.lines()
        val isPython = language.equals("Python", ignoreCase = true)
        if (isPython) {
            return lines.joinToString("\n") { it.trimEnd() }.trim() + "\n"
        }
        var indent = 0
        val out = mutableListOf<String>()
        for (raw in lines) {
            val trimmed = raw.trim()
            if (trimmed.isEmpty()) {
                out.add("")
                continue
            }
            if (trimmed.startsWith("}") || trimmed.startsWith("]") || trimmed.startsWith(")") || trimmed.startsWith("</")) {
                indent = (indent - 1).coerceAtLeast(0)
            }
            out.add("    ".repeat(indent) + trimmed)
            val opens = trimmed.count { it == '{' } + (if (trimmed.startsWith("<") && !trimmed.startsWith("</") && !trimmed.startsWith("<!") && !trimmed.endsWith("/>") && !trimmed.contains("</")) 1 else 0)
            val closes = trimmed.count { it == '}' }
            indent = (indent + opens - closes).coerceAtLeast(0)
        }
        return out.joinToString("\n")
    }

    fun computeDiff(oldCode: String, newCode: String): List<DiffLine> {
        val a = oldCode.lines()
        val b = newCode.lines()
        val result = mutableListOf<DiffLine>()
        val maxLen = maxOf(a.size, b.size)
        for (i in 0 until maxLen) {
            val oldLine = a.getOrNull(i)
            val newLine = b.getOrNull(i)
            when {
                oldLine == newLine && oldLine != null -> result.add(DiffLine(i + 1, DiffType.SAME, oldLine))
                oldLine != null && newLine != null -> {
                    result.add(DiffLine(i + 1, DiffType.REMOVED, oldLine))
                    result.add(DiffLine(i + 1, DiffType.ADDED, newLine))
                }
                oldLine != null -> result.add(DiffLine(i + 1, DiffType.REMOVED, oldLine))
                newLine != null -> result.add(DiffLine(i + 1, DiffType.ADDED, newLine))
            }
        }
        return result
    }
}
