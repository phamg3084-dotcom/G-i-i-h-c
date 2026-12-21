package com.example.data.repository

import com.example.data.catalog.DefaultAdmissionsDb
import com.example.data.local.AdmissionDao
import com.example.data.local.AdmissionEntity
import com.example.data.model.AdmissionRecord
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject

class AdmissionRepository(private val dao: AdmissionDao) {
    val allAdmissions: Flow<List<AdmissionRecord>> =
        dao.observeAll().map { list -> list.map { it.toDomain() } }

    suspend fun ensureSeeded() = withContext(Dispatchers.IO) {
        if (dao.count() == 0) {
            seedDefaults()
        }
    }

    suspend fun resetToDefault() = withContext(Dispatchers.IO) {
        dao.deleteAll()
        seedDefaults()
    }

    private suspend fun seedDefaults() {
        val entities = DefaultAdmissionsDb.verifiedRecords.map {
            AdmissionEntity.fromDomain(it.copy(id = 0))
        }
        dao.insertAll(entities)
    }

    suspend fun saveRecord(record: AdmissionRecord) = withContext(Dispatchers.IO) {
        dao.insert(AdmissionEntity.fromDomain(record.copy(id = 0, origin = "verified")))
    }

    suspend fun saveRecords(records: List<AdmissionRecord>) = withContext(Dispatchers.IO) {
        val entities = records.map {
            AdmissionEntity.fromDomain(it.copy(id = 0, origin = "verified"))
        }
        dao.insertAll(entities)
    }

    suspend fun deleteRecord(id: Long) = withContext(Dispatchers.IO) {
        dao.deleteById(id)
    }

    fun exportCsv(records: List<AdmissionRecord>): String {
        val header = "uniCode,uniName,region,province,type,major,combos,score2024,score2025,score2026,aiRisk,employment,tuition,note"
        fun esc(s: String?) = "\"${(s ?: "").replace("\"", "\"\"")}\""
        val lines = records.map { x ->
            listOf(
                x.uniCode,
                x.uniName,
                x.region,
                x.province,
                x.type,
                x.major,
                x.combos.joinToString(";"),
                x.score2024?.toString() ?: "",
                x.score2025?.toString() ?: "",
                x.score2026?.toString() ?: "",
                x.aiRisk,
                x.employment,
                x.tuition,
                x.note,
            ).joinToString(",") { esc(it) }
        }
        return "\uFEFF" + (listOf(header) + lines).joinToString("\n")
    }

    fun exportJson(records: List<AdmissionRecord>): String {
        val arr = JSONArray()
        records.forEach { r ->
            val obj = JSONObject().apply {
                put("uniCode", r.uniCode)
                put("uniName", r.uniName)
                put("region", r.region)
                put("province", r.province)
                put("type", r.type)
                put("major", r.major)
                put("combos", JSONArray(r.combos))
                put("score2024", r.score2024 ?: JSONObject.NULL)
                put("score2025", r.score2025 ?: JSONObject.NULL)
                put("score2026", r.score2026 ?: JSONObject.NULL)
                put("aiRisk", r.aiRisk)
                put("aiReason", r.aiReason)
                put("employment", r.employment)
                put("tuition", r.tuition)
                put("note", r.note)
            }
            arr.put(obj)
        }
        return arr.toString(2)
    }
}
