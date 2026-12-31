package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface LessonProgressDao {
    @Query("SELECT * FROM lesson_progress")
    fun observeAll(): Flow<List<LessonProgressEntity>>

    @Query("SELECT * FROM lesson_progress WHERE courseId = :courseId")
    fun observeByCourse(courseId: String): Flow<List<LessonProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: LessonProgressEntity)

    @Query("DELETE FROM lesson_progress")
    suspend fun clearAll()
}

@Dao
interface StudioProjectDao {
    @Query("SELECT * FROM studio_projects ORDER BY updatedAt DESC")
    fun observeAll(): Flow<List<StudioProjectEntity>>

    @Query("SELECT * FROM studio_projects WHERE id = :id LIMIT 1")
    suspend fun getById(id: Long): StudioProjectEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(project: StudioProjectEntity): Long

    @Update
    suspend fun update(project: StudioProjectEntity)

    @Query("DELETE FROM studio_projects WHERE id = :id")
    suspend fun deleteById(id: Long)
}

@Dao
interface ProjectSnapshotDao {
    @Query("SELECT * FROM project_snapshots WHERE projectId = :projectId ORDER BY savedAt DESC")
    fun observeForProject(projectId: Long): Flow<List<ProjectSnapshotEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(snapshot: ProjectSnapshotEntity): Long

    @Query("DELETE FROM project_snapshots WHERE id = :id")
    suspend fun deleteById(id: Long)
}

@Dao
interface SqlHistoryDao {
    @Query("SELECT * FROM sql_history ORDER BY executedAt DESC LIMIT 30")
    fun observeRecent(): Flow<List<SqlHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: SqlHistoryEntity)

    @Query("DELETE FROM sql_history")
    suspend fun clearAll()
}

@Dao
interface AiChatDao {
    @Query("SELECT * FROM ai_chat_messages WHERE modeId = :modeId ORDER BY createdAt ASC")
    fun observeByMode(modeId: String): Flow<List<AiChatMessageEntity>>

    @Query("SELECT COUNT(*) FROM ai_chat_messages")
    fun observeCount(): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(message: AiChatMessageEntity)

    @Query("DELETE FROM ai_chat_messages WHERE modeId = :modeId")
    suspend fun clearMode(modeId: String)
}

@Dao
interface ChallengeAttemptDao {
    @Query("SELECT * FROM challenge_attempts ORDER BY completedAt DESC")
    fun observeAll(): Flow<List<ChallengeAttemptEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(attempt: ChallengeAttemptEntity)
}

@Dao
interface MasteredTermDao {
    @Query("SELECT * FROM mastered_terms")
    fun observeAll(): Flow<List<MasteredTermEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(term: MasteredTermEntity)

    @Query("DELETE FROM mastered_terms WHERE termId = :termId")
    suspend fun delete(termId: String)
}

@Dao
interface UserProfileDao {
    @Query("SELECT * FROM user_profile WHERE id = 1")
    fun observe(): Flow<UserProfileEntity?>

    @Query("SELECT * FROM user_profile WHERE id = 1")
    suspend fun getOnce(): UserProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(profile: UserProfileEntity)
}
