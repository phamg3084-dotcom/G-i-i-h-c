package com.example.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Index
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.model.AdmissionRecord
import kotlinx.coroutines.flow.Flow

@Entity(
    tableName = "admissions",
    indices = [Index(value = ["uniCode", "major"], unique = true)]
)
data class AdmissionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val uniCode: String,
    val uniName: String,
    val region: String,
    val province: String,
    val type: String,
    val major: String,
    val combosCsv: String,
    val score2024: Double?,
    val score2025: Double?,
    val score2026: Double?,
    val aiRisk: String,
    val aiReason: String,
    val employment: String,
    val tuition: String,
    val note: String,
    val origin: String,
) {
    fun toDomain(): AdmissionRecord = AdmissionRecord(
        id = id,
        uniCode = uniCode,
        uniName = uniName,
        region = region,
        province = province,
        type = type,
        major = major,
        combos = if (combosCsv.isBlank()) emptyList() else combosCsv.split(",").map { it.trim() }.filter { it.isNotEmpty() },
        score2024 = score2024,
        score2025 = score2025,
        score2026 = score2026,
        aiRisk = aiRisk,
        aiReason = aiReason,
        employment = employment,
        tuition = tuition,
        note = note,
        origin = origin,
    )

    companion object {
        fun fromDomain(record: AdmissionRecord): AdmissionEntity = AdmissionEntity(
            id = record.id,
            uniCode = record.uniCode.uppercase().trim(),
            uniName = record.uniName.trim(),
            region = record.region.trim(),
            province = record.province.trim(),
            type = record.type.trim(),
            major = record.major.trim(),
            combosCsv = record.combos.joinToString(",") { it.trim().uppercase() },
            score2024 = record.score2024,
            score2025 = record.score2025,
            score2026 = record.score2026,
            aiRisk = record.aiRisk,
            aiReason = record.aiReason,
            employment = record.employment.ifBlank { "Chưa công bố" },
            tuition = record.tuition.ifBlank { "Chưa công bố" },
            note = record.note,
            origin = record.origin,
        )
    }
}

@Dao
interface AdmissionDao {
    @Query("SELECT * FROM admissions ORDER BY id DESC")
    fun observeAll(): Flow<List<AdmissionEntity>>

    @Query("SELECT COUNT(*) FROM admissions")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<AdmissionEntity>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertMissing(items: List<AdmissionEntity>)

    @Query("SELECT * FROM admissions WHERE origin = 'verified'")
    suspend fun getAllVerified(): List<AdmissionEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: AdmissionEntity): Long

    @Query("DELETE FROM admissions WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM admissions")
    suspend fun deleteAll()
}

@Database(entities = [AdmissionEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun admissionDao(): AdmissionDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "tra_cuu_dai_hoc.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
