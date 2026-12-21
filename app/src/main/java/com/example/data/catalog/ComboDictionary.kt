package com.example.data.catalog

import com.example.data.model.ComboGroup

object ComboDictionary {
    val groups: List<ComboGroup> = listOf(
        ComboGroup(
            code = "A",
            shortLabel = "Khối A",
            title = "Khối A (Tự nhiên – Kỹ thuật)",
            items = linkedMapOf(
                "A00" to "Toán, Vật lí, Hóa học",
                "A01" to "Toán, Vật lí, Tiếng Anh",
                "A02" to "Toán, Vật lí, Sinh học",
                "A03" to "Toán, Vật lí, Lịch sử",
                "A04" to "Toán, Vật lí, Địa lí",
                "A05" to "Toán, Hóa học, Lịch sử",
                "A06" to "Toán, Hóa học, Địa lí",
                "A07" to "Toán, Lịch sử, Địa lí",
                "A08" to "Toán, Lịch sử, GDKT&PL",
                "A09" to "Toán, Địa lí, GDKT&PL",
                "A10" to "Toán, Vật lí, GDKT&PL",
                "A11" to "Toán, Hóa học, GDKT&PL",
                "A12" to "Toán, Khoa học tự nhiên, KHXH",
                "A14" to "Toán, Khoa học tự nhiên, Địa lí",
                "A15" to "Toán, Khoa học tự nhiên, GDKT&PL",
                "A16" to "Toán, Khoa học tự nhiên, Ngữ văn",
                "A17" to "Toán, Vật lí, KHXH",
                "A18" to "Toán, Hóa học, KHXH",
            ),
        ),
        ComboGroup(
            code = "B",
            shortLabel = "Khối B",
            title = "Khối B (Y – Dược – Sinh – Nông Lâm)",
            items = linkedMapOf(
                "B00" to "Toán, Hóa học, Sinh học",
                "B01" to "Toán, Sinh học, Lịch sử",
                "B02" to "Toán, Sinh học, Địa lí",
                "B03" to "Toán, Sinh học, Ngữ văn",
                "B04" to "Toán, Sinh học, GDKT&PL",
                "B05" to "Toán, Sinh học, KHXH",
                "B08" to "Toán, Sinh học, Tiếng Anh",
            ),
        ),
        ComboGroup(
            code = "C",
            shortLabel = "Khối C",
            title = "Khối C (Xã hội – Nhân văn – Sư phạm)",
            items = linkedMapOf(
                "C00" to "Ngữ văn, Lịch sử, Địa lí",
                "C01" to "Ngữ văn, Toán, Vật lí",
                "C02" to "Ngữ văn, Toán, Hóa học",
                "C03" to "Ngữ văn, Toán, Lịch sử",
                "C04" to "Ngữ văn, Toán, Địa lí",
                "C05" to "Ngữ văn, Vật lí, Hóa học",
                "C06" to "Ngữ văn, Vật lí, Sinh học",
                "C07" to "Ngữ văn, Vật lí, Lịch sử",
                "C08" to "Ngữ văn, Hóa học, Sinh học",
                "C09" to "Ngữ văn, Vật lí, Địa lí",
                "C10" to "Ngữ văn, Hóa học, Lịch sử",
                "C12" to "Ngữ văn, Sinh học, Lịch sử",
                "C13" to "Ngữ văn, Sinh học, Địa lí",
                "C14" to "Ngữ văn, Toán, GDKT&PL",
                "C15" to "Ngữ văn, Toán, KHXH",
                "C16" to "Ngữ văn, Vật lí, GDKT&PL",
                "C17" to "Ngữ văn, Hóa học, GDKT&PL",
                "C19" to "Ngữ văn, Lịch sử, GDKT&PL",
                "C20" to "Ngữ văn, Địa lí, GDKT&PL",
            ),
        ),
        ComboGroup(
            code = "D",
            shortLabel = "Khối D",
            title = "Khối D (Ngoại ngữ – Kinh tế – Truyền thông)",
            items = linkedMapOf(
                "D01" to "Toán, Ngữ văn, Tiếng Anh",
                "D02" to "Toán, Ngữ văn, Tiếng Nga",
                "D03" to "Toán, Ngữ văn, Tiếng Pháp",
                "D04" to "Toán, Ngữ văn, Tiếng Trung",
                "D05" to "Toán, Ngữ văn, Tiếng Đức",
                "D06" to "Toán, Ngữ văn, Tiếng Nhật",
                "D07" to "Toán, Hóa học, Tiếng Anh",
                "D08" to "Toán, Sinh học, Tiếng Anh",
                "D09" to "Toán, Lịch sử, Tiếng Anh",
                "D10" to "Toán, Địa lí, Tiếng Anh",
                "D11" to "Ngữ văn, Vật lí, Tiếng Anh",
                "D12" to "Ngữ văn, Hóa học, Tiếng Anh",
                "D13" to "Ngữ văn, Sinh học, Tiếng Anh",
                "D14" to "Ngữ văn, Lịch sử, Tiếng Anh",
                "D15" to "Ngữ văn, Địa lí, Tiếng Anh",
                "D66" to "Ngữ văn, GDKT&PL, Tiếng Anh",
                "D78" to "Ngữ văn, KHXH, Tiếng Anh",
                "D84" to "Toán, GDKT&PL, Tiếng Anh",
                "D90" to "Toán, KHTN, Tiếng Anh",
                "D96" to "Toán, KHXH, Tiếng Anh",
            ),
        ),
        ComboGroup(
            code = "X",
            shortLabel = "Khối X (2018)",
            title = "Khối X (Mới GDPT 2018: Tin học, Công nghệ, GDKT&PL)",
            items = linkedMapOf(
                "X01" to "Toán, Ngữ văn, GDKT&PL",
                "X02" to "Toán, Ngữ văn, Tin học",
                "X03" to "Toán, Ngữ văn, Công nghệ CN",
                "X04" to "Toán, Ngữ văn, Công nghệ NN",
                "X05" to "Toán, Vật lí, GDKT&PL",
                "X06" to "Toán, Vật lí, Tin học",
                "X07" to "Toán, Vật lí, Công nghệ CN",
                "X08" to "Toán, Vật lí, Công nghệ NN",
                "X09" to "Toán, Hóa học, Tin học",
                "X10" to "Toán, Hóa học, Công nghệ CN",
                "X11" to "Toán, Hóa học, Công nghệ NN",
                "X13" to "Toán, Sinh học, GDKT&PL",
                "X14" to "Toán, Sinh học, Tin học",
                "X15" to "Toán, Sinh học, Công nghệ CN",
                "X16" to "Toán, Sinh học, Công nghệ NN",
                "X25" to "Toán, GDKT&PL, Tiếng Anh",
                "X26" to "Toán, Tiếng Anh, Tin học",
                "X27" to "Toán, Tiếng Anh, Công nghệ CN",
                "X28" to "Toán, Tiếng Anh, Công nghệ NN",
                "X70" to "Ngữ văn, Lịch sử, GDKT&PL",
                "X74" to "Ngữ văn, Địa lí, GDKT&PL",
                "X78" to "Ngữ văn, GDKT&PL, Tiếng Anh",
            ),
        ),
        ComboGroup(
            code = "T",
            shortLabel = "Khối T (TDTT)",
            title = "Khối T (Năng khiếu TDTT)",
            items = linkedMapOf(
                "T00" to "Toán, Sinh học, NK TDTT",
                "T01" to "Toán, Ngữ văn, NK TDTT",
                "T02" to "Ngữ văn, Sinh học, NK TDTT",
                "T03" to "Ngữ văn, Địa lí, NK TDTT",
                "T04" to "Toán, Vật lí, NK TDTT",
                "T05" to "Ngữ văn, GDKT&PL, NK TDTT",
                "T06" to "Toán, Địa lí, NK TDTT",
                "T07" to "Ngữ văn, Địa lí, NK TDTT",
            ),
        ),
    )

    private val allCombos: Map<String, String> = buildMap {
        groups.forEach { putAll(it.items) }
        // Common aptitude combos for Architecture / Fine Arts / Preschool
        put("V00", "Toán, Vật lí, Vẽ mỹ thuật")
        put("V01", "Toán, Ngữ văn, Vẽ mỹ thuật")
        put("V02", "Vẽ mỹ thuật, Toán, Tiếng Anh")
        put("H00", "Ngữ văn, NK vẽ NT 1, NK vẽ NT 2")
        put("H01", "Toán, Ngữ văn, Vẽ mỹ thuật")
        put("M00", "Ngữ văn, Toán, NK Mầm non")
        put("M01", "Ngữ văn, Lịch sử, NK Mầm non")
        put("N00", "Ngữ văn, NK Âm nhạc 1, NK Âm nhạc 2")
    }

    fun getGroup(blockCode: String): ComboGroup? =
        groups.find { it.code.equals(blockCode, ignoreCase = true) }

    fun getSubjects(code: String): String {
        val key = code.trim().uppercase()
        return allCombos[key] ?: "Xem chi tiết đề án tuyển sinh trường"
    }
}
