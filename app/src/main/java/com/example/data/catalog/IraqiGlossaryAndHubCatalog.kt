package com.example.data.catalog

import com.example.data.model.AiAssistantMode
import com.example.data.model.ChallengeItem
import com.example.data.model.IraqiTerm
import com.example.data.model.ProjectBlueprint
import com.example.data.model.QuizQuestion

val iraqiGlossaryTerms: List<IraqiTerm> = listOf(
    IraqiTerm(
        "var", "Variable", "المتغير", "أساسيات",
        "يعني مكان بالذاكرة نخزن بيه قيمة (رقم، نص، حالة) حتى نستخدمها أو نعدلها بعدين.",
        "مثل علبة مكتوب عليها اسمك وتحط بيها أغراضك.",
        "val city = \"Baghdad\"",
    ),
    IraqiTerm(
        "loop", "Loop", "الحلقة التكرارية", "أساسيات",
        "يعني نخلي البرنامج يكرر شغلة أكثر من مرة حسب شرط أو عدد محدد بدون ما نعيد كتابة الكود.",
        "مثل المؤقت اللي يدق كل يوم الصبح بنفس الوقت.",
        "for (i in 1..5) println(i)",
    ),
    IraqiTerm(
        "function", "Function", "الدالة", "أساسيات",
        "يعني مجموعة تعليمات نجمعها باسم واحد حتى نستخدمها وقت الحاجة بأي مكان بالكود.",
        "مثل زر تسخين المي بالغلاية؛ تضغطه يسوي كل الخطوات تلقائي.",
        "fun add(a: Int, b: Int) = a + b",
    ),
    IraqiTerm(
        "class", "Class & Object", "الصنف والكائن", "هندسة",
        "الـ Class هو المخطط الهندسي، والـ Object هو النسخة الحقيقية اللي نبنيها من هذا المخطط.",
        "مخطط البيت على الورق هو Class، والبيت المبني بالشارع هو Object.",
        "data class User(val name: String)",
    ),
    IraqiTerm(
        "api", "API", "واجهة برمجة التطبيقات", "ويب",
        "جسر يخلي تطبيقك يحچي ويّا سيرفر أو تطبيق ثاني وياخذ منه بيانات بشكل منظم.",
        "مثل النادل بالمطعم؛ ياخذ طلبك للمطبخ ويرجّعلك الأكل.",
        "GET /api/courses -> 200 OK (JSON)",
    ),
    IraqiTerm(
        "json", "JSON", "تنسيق البيانات JSON", "ويب",
        "طريقة خفيفة ومرتبة لكتابة البيانات على شكل مفتاح وقيمة يفهمها الإنسان والآلة.",
        "مثل بطاقة هوية مكتوب بيها الاسم: علي، المدينة: بغداد.",
        "{ \"name\": \"علي\", \"xp\": 1200 }",
    ),
    IraqiTerm(
        "db", "Database", "قاعدة البيانات", "بيانات",
        "مخزن منظم جداً يحفظ آلاف أو ملايين السجلات بحيث تبحث وتسترجع بسرعة عالية.",
        "مثل أرشيف مكتبة كبيرة مرتب بالرفوف والفهارس.",
        "SELECT * FROM students WHERE city = 'بغداد';",
    ),
    IraqiTerm(
        "pk", "Primary Key", "المفتاح الأساسي", "بيانات",
        "رقم أو رمز فريد لكل سجل بالجدول ما يتكرر أبداً حتى نميّزه عن غيره.",
        "مثل رقم البطاقة الوطنية الموحدة لكل شخص.",
        "id INTEGER PRIMARY KEY AUTOINCREMENT",
    ),
    IraqiTerm(
        "fk", "Foreign Key", "المفتاح الأجنبي", "بيانات",
        "عمود يربط سجل بهذا الجدول بسجل موجود بجدول ثاني حتى تبقى العلاقات صحيحة.",
        "مثل رقم الطالب المسجل بورقة الدورة حتى نعرف منو مسجل.",
        "FOREIGN KEY(student_id) REFERENCES students(id)",
    ),
    IraqiTerm(
        "git", "Git & Commit", "نظام إدارة النسخ", "سحابة",
        "آلة زمن لكودك! كل Commit يحفظ نسخة تقدر ترجع إلها إذا خرب شي بالمستقبل.",
        "مثل نقاط الحفظ (Checkpoints) بالألعاب.",
        "git commit -m \"Add Iraqi glossary\"",
    ),
    IraqiTerm(
        "async", "Async / Coroutine", "العمل غير المتزامن", "هندسة",
        "يخلي العمليات البطيئة (مثل النت أو قراءة ملف) تشتغل بالخلفية بدون ما تجمد شاشة المستخدم.",
        "مثل تخلّي الچاي عالنار وبنفس الوقت تجهز الفطور.",
        "viewModelScope.launch { loadCourses() }",
    ),
    IraqiTerm(
        "null", "Null Safety", "الحماية من القيم الفارغة", "موبايل",
        "ميزة بكوتلن ودارت وسويفت تجبرك تتأكد إن المتغير مو فارغ قبل لا تستخدمه حتى ما يطفي التطبيق.",
        "مثل تفحص الكوب قبل لا تصب بيه حتى ما ينسكب.",
        "val name = user?.name ?: \"ضيف\"",
    ),
    IraqiTerm(
        "encryption", "Encryption vs Hashing", "التشفير مقابل التجزئة", "أمن",
        "التشفير ينفك بمفتاح حتى نرجّع البيانات، أما Hashing باتجاه واحد نستخدمه لكلمات المرور.",
        "التشفير مثل قفل إله مفتاح، والـ Hash مثل بصمة الإصبع ما ترجع منها الصورة الأصلية.",
        "SHA-256 / Argon2 / AES-256",
    ),
    IraqiTerm(
        "docker", "Docker Container", "الحاوية البرمجية", "سحابة",
        "صندوق معزول يجمع تطبيقك ومكتباته وإعداداته حتى يشتغل بنفس الشكل على كل جهاز.",
        "مثل حاوية الشحن البحري؛ تحط بيها أي بضاعة وتنقلها بكل العالم بسهولة.",
        "docker run -p 8080:8080 my-app",
    ),
    IraqiTerm(
        "algorithm", "Algorithm", "الخوارزمية", "أساسيات",
        "خطوات مرتبة وواضحة ومحددة لحل مشكلة معينة بأقل وقت وذاكرة ممكنة.",
        "مثل وصفة طبخ خطوة بخطوة حتى يطلعلك نفس الطعم كل مرة.",
        "Binary Search -> O(log n)",
    ),
    IraqiTerm(
        "debug", "Debugging", "تصحيح الأخطاء", "هندسة",
        "عملية البحث عن سبب المشكلة بالكود خطوة بخطوة وإصلاحها بدل التخمين.",
        "مثل الطبيب يفحص الأعراض ويطلب تحليل قبل ما يكتب العلاج.",
        "Log.d(\"TAG\", \"value=\$x\")",
    ),
)

val dailyChallenges: List<ChallengeItem> = listOf(
    ChallengeItem(
        id = "ch_algo_1",
        title = "تحدي الخوارزميات اليومي",
        category = "خوارزميات",
        difficulty = "متوسط",
        xpReward = 150,
        durationMinutes = 5,
        descriptionIraqi = "اختبر فهمك لـ Big-O وهياكل البيانات السريعة.",
        questions = listOf(
            QuizQuestion("أسرع بحث في مصفوفة مرتّبة؟", listOf("Linear Search", "Binary Search", "Bubble Sort", "DFS"), 1, "Binary Search يشتغل بزمن O(log n)."),
            QuizQuestion("يا هيكل بيانات يشتغل بقاعدة LIFO (آخر داخل أول خارج)؟", listOf("Queue", "Stack", "LinkedList", "Heap"), 1, "الـ Stack مثل كومة صحون؛ آخر واحد تخليه هو أول واحد تاخذه."),
            QuizQuestion("متوسط وقت الوصول لعنصر داخل HashMap؟", listOf("O(n)", "O(n log n)", "O(1)", "O(n^2)"), 2, "HashMap تحسب مكان العنصر مباشرة بالـ Hash فالوصول O(1)."),
        ),
    ),
    ChallengeItem(
        id = "ch_sql_1",
        title = "مسابقة قواعد البيانات SQL",
        category = "قواعد البيانات",
        difficulty = "عملي",
        xpReward = 140,
        durationMinutes = 4,
        descriptionIraqi = "أسئلة سريعة على JOIN و GROUP BY وأمن الاستعلامات.",
        questions = listOf(
            QuizQuestion("شلون نحمي الاستعلام من SQL Injection؟", listOf("دمج النص مباشرة", "Parameterized Queries", "حذف WHERE", "تغيير اسم الجدول"), 1, "Prepared Statements تفصل الكود عن مدخلات المستخدم."),
            QuizQuestion("أي دالة تحسب عدد الصفوف في SQL؟", listOf("SUM()", "COUNT()", "TOTAL()", "SIZE()"), 1, "COUNT(*) يرجّع عدد الصفوف."),
            QuizQuestion("حتى نفلتر المجموعات بعد GROUP BY نستخدم:", listOf("WHERE", "ORDER BY", "HAVING", "LIMIT"), 2, "HAVING تفلتر بعد التجميع، أما WHERE قبل التجميع."),
        ),
    ),
    ChallengeItem(
        id = "ch_sec_1",
        title = "تحدي الأمن السيبراني الأخلاقي",
        category = "أمن سيبراني",
        difficulty = "مهم",
        xpReward = 160,
        durationMinutes = 5,
        descriptionIraqi = "قواعد الأمان الأساسية للمطورين لحماية التطبيقات والبيانات.",
        questions = listOf(
            QuizQuestion("شلون نخزن كلمة المرور بأمان بقاعدة البيانات؟", listOf("نص صريح", "Base64", "Hash بطيء ومملّح مثل Argon2/bcrypt", "بملف نصي"), 2, "التجزئة البطيئة مع Salt تمنع استرجاع كلمة المرور بسهولة."),
            QuizQuestion("أخطر نتيجة لاستخدام eval() على مدخلات المستخدم؟", listOf("تغيير لون الخط", "تنفيذ كود خبيث (XSS / RCE)", "زيادة سرعة الموقع", "ما بيها أي خطر"), 1, "eval ينفذ النص ككود حقيقي داخل النظام أو المتصفح."),
            QuizQuestion("ما هو مبدأ أقل صلاحية (Least Privilege)؟", listOf("كل مستخدم يأخذ صلاحية Admin", "إعطاء المستخدم أقل صلاحية تكفي لشغله فقط", "إغلاق التطبيق", "إخفاء الأزرار"), 1, "كل ما تقل الصلاحيات يقل الضرر إذا صار اختراق."),
        ),
    ),
    ChallengeItem(
        id = "ch_mobile_1",
        title = "سباق تطوير أندرويد و Compose",
        category = "موبايل",
        difficulty = "سرعة ودقة",
        xpReward = 130,
        durationMinutes = 4,
        descriptionIraqi = "اختبر مهاراتك بـ Kotlin و Jetpack Compose و Room.",
        questions = listOf(
            QuizQuestion("أفضل طريقة لمراقبة StateFlow داخل Compose بأمان؟", listOf("collectAsStateWithLifecycle()", "Thread.sleep()", "GlobalScope.launch", "runBlocking"), 0, "تحترم دورة حياة الشاشة وتوقف الاستهلاك بالخلفية."),
            QuizQuestion("يا أداة تحفظ البيانات المحلية كـ SQLite بكفاءة؟", listOf("Room Database", "Intent", "Toast", "Drawable"), 0, "Room طبقة حديثة وآمنة فوق SQLite وتدعم Flow و Coroutines."),
            QuizQuestion("صيغة الملف المفضلة لنشر التطبيق على Google Play؟", listOf("ZIP", "DOCX", "AAB", "TXT"), 2, "Android App Bundle (AAB) يقلل حجم التنزيل لكل جهاز."),
        ),
    ),
)

val projectBlueprints: List<ProjectBlueprint> = listOf(
    ProjectBlueprint(
        id = "bp_web_portfolio",
        title = "موقع بورتفوليو شخصي متجاوب",
        domain = "تطوير الويب",
        level = "مبتدئ",
        language = "HTML",
        ideaIraqi = "صفحة شخصية فخمة تعرض مهاراتك ومشاريعك ومعلومات التواصل بشكل متجاوب مع كل الشاشات — وتكدر تجربها وتعدلها مباشرة بمختبر الويب!",
        requirements = listOf("رأس صفحة مع اسمك وتخصصك", "قسم المهارات ببطاقات أنيقة", "قسم المشاريع مع أزرار تفاعلية", "زر تبديل وضع الألوان (Dark/Light)"),
        fileStructure = listOf("index.html", "styles.css", "app.js", "assets/avatar.png"),
        phases = listOf("1. بناء الهيكل بـ HTML5", "2. التنسيق والألوان بـ CSS Grid/Flex", "3. إضافة التفاعل بـ JavaScript", "4. المعاينة والاختبار داخل مختبر الويب"),
        testsChecklist = listOf("يتوافق مع شاشة الموبايل", "زر تغيير الوضع يشتغل فوراً", "لا توجد أخطاء بـ console"),
        starterCode = """
            <!DOCTYPE html>
            <html lang="ar" dir="rtl">
            <head>
              <meta charset="UTF-8" />
              <style>
                body { font-family: sans-serif; background: #070b14; color: #f1f5f9; margin: 0; padding: 20px; }
                .hero { background: linear-gradient(135deg, #0a3242, #151e33); padding: 24px; border-radius: 18px; border: 1px solid #22d3ee55; }
                h1 { margin: 0 0 8px; color: #22d3ee; }
                .badge { display: inline-block; background: #f59e0b22; color: #fbbf24; padding: 6px 12px; border-radius: 99px; margin: 4px 2px; font-size: 13px; }
                .card { background: #0e1525; padding: 16px; border-radius: 14px; margin-top: 12px; border: 1px solid #263352; }
                button { background: #22d3ee; color: #042029; border: 0; padding: 10px 18px; border-radius: 10px; font-weight: bold; margin-top: 12px; }
              </style>
            </head>
            <body>
              <div class="hero">
                <h1>يا هلا، أني مطور عراقي</h1>
                <p>أبني تطبيقات أندرويد ومواقع ويب سريعة وآمنة.</p>
                <span class="badge">Kotlin</span>
                <span class="badge">Python</span>
                <span class="badge">SQL</span>
                <br/>
                <button onclick="sayHi()">تواصل وياي</button>
                <p id="msg" style="color:#34d399;"></p>
              </div>
              <div class="card">
                <h3>مشروع 1: منصة إدارة المهام</h3>
                <p>تطبيق أندرويد أوفلاين باستخدام Room و Jetpack Compose.</p>
              </div>
              <script>
                function sayHi() {
                  document.getElementById('msg').textContent = 'شكراً لتواصلك! تم تسجيل الرسالة بنجاح.';
                  console.log('Contact button clicked');
                }
              </script>
            </body>
            </html>
        """.trimIndent(),
    ),
    ProjectBlueprint(
        id = "bp_sql_pharmacy",
        title = "نظام قاعدة بيانات صيدلية بغداد",
        domain = "قواعد البيانات",
        level = "متوسط",
        language = "SQL",
        ideaIraqi = "صمّم جداول الأدوية والمبيعات والمخزون واستعلم عن الأدوية القريبة الانتهاء والأكثر مبيعاً — يعمل مباشرة بمختبر SQLite الحقيقي.",
        requirements = listOf("جدول medicines (الاسم، السعر، الكمية)", "جدول sales (رقم الدواء، العدد، التاريخ)", "استعلام لحساب مجموع المبيعات", "تنبيه على الأصناف الأقل من 10 قطع"),
        fileStructure = listOf("schema.sql", "seed_data.sql", "reports.sql"),
        phases = listOf("1. إنشاء الجداول بـ PRIMARY KEY", "2. إدخال بيانات تجريبية", "3. تنفيذ استعلامات JOIN و SUM", "4. التحقق من النتائج بمختبر SQLite"),
        testsChecklist = listOf("عدم قبول سعر سالب (CHECK)", "ترابط sales مع medicines", "سرعة استعلام الجرد"),
        starterCode = """
            CREATE TABLE IF NOT EXISTS medicines (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                price_iqd INTEGER NOT NULL CHECK(price_iqd > 0),
                stock INTEGER NOT NULL DEFAULT 0
            );
            INSERT INTO medicines (name, price_iqd, stock) VALUES ('Paracetamol 500mg', 1500, 45);
            INSERT INTO medicines (name, price_iqd, stock) VALUES ('Vitamin C', 4500, 8);
            SELECT name, price_iqd, stock FROM medicines ORDER BY stock ASC;
        """.trimIndent(),
    ),
    ProjectBlueprint(
        id = "bp_android_expenses",
        title = "تطبيق متابعة المصاريف اليومية",
        domain = "تطبيقات الهاتف",
        level = "متوسط",
        language = "Kotlin",
        ideaIraqi = "تطبيق أندرويد بـ Jetpack Compose و Room يحفظ المصاريف بالدينار العراقي ويحسب المجموع الشهري والفئة الأعلى صرفاً.",
        requirements = listOf("نموذج إضافة مصروف سريع", "تصنيف (طعام، نقل، دراسة، ترفيه)", "ملخص شهري ورسم بياني", "عمل أوفلاين بالكامل"),
        fileStructure = listOf("data/ExpenseEntity.kt", "data/ExpenseDao.kt", "ui/HomeScreen.kt", "ui/ExpenseViewModel.kt"),
        phases = listOf("1. تصميم قاعدة البيانات Room", "2. بناء ViewModel مع StateFlow", "3. واجهة Compose بـ Material 3", "4. كتابة اختبارات الوحدة"),
        testsChecklist = listOf("حفظ المصروف وبقائه بعد إغلاق التطبيق", "حساب المجموع بدقة", "رفض المبلغ الصفري أو السالب"),
        starterCode = """
            data class Expense(
                val id: Long = 0,
                val title: String,
                val amountIqd: Long,
                val category: String,
            )

            fun totalMonthly(items: List<Expense>): Long = items.sumOf { it.amountIqd }

            fun main() {
                val list = listOf(
                    Expense(1, "اشتراك إنترنت", 35000, "عمل"),
                    Expense(2, "كتب برمجة", 22000, "دراسة"),
                )
                println("المجموع: ${'$'}{totalMonthly(list)} د.ع")
            }
        """.trimIndent(),
    ),
    ProjectBlueprint(
        id = "bp_python_analyzer",
        title = "أداة تحليل درجات الطلاب بـ Python",
        domain = "الذكاء والبيانات",
        level = "مبتدئ",
        language = "Python",
        ideaIraqi = "سكربت Python يحسب المعدل، أعلى وأقل درجة، ويطلع تقرير جاهز لكل طالب مع توصية دراسة مخصصة.",
        requirements = listOf("قراءة قائمة الدرجات", "حساب المعدل والوسيط", "تصنيف النتيجة", "طباعة تقرير منسّق"),
        fileStructure = listOf("analyzer.py", "tests/test_analyzer.py", "README.md"),
        phases = listOf("1. كتابة دالة الإحصاء", "2. إضافة التحقق من الأخطاء", "3. تنسيق المخرجات", "4. اختبار الحالات الحرجة"),
        testsChecklist = listOf("يتعامل ويّا قائمة فارغة بدون انهيار", "يتجاهل الدرجات خارج 0..100", "نتائج المعدل دقيقة"),
        starterCode = """
            def summarize_scores(scores):
                valid = [s for s in scores if 0 <= s <= 100]
                if not valid:
                    return {"count": 0, "avg": 0.0, "max": 0}
                return {
                    "count": len(valid),
                    "avg": round(sum(valid) / len(valid), 2),
                    "max": max(valid),
                }

            print(summarize_scores([88, 92, 74, 100, 67]))
        """.trimIndent(),
    ),
)

val aiAssistantModes: List<AiAssistantMode> = listOf(
    AiAssistantMode("coder", "مساعد البرمجة العام", "AI Coding Assistant", "يساعدك تكتب وتطور الأكواد بمختلف اللغات.", "اكتبلي دالة Kotlin تفحص إذا الرقم أولي", 0xFF22D3EE),
    AiAssistantMode("explainer", "شارح الأكواد بالعراقي", "AI Code Explainer", "يشرحلك أي كود سطر بسطر بلهجة عراقية بسيطة.", "اشرحلي شلون تشتغل الحلقات المتداخلة", 0xFF38BDF8),
    AiAssistantMode("debugger", "مكتشف ومصلح الأخطاء", "AI Debugging Assistant", "يحلل الأخطاء ويقترح إصلاح واضح وآمن.", "عندي NullPointerException شنو سببه؟", 0xFFF43F5E),
    AiAssistantMode("planner", "مخطط المشاريع", "AI Project Planner", "يقسّم فكرتك لمراحل وملفات ومهام جاهزة.", "خططلي مشروع نظام حجز عيادة طبية", 0xFFF59E0B),
    AiAssistantMode("coach", "مدرب التعلم الشخصي", "AI Learning Coach", "يبني إلك جدول دراسة يناسب مستواك ووقتك.", "سوّيلي خطة أتعلم Android بشهرين", 0xFF10B981),
    AiAssistantMode("docs", "مساعد التوثيق", "AI Documentation Assistant", "يولّد شرح README وتعليقات احترافية للكود.", "اكتبلي README احترافي لمشروعي", 0xFFA78BFA),
    AiAssistantMode("sql", "مساعد SQL", "AI SQL Assistant", "يساعدك تكتب وتسرّع استعلامات قواعد البيانات.", "شلون أربط 3 جداول باستخدام JOIN؟", 0xFF06B6D4),
    AiAssistantMode("python", "مساعد Python", "AI Python Assistant", "متخصص بالسكربتات وتحليل البيانات والذكاء.", "شلون أستخدم Pandas لتنظيف جدول؟", 0xFF3B82F6),
    AiAssistantMode("java", "مساعد Java", "AI Java Assistant", "للبرمجة الكائنية و Spring Boot.", "شنو الفرق بين Interface و Abstract Class؟", 0xFFFB923C),
    AiAssistantMode("web", "مساعد الويب", "AI Website Assistant", "لـ HTML و CSS و React و Next.js.", "شلون أسوّي بطاقات متجاوبة بـ CSS Grid؟", 0xFFEAB308),
    AiAssistantMode("mobile", "مساعد تطبيقات الهاتف", "AI App Dev Assistant", "لـ Android Compose و Flutter.", "أفضل معمارية لتطبيق بيه 10 شاشات؟", 0xFF34D399),
    AiAssistantMode("db", "مساعد قواعد البيانات", "AI Database Assistant", "لتصميم العلاقات والفهارس وأمن البيانات.", "شلون أصمّم جدول طلبات ومنتجات؟", 0xFF818CF8),
)

val studioStarterTemplates: List<Triple<String, String, String>> = listOf(
    Triple(
        "بطاقة تفاعلية — ويب حي",
        "HTML",
        projectBlueprints.first().starterCode,
    ),
    Triple(
        "استعلام SQL — الطلاب والدورات",
        "SQL",
        """
        SELECT s.full_name AS الطالب, s.city AS المدينة, c.title AS الدورة, e.progress_pct AS التقدم
        FROM enrollments e
        JOIN students s ON s.id = e.student_id
        JOIN courses c ON c.id = e.course_id
        ORDER BY e.progress_pct DESC;
        """.trimIndent(),
    ),
    Triple(
        "خوارزمية Kotlin نظيفة",
        "Kotlin",
        """
        data class Learner(val name: String, val xp: Int)

        fun topLearners(items: List<Learner>, minXp: Int = 1000): List<String> {
            return items
                .filter { it.xp >= minXp }
                .sortedByDescending { it.xp }
                .map { "${'$'}{it.name} (${'$'}{it.xp} XP)" }
        }

        fun main() {
            val group = listOf(Learner("أحمد", 2450), Learner("زينب", 1680), Learner("مصطفى", 720))
            println(topLearners(group))
        }
        """.trimIndent(),
    ),
    Triple(
        "مقدمة Python للبيانات",
        "Python",
        """
        # تحليل سريع لنقاط المتعلمين في Iraqi Code Universe
        learners = [
            {"name": "نور", "city": "أربيل", "xp": 2890},
            {"name": "أحمد", "city": "بغداد", "xp": 2450},
            {"name": "زينب", "city": "البصرة", "xp": 1680},
        ]

        avg_xp = sum(x["xp"] for x in learners) / len(learners)
        print(f"معدل النقاط: {avg_xp:.1f} XP")
        for item in learners:
            print(f"- {item['name']} ({item['city']}): {item['xp']} XP")
        """.trimIndent(),
    ),
)
