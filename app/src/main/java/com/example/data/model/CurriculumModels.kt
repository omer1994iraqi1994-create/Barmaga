package com.example.data.model

data class QuizQuestion(
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val iraqiExplanation: String,
)

data class LessonItem(
    val title: String,
    val englishTopic: String,
    val iraqiExplanation: String,
    val keyConcept: String,
    val codeExample: String,
    val exercisePrompt: String,
    val quiz: QuizQuestion,
)

enum class ExecutionSupport(val label: String) {
    LIVE_SQL("تنفيذ حقيقي داخل مختبر SQLite"),
    LIVE_WEB("معاينة حية داخل مختبر الويب"),
    STUDIO_EDITOR("محرر وتحليل بنية محلي"),
}

data class LanguageCourse(
    val id: String,
    val name: String,
    val arabicName: String,
    val badge: String,
    val category: String, // "مبتدئين", "موبايل وويب", "أنظمة وأداء", "بيانات وذكاء", "أمن وإدارة"
    val difficulty: String,
    val totalHours: Int,
    val accentHex: Long,
    val taglineIraqi: String,
    val careerPaths: List<String>,
    val executionSupport: ExecutionSupport,
    val lessons: List<LessonItem>,
)

data class TrackTopic(
    val title: String,
    val englishTerm: String,
    val summaryIraqi: String,
    val codeOrCommand: String,
    val bestPractice: String,
)

data class EngineeringTrack(
    val id: String,
    val title: String,
    val englishSubtitle: String,
    val categoryTag: String,
    val accentHex: Long,
    val descriptionIraqi: String,
    val tools: List<String>,
    val topics: List<TrackTopic>,
)

data class IraqiTerm(
    val id: String,
    val englishTerm: String,
    val arabicTerm: String,
    val category: String,
    val iraqiExplanation: String,
    val realLifeAnalogy: String,
    val codeExample: String,
)

data class ChallengeItem(
    val id: String,
    val title: String,
    val category: String,
    val difficulty: String,
    val xpReward: Int,
    val durationMinutes: Int,
    val descriptionIraqi: String,
    val questions: List<QuizQuestion>,
)

data class ProjectBlueprint(
    val id: String,
    val title: String,
    val domain: String,
    val level: String,
    val language: String,
    val ideaIraqi: String,
    val requirements: List<String>,
    val fileStructure: List<String>,
    val phases: List<String>,
    val testsChecklist: List<String>,
    val starterCode: String,
)

data class AiAssistantMode(
    val id: String,
    val title: String,
    val englishTitle: String,
    val descriptionIraqi: String,
    val samplePrompt: String,
    val accentHex: Long,
)
