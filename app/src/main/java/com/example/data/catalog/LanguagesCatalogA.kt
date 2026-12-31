package com.example.data.catalog

import com.example.data.model.ExecutionSupport
import com.example.data.model.LanguageCourse
import com.example.data.model.LessonItem
import com.example.data.model.QuizQuestion

private fun quickCourse(
    id: String,
    name: String,
    arabicName: String,
    badge: String,
    category: String,
    difficulty: String,
    hours: Int,
    accent: Long,
    tagline: String,
    paths: List<String>,
    support: ExecutionSupport,
    lessons: List<LessonItem>,
) = LanguageCourse(id, name, arabicName, badge, category, difficulty, hours, accent, tagline, paths, support, lessons)

val languagesCatalogA: List<LanguageCourse> = listOf(
    quickCourse(
        id = "python",
        name = "Python",
        arabicName = "بايثون",
        badge = "PY",
        category = "بيانات وذكاء",
        difficulty = "سهل للمبتدئين",
        hours = 28,
        accent = 0xFF38BDF8,
        tagline = "أسهل وأقوى لغة تبدأ بيها من الصفر للذكاء الاصطناعي والويب والأتمتة.",
        paths = listOf("Data Science", "AI & ML", "Backend Django/FastAPI", "Automation"),
        support = ExecutionSupport.STUDIO_EDITOR,
        lessons = listOf(
            LessonItem(
                title = "المتغيرات وأنواع البيانات",
                englishTopic = "Variables & Data Types",
                iraqiExplanation = "المتغير (Variable) يعني مثل صندوق صغير بالذاكرة نخزن بيه قيمة (رقم، اسم، صح أو غلط) حتى نستخدمها بعدين بدون ما نعيد كتابتها. ببايثون ما تحتاج تكتب نوع المتغير، هي تعرفه وحدها.",
                keyConcept = "name = \"علي\" | age = 22 | is_student = True",
                codeExample = """
                    # برنامج ترحيبي بسيط ببايثون
                    student_name = "علي"
                    city = "بغداد"
                    lessons_done = 5
                    rating = 4.9
                    is_active = True

                    print(f"يا هلا {student_name} من {city}!")
                    print(f"خلصت {lessons_done} دروس بتقييم {rating}")
                """.trimIndent(),
                exercisePrompt = "عرّف متغير لاسمك، ومتغير لمدينتك، واطبع رسالة ترحيب عراقية باستعمال f-string.",
                quiz = QuizQuestion(
                    question = "شنو نوع البيانات للقيمة True في Python؟",
                    options = listOf("int", "str", "bool", "float"),
                    correctIndex = 2,
                    iraqiExplanation = "True و False قيم منطقية ونوعها bool (Boolean).",
                ),
            ),
            LessonItem(
                title = "الشروط واتخاذ القرار",
                englishTopic = "Conditionals (if / elif / else)",
                iraqiExplanation = "الشرط يخلي البرنامج يفكر ويقرر: إذا الدرجة فوق 90 يطبع امتياز، وإذا فوق 50 ناجح، غير هيچ راسب. انتبه للمسافات البادئة (Indentation) لأن بايثون تعتمد عليها.",
                keyConcept = "if score >= 90: ... elif score >= 50: ... else: ...",
                codeExample = """
                    score = 84

                    if score >= 90:
                        grade = "امتياز"
                    elif score >= 75:
                        grade = "جيد جداً"
                    elif score >= 50:
                        grade = "ناجح"
                    else:
                        grade = "يحتاج مراجعة"

                    print("النتيجة:", grade)
                """.trimIndent(),
                exercisePrompt = "اكتب شرط يتحقق إذا الرقم زوجي أو فردي باستخدام % 2.",
                quiz = QuizQuestion(
                    question = "شنو الكلمة المستخدمة لشرط إضافي بعد if ببايثون؟",
                    options = listOf("else if", "elif", "elseif", "when"),
                    correctIndex = 1,
                    iraqiExplanation = "ببايثون نستخدم elif كاختصار لـ else if.",
                ),
            ),
            LessonItem(
                title = "الحلقات التكرارية",
                englishTopic = "Loops (for & while)",
                iraqiExplanation = "الحلقة (Loop) يعني نخلي البرنامج يكرر شغلة أكثر من مرة حسب عدد أو شرط، حتى ما نكتب نفس الكود عشر مرات. for للعدد المعروف و while طول ما الشرط متحقق.",
                keyConcept = "for item in items: | while condition:",
                codeExample = """
                    cities = ["بغداد", "البصرة", "الموصل", "أربيل"]

                    for index, city in enumerate(cities, start=1):
                        print(f"{index}. فرع {city}")

                    total = sum(range(1, 6))
                    print("مجموع الأرقام من 1 إلى 5 =", total)
                """.trimIndent(),
                exercisePrompt = "اطبع جدول الضرب للرقم 7 باستخدام حلقة for من 1 إلى 10.",
                quiz = QuizQuestion(
                    question = "شنو تطلع الدالة range(3)؟",
                    options = listOf("1, 2, 3", "0, 1, 2", "0, 1, 2, 3", "1, 2"),
                    correctIndex = 1,
                    iraqiExplanation = "range(3) تبدأ من الصفر وتوقف قبل الـ 3 يعني: 0, 1, 2.",
                ),
            ),
            LessonItem(
                title = "الدوال وتنظيم الكود",
                englishTopic = "Functions (def)",
                iraqiExplanation = "الدالة (Function) يعني مجموعة تعليمات نجمعها باسم واحد حتى نستخدمها وقت الحاجة، بدل ما نكررها بكل مكان. ترجّع قيمة باستعمال return.",
                keyConcept = "def calculate_xp(lessons): return lessons * 50",
                codeExample = """
                    def calculate_xp(lessons_completed, bonus=0):
                        base = lessons_completed * 50
                        return base + bonus

                    my_xp = calculate_xp(6, bonus=100)
                    print("مجموع نقاطك:", my_xp, "XP")
                """.trimIndent(),
                exercisePrompt = "اكتب دالة اسمها is_even(n) ترجّع True إذا الرقم زوجي و False إذا فردي.",
                quiz = QuizQuestion(
                    question = "يا كلمة مفتاحية نستخدمها حتى الدالة ترجّع نتيجة؟",
                    options = listOf("print", "send", "return", "output"),
                    correctIndex = 2,
                    iraqiExplanation = "return ترجّع القيمة للسطر اللي نادى الدالة، أما print بس تطبع على الشاشة.",
                ),
            ),
        ),
    ),
    quickCourse(
        id = "kotlin",
        name = "Kotlin",
        arabicName = "كوتلن",
        badge = "KT",
        category = "موبايل وويب",
        difficulty = "متوسط وسلس",
        hours = 34,
        accent = 0xFFA78BFA,
        tagline = "اللغة الرسمية لتطوير تطبيقات أندرويد الحديثة مع Jetpack Compose وCoroutines.",
        paths = listOf("Android Native", "Jetpack Compose", "Kotlin Multiplatform", "Ktor Backend"),
        support = ExecutionSupport.STUDIO_EDITOR,
        lessons = listOf(
            LessonItem(
                title = "val مقابل var و Null Safety",
                englishTopic = "Immutability & Null Safety",
                iraqiExplanation = "بكوتلن عدنا نوعين: val قيمة ثابتة ما تتغير (وهي الأفضل والأأمن)، و var قيمة قابلة للتغيير. وأقوى ميزة بيها هي الحماية من Null حتى التطبيق ما يطفي فجأة (Crash).",
                keyConcept = "val immutable = 10 | var name: String? = null",
                codeExample = """
                    fun main() {
                        val platform = "Iraqi Code Universe"
                        var score = 100
                        val nickname: String? = null

                        val displayName = nickname ?: "مبرمج عراقي"
                        score += 50
                        println("أهلاً يا ${'$'}displayName في ${'$'}platform — نقاطك: ${'$'}score")
                    }
                """.trimIndent(),
                exercisePrompt = "اكتب متغير nullable لاسم المستخدم واطبع قيمة افتراضية باستخدام معامل ?: (Elvis).",
                quiz = QuizQuestion(
                    question = "شنو الفرق بين val و var بكوتلن؟",
                    options = listOf(
                        "val للقراءة فقط و var قابل للتغيير",
                        "val للأرقام و var للنصوص",
                        "ماكو فرق بيناتهم",
                        "var أسرع من val",
                    ),
                    correctIndex = 0,
                    iraqiExplanation = "val ثابت (Read-only) بينما var تكدر تغير قيمته لاحقاً.",
                ),
            ),
            LessonItem(
                title = "Data Class و When Expression",
                englishTopic = "Data Classes & Control Flow",
                iraqiExplanation = "الـ data class تختصر عليك عشرات الأسطر لما تمثل بيانات (مثل طالب أو درس)، و when بديلة نظيفة وأقوى من switch.",
                keyConcept = "data class Student(val name: String, val xp: Int)",
                codeExample = """
                    data class Student(val name: String, val city: String, val xp: Int)

                    fun rankOf(xp: Int): String = when {
                        xp >= 2000 -> "مهندس متميز"
                        xp >= 1000 -> "مطور متقدم"
                        else -> "مبرمج صاعد"
                    }

                    fun main() {
                        val s = Student("زينب", "البصرة", 1680)
                        println("${'$'}{s.name} - ${'$'}{rankOf(s.xp)}")
                    }
                """.trimIndent(),
                exercisePrompt = "سوّي data class لـ Course واطبع تفاصيله مع تحديد مستواه بـ when.",
                quiz = QuizQuestion(
                    question = "شنو الفائدة الرئيسية من data class؟",
                    options = listOf(
                        "تولّد equals و hashCode و toString و copy تلقائياً",
                        "تشغّل قواعد البيانات تلقائياً",
                        "تمنع إنشاء كائنات جديدة",
                        "تربط التطبيق بالإنترنت",
                    ),
                    correctIndex = 0,
                    iraqiExplanation = "Kotlin تولد تلقائياً الدوال الأساسية لتمثيل ومقارنة البيانات ونسخها بسهولة.",
                ),
            ),
        ),
    ),
    quickCourse(
        id = "sql",
        name = "SQL",
        arabicName = "قواعد البيانات SQL",
        badge = "SQL",
        category = "بيانات وذكاء",
        difficulty = "أساسي ومهم",
        hours = 18,
        accent = 0xFF22D3EE,
        tagline = "لغة التعامل ويّا قواعد البيانات — وتكدر تجرب كل استعلام بشكل حقيقي داخل مختبر SQLite!",
        paths = listOf("Database Admin", "Data Analytics", "Backend Engineering", "BI Reports"),
        support = ExecutionSupport.LIVE_SQL,
        lessons = listOf(
            LessonItem(
                title = "الاستعلام SELECT والتصفية WHERE",
                englishTopic = "SELECT, WHERE & ORDER BY",
                iraqiExplanation = "الـ SELECT مثل طلب تجيب بيه البيانات من جدول معين. وبـ WHERE تفلتر النتائج حتى يطلعلك بس اللي تريده، و ORDER BY يرتبهم.",
                keyConcept = "SELECT col FROM table WHERE condition ORDER BY col DESC;",
                codeExample = """
                    SELECT full_name, city, xp
                    FROM students
                    WHERE xp >= 1000
                    ORDER BY xp DESC;
                """.trimIndent(),
                exercisePrompt = "اضغط زر «جرّب بالمختبر الحقيقي» وجيب كل الطلاب من بغداد أو البصرة.",
                quiz = QuizQuestion(
                    question = "يا كلمة تستخدم لترتيب النتائج تنازلياً من الأكبر للأصغر؟",
                    options = listOf("ASC", "DESC", "SORT", "TOP"),
                    correctIndex = 1,
                    iraqiExplanation = "DESC يعني Descending (تنازلي)، و ASC تصاعدي.",
                ),
            ),
            LessonItem(
                title = "ربط الجداول JOIN والتجميع GROUP BY",
                englishTopic = "INNER JOIN & Aggregations",
                iraqiExplanation = "بالأنظمة الحقيقية البيانات موزعة بأكثر من جدول حتى ما تتكرر. JOIN يربط الجداول بمفتاح مشترك، و GROUP BY يجمعها إلك حتى تحسب العدد أو المعدل.",
                keyConcept = "SELECT ... FROM a JOIN b ON a.id = b.a_id",
                codeExample = """
                    SELECT s.full_name, c.title, e.progress_pct
                    FROM enrollments e
                    JOIN students s ON s.id = e.student_id
                    JOIN courses c ON c.id = e.course_id
                    ORDER BY e.progress_pct DESC;
                """.trimIndent(),
                exercisePrompt = "احسب معدل التقدم (AVG(progress_pct)) لكل طالب داخل مختبر SQLite الحقيقي.",
                quiz = QuizQuestion(
                    question = "شنو وظيفة المفتاح الأجنبي Foreign Key؟",
                    options = listOf(
                        "ربط جدول بجدول ثاني والحفاظ على ترابط البيانات",
                        "تشفير كلمة المرور",
                        "تسريع الشاشة الرئيسية",
                        "مسح الجدول تلقائياً",
                    ),
                    correctIndex = 0,
                    iraqiExplanation = "Foreign Key يشير للمفتاح الأساسي Primary Key بجدول آخر حتى نربط العلاقات بأمان.",
                ),
            ),
        ),
    ),
    quickCourse(
        id = "javascript",
        name = "JavaScript",
        arabicName = "جافاسكريبت",
        badge = "JS",
        category = "موبايل وويب",
        difficulty = "سهل وعملي",
        hours = 30,
        accent = 0xFFF59E0B,
        tagline = "نبض صفحات الويب والتطبيقات التفاعلية — جرّب كودها مباشرة داخل مختبر الويب الحي!",
        paths = listOf("Frontend React/Vue", "Backend Node.js", "Full-Stack", "Mobile React Native"),
        support = ExecutionSupport.LIVE_WEB,
        lessons = listOf(
            LessonItem(
                title = "الـ DOM والتفاعل الحي",
                englishTopic = "DOM Manipulation & Events",
                iraqiExplanation = "HTML هو هيكل الصفحة، CSS شكلها وألوانها، و JavaScript هي اللي تحركها وتخليها ترد على ضغطات المستخدم.",
                keyConcept = "document.querySelector('#btn').addEventListener('click', ...)",
                codeExample = """
                    <button id="btn" style="padding:12px 20px;background:#22d3ee;border:0;border-radius:10px;font-weight:bold;">
                      اضغط هنا
                    </button>
                    <p id="out" style="color:#f59e0b;font-size:18px;">جاهز للتجربة!</p>
                    <script>
                      let clicks = 0;
                      document.getElementById('btn').addEventListener('click', () => {
                        clicks++;
                        document.getElementById('out').textContent = 'ضغطت ' + clicks + ' مرات!';
                        console.log('Click count:', clicks);
                      });
                    </script>
                """.trimIndent(),
                exercisePrompt = "افتح الكود بمختبر الويب الحي وغيّر لون الزر وزيد عداد مزدوج.",
                quiz = QuizQuestion(
                    question = "شنو الطريقة الأحدث لتعريف متغير ثابت ما يتغير بـ JavaScript؟",
                    options = listOf("var", "let", "const", "fixed"),
                    correctIndex = 2,
                    iraqiExplanation = "const للمتغير الثابت، و let للمتغير القابل للتعديل.",
                ),
            ),
        ),
    ),
    quickCourse(
        id = "typescript",
        name = "TypeScript",
        arabicName = "تايب سكريبت",
        badge = "TS",
        category = "موبايل وويب",
        difficulty = "متوسط",
        hours = 24,
        accent = 0xFF3B82F6,
        tagline = "JavaScript لكن بأمان الأنواع (Static Typing) حتى تمنع الأخطاء قبل لا يوصل الكود للمستخدم.",
        paths = listOf("React/Next.js", "Angular", "Node.js Enterprise", "NestJS"),
        support = ExecutionSupport.STUDIO_EDITOR,
        lessons = listOf(
            LessonItem(
                title = "الواجهات والأنواع الصارمة",
                englishTopic = "Interfaces & Type Safety",
                iraqiExplanation = "بـ TypeScript توضح شكل البيانات مسبقاً (Interface)، فإذا غلطت باسم حقل أو نوع رقم المحرر ينبهك فوراً.",
                keyConcept = "interface Course { id: string; title: string; hours: number; }",
                codeExample = """
                    interface Developer {
                      name: string;
                      city: string;
                      skills: string[];
                      years: number;
                    }

                    const dev: Developer = {
                      name: "نور",
                      city: "أربيل",
                      skills: ["TypeScript", "Next.js", "PostgreSQL"],
                      years: 3,
                    };
                    console.log(`${'$'}{dev.name} - ${'$'}{dev.skills.join(", ")}`);
                """.trimIndent(),
                exercisePrompt = "سوّي interface لـ Project يحتوي title و isOpenSource.",
                quiz = QuizQuestion(
                    question = "متى تكتشف TypeScript أخطاء الأنواع؟",
                    options = listOf("قبل التشغيل أثناء التطوير والترجمة", "بس بعد ما ينهار الموقع", "ما تكتشف أخطاء", "فقط على سيرفر لينكس"),
                    correctIndex = 0,
                    iraqiExplanation = "TypeScript تفحص الأنواع وقت الكتابة والـ Compile قبل التشغيل.",
                ),
            ),
        ),
    ),
    quickCourse(
        id = "c",
        name = "C",
        arabicName = "لغة C",
        badge = "C",
        category = "أنظمة وأداء",
        difficulty = "أساس هندسي",
        hours = 32,
        accent = 0xFF60A5FA,
        tagline = "أم اللغات الحديثة — تعلمك شلون يشتغل الحاسوب والذاكرة والمؤشرات من الجذور.",
        paths = listOf("Embedded Systems", "Operating Systems", "Microcontrollers", "Compilers"),
        support = ExecutionSupport.STUDIO_EDITOR,
        lessons = listOf(
            LessonItem(
                title = "المؤشرات وإدارة الذاكرة",
                englishTopic = "Pointers & Memory Addresses",
                iraqiExplanation = "المؤشر (Pointer) يعني متغير يخزن عنوان متغير ثاني بالذاكرة (RAM)، مو القيمة نفسها. هذا اللي يعطي C سرعة خرافية وتحكم مباشر بالهاردوير.",
                keyConcept = "int x = 10; int *p = &x;",
                codeExample = """
                    #include <stdio.h>

                    int main(void) {
                        int score = 95;
                        int *ptr = &score;
                        printf("القيمة: %d\n", score);
                        printf("العنوان بالذاكرة: %p\n", (void*)ptr);
                        *ptr = 100;
                        printf("بعد التعديل: %d\n", score);
                        return 0;
                    }
                """.trimIndent(),
                exercisePrompt = "اشرح بعبارتك العراقية شنو الفرق بين `ptr` و `*ptr`.",
                quiz = QuizQuestion(
                    question = "شنو الرمز المستخدم حتى نجيب عنوان متغير بالذاكرة بلغة C؟",
                    options = listOf("*", "&", "#", "@"),
                    correctIndex = 1,
                    iraqiExplanation = "& يرجّع عنوان المتغير، بينما * يقرأ أو يغيّر القيمة داخل ذلك العنوان.",
                ),
            ),
        ),
    ),
    quickCourse(
        id = "cpp",
        name = "C++",
        arabicName = "سي بلس بلس",
        badge = "C++",
        category = "أنظمة وأداء",
        difficulty = "متوسط إلى متقدم",
        hours = 40,
        accent = 0xFF818CF8,
        tagline = "قوة الأداء العالي للألعاب، الخوارزميات، المسابقات البرمجية (ICPC)، والأنظمة الثقيلة.",
        paths = listOf("Game Engines (Unreal)", "Competitive Programming", "High-Performance Systems", "Robotics"),
        support = ExecutionSupport.STUDIO_EDITOR,
        lessons = listOf(
            LessonItem(
                title = "المكتبة القياسية STL و Vector",
                englishTopic = "STL Containers & Algorithms",
                iraqiExplanation = "الـ vector عبارة عن مصفوفة ذكية تكبر وتصغر تلقائياً، وبالمسابقات البرمجية تخلّصك من وجع راس المصفوفات الثابتة.",
                keyConcept = "std::vector<int> nums = {3, 1, 4}; std::sort(...);",
                codeExample = """
                    #include <iostream>
                    #include <vector>
                    #include <algorithm>

                    int main() {
                        std::vector<int> xp = {720, 2450, 950, 1680};
                        std::sort(xp.begin(), xp.end(), std::greater<int>());
                        for (int val : xp) {
                            std::cout << val << " ";
                        }
                        return 0;
                    }
                """.trimIndent(),
                exercisePrompt = "استخدم vector وخزّن بيه أسماء 5 لغات برمجة ثم اطبعها.",
                quiz = QuizQuestion(
                    question = "شنو تعقيد البحث الثنائي binary_search على vector مرتّب؟",
                    options = listOf("O(n)", "O(n^2)", "O(log n)", "O(1)"),
                    correctIndex = 2,
                    iraqiExplanation = "كل خطوة تقسم المساحة نصين فالتعقيد هو O(log n).",
                ),
            ),
        ),
    ),
    quickCourse(
        id = "csharp",
        name = "C#",
        arabicName = "سي شارب",
        badge = "C#",
        category = "موبايل وويب",
        difficulty = "متوسط",
        hours = 30,
        accent = 0xFF9333EA,
        tagline = "اللغة المتكاملة لـ ASP.NET Core، تطبيقات Windows، وتطوير الألعاب بمحرك Unity.",
        paths = listOf("Unity Game Dev", "ASP.NET Core APIs", "Desktop .NET MAUI", "Enterprise Systems"),
        support = ExecutionSupport.STUDIO_EDITOR,
        lessons = listOf(
            LessonItem(
                title = "البرمجة الكائنية و LINQ",
                englishTopic = "OOP & LINQ Queries",
                iraqiExplanation = "LINQ ميزة رهيبة بـ C# تخليك تفلتر وترتب القوائم بأسلوب شبيه بـ SQL لكن داخل كودك مباشرة.",
                keyConcept = "items.Where(x => x.Xp > 1000).OrderByDescending(x => x.Xp)",
                codeExample = """
                    using System;
                    using System.Linq;
                    using System.Collections.Generic;

                    var scores = new List<int> { 45, 88, 92, 60, 77 };
                    var passed = scores.Where(s => s >= 50).OrderByDescending(s => s);
                    Console.WriteLine(string.Join(", ", passed));
                """.trimIndent(),
                exercisePrompt = "صفّي قائمة طلاب بحيث ترجع بس اللي نقاطهم فوق 1500.",
                quiz = QuizQuestion(
                    question = "يا محرك ألعاب يعتمد بشكل رئيسي على لغة C#؟",
                    options = listOf("Unreal Engine", "Unity", "Blender", "TensorFlow"),
                    correctIndex = 1,
                    iraqiExplanation = "Unity يعتمد C# كلغة برمجة رئيسية للسكربتات والألعاب.",
                ),
            ),
        ),
    ),
    quickCourse(
        id = "java",
        name = "Java",
        arabicName = "جافا",
        badge = "JV",
        category = "أنظمة وأداء",
        difficulty = "متوسط",
        hours = 36,
        accent = 0xFFFB923C,
        tagline = "عمود أنظمة الشركات والبنوك و Spring Boot وأساس تطبيقات Android الكلاسيكية.",
        paths = listOf("Spring Boot", "Enterprise Backend", "Android Legacy", "Big Data Hadoop/Spark"),
        support = ExecutionSupport.STUDIO_EDITOR,
        lessons = listOf(
            LessonItem(
                title = "الـ Classes والوراثة في OOP",
                englishTopic = "Classes, Inheritance & Interfaces",
                iraqiExplanation = "الكلاس (Class) هو المخطط الهندسي، والكائن (Object) هو البيت اللي نبنيه من هذا المخطط. جافا مبنية على هذا الفكر.",
                keyConcept = "public class Course { private final String title; }",
                codeExample = """
                    public record Language(String name, String useCase) {}

                    public class Main {
                        public static void main(String[] args) {
                            var java = new Language("Java", "Spring Boot & Enterprise");
                            System.out.println(java.name() + " -> " + java.useCase());
                        }
                    }
                """.trimIndent(),
                exercisePrompt = "صمّم Class باسم Developer يحتوي دالة introduce().",
                quiz = QuizQuestion(
                    question = "شنو اسم الآلة الافتراضية اللي تشغّل كود Java على أي نظام؟",
                    options = listOf("JDK", "JVM", "DOM", "SDK"),
                    correctIndex = 1,
                    iraqiExplanation = "JVM (Java Virtual Machine) هي اللي تشغل ملفات bytecode على Windows و Linux و macOS.",
                ),
            ),
        ),
    ),
    quickCourse(
        id = "swift",
        name = "Swift",
        arabicName = "سويفت",
        badge = "SW",
        category = "موبايل وويب",
        difficulty = "متوسط",
        hours = 28,
        accent = 0xFFF97316,
        tagline = "لغة Apple السريعة والآمنة لبناء تطبيقات iPhone و iPad و macOS بـ SwiftUI.",
        paths = listOf("iOS SwiftUI", "macOS Apps", "visionOS", "Server-side Vapor"),
        support = ExecutionSupport.STUDIO_EDITOR,
        lessons = listOf(
            LessonItem(
                title = "Optionals و SwiftUI Views",
                englishTopic = "Optionals & Declarative UI",
                iraqiExplanation = "Swift قريبة جداً من Kotlin — بيها `let` للثابت و `var` للمتغير، وتستخدم Optionals لحماية التطبيق من القيم الفارغة.",
                keyConcept = "let title: String = \"Iraqi Code\" | guard let val = opt else { return }",
                codeExample = """
                    struct Greeting {
                        let name: String
                        func message() -> String {
                            return "يا هلا \(name) بعالم Swift!"
                        }
                    }

                    let greet = Greeting(name: "مصطفى")
                    print(greet.message())
                """.trimIndent(),
                exercisePrompt = "اكتب struct باسم Course يحتوي title و hours.",
                quiz = QuizQuestion(
                    question = "يا إطار عمل حديث من Apple يشبه Jetpack Compose؟",
                    options = listOf("UIKit", "SwiftUI", "Flutter", "Cocoa"),
                    correctIndex = 1,
                    iraqiExplanation = "SwiftUI إطار عمل تصريحي (Declarative) مشابه جداً لفكرة Jetpack Compose.",
                ),
            ),
        ),
    ),
    quickCourse(
        id = "dart",
        name = "Dart",
        arabicName = "دارت",
        badge = "DT",
        category = "موبايل وويب",
        difficulty = "سهل وسريع",
        hours = 22,
        accent = 0xFF0EA5E9,
        tagline = "المحرك الأساسي لإطار Flutter — كود واحد يشتغل على Android و iOS والويب!",
        paths = listOf("Flutter Mobile", "Flutter Web & Desktop", "Backend Dart Frog"),
        support = ExecutionSupport.STUDIO_EDITOR,
        lessons = listOf(
            LessonItem(
                title = "Async / Await و Futures",
                englishTopic = "Asynchronous Programming",
                iraqiExplanation = "لما التطبيق يجلب بيانات من الإنترنت أو قاعدة البيانات ما يصير يجمد الشاشة. async و await يخلّون العملية تمشي بالخلفية بسلاسة.",
                keyConcept = "Future<String> loadData() async { ... }",
                codeExample = """
                    Future<String> fetchGreeting() async {
                      await Future.delayed(Duration(milliseconds: 300));
                      return "أهلاً بك بمسار Flutter و Dart!";
                    }

                    void main() async {
                      final text = await fetchGreeting();
                      print(text);
                    }
                """.trimIndent(),
                exercisePrompt = "حوّل دالة عادية إلى Future<int> ترجع مجموع قائمتين.",
                quiz = QuizQuestion(
                    question = "شنو اسم الوحدة الأساسية لبناء الواجهة بـ Flutter؟",
                    options = listOf("Component", "Widget", "Activity", "Fragment"),
                    correctIndex = 1,
                    iraqiExplanation = "كل شي في Flutter عبارة عن Widget (نص، زر، شاشة، تخطيط).",
                ),
            ),
        ),
    ),
    quickCourse(
        id = "php",
        name = "PHP",
        arabicName = "بي إتش بي",
        badge = "PHP",
        category = "موبايل وويب",
        difficulty = "سهل ومطلوب بالسوق",
        hours = 24,
        accent = 0xFF8B5CF6,
        tagline = "الركيزة الضخمة للسوق العراقي والعالمي عبر Laravel وأنظمة المتاجر والـ APIs.",
        paths = listOf("Laravel Full-Stack", "REST APIs", "CMS & E-Commerce"),
        support = ExecutionSupport.STUDIO_EDITOR,
        lessons = listOf(
            LessonItem(
                title = "المصفوفات و Laravel Routes",
                englishTopic = "Associative Arrays & Routing",
                iraqiExplanation = "PHP صارت حديثة وسريعة جداً خصوصاً بإصدار 8+ مع Laravel. المصفوفات الترابطية تربط مفتاح بقيمة مثل القاموس.",
                keyConcept = "\$student = ['name' => 'أحمد', 'city' => 'بغداد'];",
                codeExample = """
                    <?php
                    declare(strict_types=1);

                    function formatWelcome(string ${'$'}name, string ${'$'}city): string {
                        return "يا هلا ${'$'}name من ${'$'}city!";
                    }

                    echo formatWelcome("حيدر", "النجف");
                """.trimIndent(),
                exercisePrompt = "اكتب دالة PHP ترجع مصفوفة JSON فيها بيانات دورة.",
                quiz = QuizQuestion(
                    question = "شنو أشهر إطار عمل حديث لبناء مشاريع احترافية بـ PHP؟",
                    options = listOf("Django", "Laravel", "Spring", "Express"),
                    correctIndex = 1,
                    iraqiExplanation = "Laravel هو الإطار الأشهر والأكثر طلباً بسوق العمل العراقي والعربي.",
                ),
            ),
        ),
    ),
)
