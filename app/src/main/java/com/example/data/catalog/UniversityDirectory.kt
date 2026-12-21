package com.example.data.catalog

import com.example.data.model.University

object UniversityDirectory {
    val all: List<University> = universitiesSouth + universitiesCentral + universitiesNorth

    private val byCode: Map<String, University> = all.associateBy { it.code }

    val totalCount: Int get() = all.size
    val southCount: Int get() = universitiesSouth.size
    val centralCount: Int get() = universitiesCentral.size
    val northCount: Int get() = universitiesNorth.size

    fun findByCode(code: String): University? = byCode[code.trim().uppercase()]

    fun filterByRegion(region: String): List<University> =
        if (region == "ALL") all else all.filter { it.region == region }
}
