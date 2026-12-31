package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
    @PrimaryKey val lessonKey: String, // e.g. "python:0"
    val courseId: String,
    val completed: Boolean = false,
    val downloadedOffline: Boolean = false,
    val quizScore: Int = 0,
    val updatedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "studio_projects")
data class StudioProjectEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val language: String,
    val category: String,
    val description: String,
    val code: String,
    val isPortfolio: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "project_snapshots")
data class ProjectSnapshotEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val projectId: Long,
    val label: String,
    val code: String,
    val savedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "sql_history")
data class SqlHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val queryText: String,
    val succeeded: Boolean,
    val summary: String,
    val executedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "ai_chat_messages")
data class AiChatMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val modeId: String,
    val isUser: Boolean,
    val content: String,
    val isPlaceholder: Boolean = true,
    val createdAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "challenge_attempts")
data class ChallengeAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val challengeId: String,
    val title: String,
    val category: String,
    val score: Int,
    val maxScore: Int,
    val xpEarned: Int,
    val completedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "mastered_terms")
data class MasteredTermEntity(
    @PrimaryKey val termId: String,
    val masteredAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey val id: Int = 1,
    val displayName: String = "مبرمج عراقي",
    val totalXp: Int = 120,
    val streakDays: Int = 1,
    val lastStudyEpochDay: Long = 0L,
    val roleLabel: String = "طالب هندسة برمجيات",
)
