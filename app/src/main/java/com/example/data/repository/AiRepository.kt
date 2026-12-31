package com.example.data.repository

/**
 * Single AI boundary interface.
 * Because Firebase setup was declined by the user, this app MUST use a clearly labeled
 * placeholder implementation rather than embedding API keys or making direct REST calls.
 * When the user enables Firebase later, swap PlaceholderAiRepository for a Firebase.ai implementation.
 */
data class AiReply(
    val text: String,
    val isPlaceholder: Boolean = true,
)

interface AiRepository {
    suspend fun sendMessage(modeId: String, modeTitle: String, userPrompt: String): AiReply
}

class PlaceholderAiRepository : AiRepository {
    override suspend fun sendMessage(modeId: String, modeTitle: String, userPrompt: String): AiReply {
        val header = "⚠️ [رد تجريبي توضيحي — يتطلب تفعيل Firebase للربط الفعلي بـ Gemini]\n\n"
        val body = when (modeId) {
            "explainer" ->
                "يا هلا! لو چان مساعد Gemini مفعّل عبر Firebase چان حلل كودك سطر بسطر. كمثال توضيحي:\n" +
                    "• المتغير (Variable): مكان بالذاكرة نخزن بيه قيمة.\n" +
                    "• الشرط (if/else): يخلينا نتخذ قرار حسب القيمة.\n" +
                    "• الدالة (Function): تجمع خطوات متكررة باسم واحد.\n\n" +
                    "سؤالك چان: «$userPrompt»"

            "debugger" ->
                "نموذج توضيحي لمساعد كشف الأخطاء (Debugger):\n" +
                    "1. اتأكد من تطابق الأقواس {} و () — تكدر تستخدم أداة (فحص الكود) داخل الاستوديو هسه وتنطيك تحليل حقيقي!\n" +
                    "2. افحص قيم المتغيرات قبل الحلقة (Loop).\n" +
                    "3. راجع رسالة الخطأ (Stack Trace) وحدد رقم السطر.\n\n" +
                    "بعد تفعيل Firebase رح يحلل الكود الفعلي مالتك تلقائياً."

            "sql" ->
                "نموذج توضيحي لمساعد SQL:\n" +
                    "تكدر تجرب هذا الاستعلام مباشرةً داخل **مختبر SQLite الحقيقي** بالاستوديو:\n\n" +
                    "SELECT s.full_name, c.title, e.progress_pct\n" +
                    "FROM enrollments e\n" +
                    "JOIN students s ON s.id = e.student_id\n" +
                    "JOIN courses c ON c.id = e.course_id\n" +
                    "ORDER BY e.progress_pct DESC;\n\n" +
                    "طلبك چان: «$userPrompt»"

            "planner" ->
                "نموذج توضيحي لخطة المشروع:\n" +
                    "• المرحلة 1: تحديد المتطلبات (Requirements) وهيكل المجلدات.\n" +
                    "• المرحلة 2: بناء طبقة البيانات (Room / SQLite).\n" +
                    "• المرحلة 3: تصميم الواجهات بـ Jetpack Compose.\n" +
                    "• المرحلة 4: الاختبار (Unit Tests) وحفظ المشروع بالـ Portfolio.\n\n" +
                    "تكدر تولد هيكل مشروع كامل من «مولد المشاريع» بقسم أكثر!"

            "python" ->
                "نموذج توضيحي لمساعد Python:\n" +
                    "```python\ndef greet_iraqi(name):\n    return f\"يا هلا {name}، نورت عالم البرمجة!\"\n\nprint(greet_iraqi(\"مبرمج\"))\n```\n" +
                    "حتى تحصل ردود Gemini الحية وتحليل ملفاتك، فعّل Firebase من إعدادات المشروع."

            "java" ->
                "نموذج توضيحي لمساعد Java:\n" +
                    "بـ Java كل شي داخل Class، واستخدم ArrayList بدل المصفوفة الثابتة إذا العدد يتغير:\n" +
                    "`List<String> langs = List.of(\"Java\", \"Kotlin\", \"Python\");`\n" +
                    "لتحليل الكود الحقيقي بـ Gemini يحتاج تفعيل Firebase AI Logic."

            "web" ->
                "نموذج توضيحي لمساعد تطوير الويب:\n" +
                    "تكدر تكتب HTML + CSS + JavaScript وتعاين النتيجة **بشكل حقيقي وفوري** داخل تبويب **مختبر الويب** بالاستوديو!"

            "mobile" ->
                "نموذج توضيحي لمساعد تطبيقات الهاتف:\n" +
                    "بأندرويد الحديث اعتمد: Kotlin + Jetpack Compose + MVVM + StateFlow + Room أو Firestore.\n" +
                    "التفاصيل الكاملة موجودة بمسار مصنع تطبيقات الموبايل داخل الأكاديمية."

            "coach" ->
                "نموذج توضيحي لمدرب التعلم ($modeTitle):\n" +
                    "خطة مقترحة لهذا الأسبوع:\n" +
                    "• السبت – الاثنين: درسين أساسيات + اختبار.\n" +
                    "• الثلاثاء – الأربعاء: تمرين SQL حقيقي داخل المختبر.\n" +
                    "• الخميس: تحدي برمجي ومراجعة القاموس العراقي."

            else ->
                "وصلني سؤالك ضمن قسم **$modeTitle**: «$userPrompt»\n" +
                    "هذا رد تجريبي توضيحي فقط لأن ميزة Gemini الحيّة تتطلب تفعيل Firebase.\n" +
                    "بينما تفعّله، تكدر تستفيد من الـ 25 دورة لغة، ومختبر SQLite الحقيقي، ومعاينة الويب الحية، وفحص الكود داخل الاستوديو!"
        }
        return AiReply(text = header + body, isPlaceholder = true)
    }
}
