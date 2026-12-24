package com.example.data.catalog

import com.example.data.model.AdmissionRecord

// Dữ liệu tuyển sinh Trường Đại học Nam Cần Thơ (DNC)
// Nguồn điểm: diemthi.tuyensinh247.com/diem-chuan/dai-hoc-nam-can-tho-DNC.html & công bố DNC 2024–2026
// Nguồn học phí: khoahoc.vietjack.com/tuyen-sinh/1074/... & nctu.edu.vn (2026–2027)
object DncAdmissionsDb {
    private const val T_Y_RHM = "48–50 triệu/HK (~144–150 triệu/năm)"
    private const val T_YHDP = "~33 triệu/HK"
    private const val T_DUOC = "~27 triệu/HK (~81 triệu/năm)"
    private const val T_HEALTH_OTHER = "16–23 triệu/HK"
    private const val T_IT = "14–15 triệu/HK (tín chỉ)"
    private const val T_ENG = "14–19 triệu/HK (tín chỉ)"
    private const val T_BIZ_SOC = "10–13 triệu/HK (tín chỉ)"

    val records: List<AdmissionRecord> = listOf(
        // 1. SỨC KHỎE – Y DƯỢC (772)
        rec("DNC", "Y khoa", listOf("A00", "B00", "B08", "D07"), 22.50, 20.50, 22.00, "Thấp", null, T_Y_RHM, "7720101 · Đầy đủ 3 năm, cao nhất DNC 2026 (gồm cả Y khoa Quốc tế).", "Khám chữa bệnh lâm sàng đòi hỏi bác sĩ trực tiếp."),
        rec("DNC", "Răng - Hàm - Mặt", listOf("A00", "B00", "B08", "D07"), 22.50, 20.50, 22.00, "Thấp", null, T_Y_RHM, "7720501 · Đầy đủ 3 năm, đồng cao nhất DNC 2026."),
        rec("DNC", "Dược học", listOf("A00", "B00", "B08", "D07"), 21.00, 19.00, 20.00, "Trung bình", null, T_DUOC, "7720201 · Đầy đủ 3 năm."),
        rec("DNC", "Y học dự phòng", listOf("A00", "B00", "B08"), null, null, 18.00, "Thấp", null, T_YHDP, "7720110."),
        rec("DNC", "Điều dưỡng", listOf("A00", "B00", "B08"), null, null, 18.00, "Thấp", null, T_HEALTH_OTHER, "7720301."),
        rec("DNC", "Kỹ thuật Xét nghiệm y học", listOf("A00", "B00", "B08"), null, null, 18.00, "Trung bình", null, T_HEALTH_OTHER, "7720601."),
        rec("DNC", "Kỹ thuật Hình ảnh y học", listOf("A00", "B00", "B08"), null, null, 18.00, "Trung bình", null, T_HEALTH_OTHER, "7720602."),
        rec("DNC", "Quản lý bệnh viện", listOf("A00", "A01", "B00", "D01"), null, null, 15.00, "Trung bình", null, T_HEALTH_OTHER, "7720802."),

        // 2. CNTT – PHẦN MỀM – AI – AN TOÀN THÔNG TIN (748)
        rec("DNC", "Công nghệ thông tin", listOf("A00", "A01", "A02", "C01", "D01", "X06", "X08", "X25", "X26"), 16.00, 15.00, 15.00, "Trung bình", null, T_IT, "7480201 · Đầy đủ 3 năm."),
        rec("DNC", "Khoa học máy tính", listOf("A00", "A01", "A02", "C01", "D01", "X06", "X26"), null, null, 15.00, "Trung bình", null, T_IT, "7480101 · Gồm chuyên ngành Thiết kế vi mạch bán dẫn."),
        rec("DNC", "Kỹ thuật phần mềm", listOf("A00", "A01", "A02", "C01", "D01", "X06", "X26"), null, null, 15.00, "Trung bình", null, T_IT, "7480103."),
        rec("DNC", "Mạng máy tính và truyền thông dữ liệu", listOf("A00", "A01", "C01", "D01", "X06", "X26"), null, null, 15.00, "Trung bình", null, T_IT, "7480102."),
        rec("DNC", "An toàn thông tin", listOf("A00", "A01", "C01", "D01", "X06", "X26"), null, null, 15.00, "Thấp", null, T_IT, "7480202."),
        rec("DNC", "Trí tuệ nhân tạo", listOf("A00", "A01", "C01", "D01", "X06", "X26"), null, null, 15.00, "Thấp", null, T_IT, "7480107."),

        // 3. KỸ THUẬT – Ô TÔ – ĐIỆN – XÂY DỰNG – KIẾN TRÚC (751, 752, 758)
        rec("DNC", "Công nghệ kỹ thuật ô tô", listOf("A00", "A01", "C01", "X06", "X07"), 16.00, 15.00, 15.00, "Thấp", null, T_ENG, "7510205 · Đầy đủ 3 năm (gồm Ô tô điện)."),
        rec("DNC", "Kỹ thuật cơ khí động lực", listOf("A00", "A01", "C01", "X06", "X07"), null, null, 15.00, "Thấp", null, T_ENG, "7520116."),
        rec("DNC", "Công nghệ kỹ thuật điện, điện tử", listOf("A00", "A01", "C01", "X06", "X07"), null, null, 15.00, "Thấp", null, T_ENG, "7510301."),
        rec("DNC", "Kỹ thuật điện", listOf("A00", "A01", "C01", "X06", "X07"), null, null, 15.00, "Thấp", null, T_ENG, "7520201."),
        rec("DNC", "Công nghệ kỹ thuật hóa học", listOf("A00", "B00", "D07", "X10", "X11"), null, null, 15.00, "Thấp", null, T_ENG, "7510401."),
        rec("DNC", "Kỹ thuật xây dựng", listOf("A00", "A01", "C01", "D01", "X07"), 16.00, 15.00, 15.00, "Thấp", null, T_ENG, "7580201 · Đầy đủ 3 năm."),
        rec("DNC", "Kiến trúc", listOf("V00", "V01", "V02"), 16.00, 15.00, 15.00, "Thấp", null, T_ENG, "7580101 · Đầy đủ 3 năm; có xét môn năng khiếu Vẽ."),
        rec("DNC", "Quản lý xây dựng", listOf("A00", "A01", "C01", "D01"), null, null, 15.00, "Thấp", null, T_ENG, "7580302."),

        // 4. KINH TẾ – QUẢN TRỊ – TÀI CHÍNH – BẤT ĐỘNG SẢN (731, 734)
        rec("DNC", "Quản trị kinh doanh", listOf("A00", "A01", "C03", "C04", "D01", "D10", "X17", "X26"), null, null, 15.00, "Trung bình", null, T_BIZ_SOC, "7340101."),
        rec("DNC", "Marketing", listOf("A00", "A01", "C03", "C04", "D01", "D10", "D14", "X17", "X26"), null, null, 15.00, "Trung bình", null, T_BIZ_SOC, "7340115."),
        rec("DNC", "Bất động sản", listOf("A00", "A01", "B00", "C03", "C04", "C05", "D01", "X25", "X26"), null, null, 15.00, "Trung bình", null, T_BIZ_SOC, "7340116."),
        rec("DNC", "Kinh doanh quốc tế", listOf("A00", "A01", "C03", "C04", "D01", "D10", "X17", "X26"), null, null, 15.00, "Trung bình", null, T_BIZ_SOC, "7340120."),
        rec("DNC", "Kinh doanh thương mại", listOf("A00", "A01", "C03", "C04", "D01", "D10", "X17", "X26"), null, null, 15.00, "Trung bình", null, T_BIZ_SOC, "7340121."),
        rec("DNC", "Thương mại điện tử", listOf("A00", "A01", "C03", "C04", "D01", "D10", "D14", "X17", "X26"), null, null, 15.00, "Trung bình", null, T_BIZ_SOC, "7340122."),
        rec("DNC", "Tài chính - Ngân hàng", listOf("A00", "A01", "C03", "C04", "D01", "D10", "X17", "X26"), null, null, 15.00, "Trung bình", null, T_BIZ_SOC, "7340201."),
        rec("DNC", "Kế toán", listOf("A00", "A01", "C03", "C04", "D01", "D10", "D14", "X17", "X26"), null, null, 15.00, "Cao", null, T_BIZ_SOC, "7340301."),
        rec("DNC", "Kinh tế số", listOf("A00", "A01", "C03", "C04", "D01", "X26"), null, null, 15.00, "Trung bình", null, T_BIZ_SOC, "7310109."),

        // 5. LUẬT – NGÔN NGỮ – TRUYỀN THÔNG – THIẾT KẾ – DU LỊCH – MÔI TRƯỜNG
        rec("DNC", "Luật", listOf("C00", "C03", "C04", "D01", "D14", "D15", "X17", "X26", "Y07"), 16.00, 15.00, 15.00, "Trung bình", null, T_BIZ_SOC, "7380101 · Đầy đủ 3 năm."),
        rec("DNC", "Luật kinh tế", listOf("C00", "C03", "C04", "D01", "D14", "D15", "X17", "X26", "Y07"), 16.00, 15.00, 15.00, "Trung bình", null, T_BIZ_SOC, "7380107 · Đầy đủ 3 năm."),
        rec("DNC", "Ngôn ngữ Anh", listOf("A01", "D01", "D14", "D15", "X25", "X26", "X56"), null, null, 15.00, "Cao", null, T_BIZ_SOC, "7220201."),
        rec("DNC", "Truyền thông đa phương tiện", listOf("C00", "C03", "D01", "D14", "D15", "X70", "X74"), null, null, 15.00, "Trung bình", null, T_BIZ_SOC, "7320104."),
        rec("DNC", "Quan hệ công chúng", listOf("C00", "C03", "D01", "D14", "D15", "X70", "X74"), null, null, 15.00, "Trung bình", null, T_BIZ_SOC, "7320108."),
        rec("DNC", "Thiết kế đồ họa", listOf("C00", "C03", "D01", "D14", "D15", "D66", "X71", "X75", "Y07"), null, null, 15.00, "Trung bình", null, T_BIZ_SOC, "7210403."),
        rec("DNC", "Quản trị dịch vụ du lịch và lữ hành", listOf("C00", "C03", "C04", "D01", "D14", "D15"), null, null, 15.00, "Trung bình", null, T_BIZ_SOC, "7810103."),
        rec("DNC", "Quản trị khách sạn", listOf("C00", "C03", "C04", "D01", "D14", "D15"), null, null, 15.00, "Trung bình", null, T_BIZ_SOC, "7810201."),
        rec("DNC", "Quản trị nhà hàng và dịch vụ ăn uống", listOf("C00", "C03", "C04", "D01", "D14", "D15"), null, null, 15.00, "Thấp", null, T_BIZ_SOC, "7810202."),
        rec("DNC", "Quản lý đất đai", listOf("A00", "A01", "B00", "C04", "D01"), null, null, 15.00, "Trung bình", null, T_ENG, "7850103."),
        rec("DNC", "Quản lý tài nguyên và môi trường", listOf("A00", "A01", "B00", "C04", "D01"), null, null, 15.00, "Thấp", null, T_ENG, "7850101."),
    )
}
