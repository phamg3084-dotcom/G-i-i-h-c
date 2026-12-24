package com.example.data.catalog

import com.example.data.model.AdmissionRecord

// Dữ liệu tuyển sinh Trường Đại học Văn Lang (VLU · Mã Bộ GD&ĐT: DVL)
// Nguồn điểm: diemthi.tuyensinh247.com/diem-chuan/dai-hoc-van-lang-DVL.html, vlu.edu.vn, chinhphu.vn, vietnamnet.vn (THPTQG thang 30, 2024–2026)
// Nguồn học phí: khoahoc.vietjack.com/tuyen-sinh/1431/... & vlu.edu.vn (2026–2027; tăng tối đa 8%/năm)
object DvlAdmissionsDb {
    private const val T_Y_RHM = "80–100 triệu/HK (~150–196 triệu/năm)"
    private const val T_DUOC = "~70–90 triệu/năm (chuẩn)"
    private const val T_HEALTH_OTHER = "3,5–4,8 triệu/TC (tùy học phần)"
    private const val T_IT_ENG = "30–38 triệu/HK (chuẩn)"
    private const val T_BIZ_LAW = "28–35 triệu/HK (chuẩn)"
    private const val T_MEDIA_ART = "30–45 triệu/HK (chuẩn)"

    private val healthY = listOf("A00", "A02", "B00", "B03", "B08", "D07", "X09", "X10")
    private val healthDuocDd = listOf("A02", "B00", "B03", "B08")
    private val itSoftCombos = listOf("A00", "A01", "C01", "D01", "X02", "X06", "X26")
    private val engBuildCombos = listOf("A00", "A01", "D01", "X06", "X26")
    private val foodCombos = listOf("A00", "A01", "A02", "B00", "B03", "B08", "C02", "D07")
    private val bizCombos = listOf("A00", "A01", "C01", "D01", "D07", "D10", "X25")
    private val lawCombos = listOf("C00", "D01", "D09", "D10", "D14", "D15", "X25")
    private val mediaCombos = listOf("A00", "A01", "C00", "C01", "D01", "X78")
    private val designCombos = listOf("H01", "H04", "H06", "H07", "H08")
    private val tourCombos = listOf("A00", "A01", "C00", "D01")

    val records: List<AdmissionRecord> = listOf(
        // 1. Y – DƯỢC – KHOA HỌC SỨC KHỎE
        rec("DVL", "Y khoa", healthY, 22.50, 20.50, 22.00, "Thấp", null, T_Y_RHM, "7720101 · Đầy đủ 3 năm THPTQG (2026: học bạ 23, V-ACT 750, HSA 90, TSA 65).", "Khám chữa bệnh trực tiếp, trách nhiệm pháp lý & chuyên môn cao."),
        rec("DVL", "Răng - Hàm - Mặt", healthY, 22.50, 20.50, 22.00, "Thấp", null, T_Y_RHM, "7720501 · Đầy đủ 3 năm THPTQG (2026: học bạ 23, V-ACT 750, HSA 90, TSA 65).", "Thao tác lâm sàng chính xác bằng tay khó tự động hóa."),
        rec("DVL", "Dược học", healthDuocDd, 21.00, 19.00, 20.00, "Trung bình", null, T_DUOC, "7720201 · Đầy đủ 3 năm THPTQG (2026: học bạ 22, V-ACT 700, HSA 85, TSA 65)."),
        rec("DVL", "Điều dưỡng", healthDuocDd, 19.00, 17.00, 18.00, "Thấp", null, T_HEALTH_OTHER, "7720301 · Đầy đủ 3 năm THPTQG (2026: học bạ 19, V-ACT 650, HSA 75, TSA 55)."),
        rec("DVL", "Kỹ thuật Xét nghiệm y học", healthDuocDd, 19.00, 17.00, 18.00, "Trung bình", null, T_HEALTH_OTHER, "7720601 · Đầy đủ 3 năm THPTQG (2026: học bạ 19, V-ACT 650)."),

        // 2. CNTT – DỮ LIỆU – AI
        rec("DVL", "Công nghệ thông tin", listOf("A00", "A01", "C01", "X02", "X26"), 16.00, 15.00, 15.00, "Trung bình", null, T_IT_ENG, "7480201 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Kỹ thuật phần mềm", itSoftCombos, 16.00, 15.00, 15.00, "Trung bình", null, T_IT_ENG, "7480103 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Trí tuệ nhân tạo", itSoftCombos, 16.00, 15.00, 15.00, "Thấp", null, T_IT_ENG, "7480108 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Khoa học dữ liệu", itSoftCombos, 16.00, 15.00, 15.00, "Trung bình", null, T_IT_ENG, "7480107 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Hệ thống thông tin quản lý", itSoftCombos, 16.00, 15.00, 15.00, "Trung bình", null, T_IT_ENG, "7340405 · Đầy đủ 3 năm THPTQG."),

        // 3. KỸ THUẬT – CÔNG NGHỆ – XÂY DỰNG – MÔI TRƯỜNG
        rec("DVL", "Logistics và Quản lý chuỗi cung ứng", itSoftCombos, 16.00, 15.00, 15.00, "Trung bình", null, T_IT_ENG, "7510605 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Kỹ thuật xây dựng", engBuildCombos, 16.00, 15.00, 15.00, "Thấp", null, T_IT_ENG, "7580201 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Quản lý xây dựng", engBuildCombos, 16.00, 15.00, 15.00, "Thấp", null, T_IT_ENG, "7580302 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Kỹ thuật nhiệt", engBuildCombos, 16.00, 15.00, 15.00, "Thấp", null, T_IT_ENG, "7520115 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Công nghệ sinh học", listOf("A02", "B00", "B08"), 16.00, 15.00, 15.00, "Thấp", null, T_IT_ENG, "7420201 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Công nghệ thực phẩm", foodCombos, 16.00, 15.00, 15.00, "Thấp", null, T_IT_ENG, "7540101 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Quản lý tài nguyên và môi trường", listOf("A00", "A01", "B00", "D01"), 16.00, 15.00, 15.00, "Thấp", null, T_IT_ENG, "7850101 · Đầy đủ 3 năm THPTQG."),

        // 4. KINH TẾ – TÀI CHÍNH – QUẢN TRỊ
        rec("DVL", "Quản trị kinh doanh", bizCombos, 16.00, 15.00, 15.00, "Trung bình", null, T_BIZ_LAW, "7340101 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Marketing", bizCombos, 16.00, 15.00, 15.00, "Trung bình", null, T_BIZ_LAW, "7340115 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Kinh doanh quốc tế", bizCombos, 16.00, 15.00, 15.00, "Trung bình", null, T_BIZ_LAW, "7340120 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Kinh tế quốc tế", bizCombos, 16.00, 15.00, 15.00, "Trung bình", null, T_BIZ_LAW, "7310106 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Kinh doanh thương mại", bizCombos, 16.00, 15.00, 15.00, "Trung bình", null, T_BIZ_LAW, "7340121 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Tài chính - Ngân hàng", bizCombos, 16.00, 15.00, 15.00, "Trung bình", null, T_BIZ_LAW, "7340201 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Công nghệ tài chính", bizCombos, 16.00, 15.00, 15.00, "Trung bình", null, T_BIZ_LAW, "7340205 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Kế toán", bizCombos, 16.00, 15.00, 15.00, "Cao", null, T_BIZ_LAW, "7340301 · Đầy đủ 3 năm THPTQG.", "Tự động hóa chứng từ và hạch toán cơ bản đang phổ biến."),
        rec("DVL", "Thương mại điện tử", bizCombos, 16.00, 15.00, 15.00, "Trung bình", null, T_BIZ_LAW, "7340122 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Bất động sản", bizCombos, 16.00, 15.00, 15.00, "Trung bình", null, T_BIZ_LAW, "7340116 · Đầy đủ 3 năm THPTQG."),

        // 5. LUẬT – XÃ HỘI – TÂM LÝ – NGÔN NGỮ
        rec("DVL", "Luật", lawCombos, 16.00, 15.00, 20.00, "Trung bình", null, T_BIZ_LAW, "7380101 · Đầy đủ 3 năm THPTQG (2026: học bạ 20, V-ACT 700, HSA 80, TSA 60)."),
        rec("DVL", "Luật kinh tế", lawCombos, 16.00, 15.00, 20.00, "Trung bình", null, T_BIZ_LAW, "7380107 · Đầy đủ 3 năm THPTQG (2026: học bạ 20, V-ACT 700, HSA 80, TSA 60)."),
        rec("DVL", "Tâm lý học", listOf("B03", "B08", "C02", "D01"), 16.00, 15.00, 15.00, "Thấp", null, T_BIZ_LAW, "7310401 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Đông phương học", listOf("C00", "D01"), 16.00, 15.00, 15.00, "Trung bình", null, T_BIZ_LAW, "7310608 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Văn học ứng dụng", listOf("C00", "D01"), 16.00, 15.00, 15.00, "Trung bình", null, T_BIZ_LAW, "Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Ngôn ngữ Anh", listOf("D01", "D14", "D15", "X78"), 16.00, 15.00, 15.00, "Cao", null, T_BIZ_LAW, "7220201 · Đầy đủ 3 năm THPTQG.", "AI dịch thuật & soạn thảo tự động phát triển mạnh."),
        rec("DVL", "Ngôn ngữ Trung Quốc", listOf("D01", "D04"), 16.00, 15.00, 15.00, "Cao", null, T_BIZ_LAW, "7220204 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Ngôn ngữ Hàn Quốc", listOf("D01", "D15"), 16.00, 15.00, 15.00, "Cao", null, T_BIZ_LAW, "7220210 · Đầy đủ 3 năm THPTQG."),

        // 6. TRUYỀN THÔNG – DU LỊCH – KHÁCH SẠN – SỰ KIỆN
        rec("DVL", "Quan hệ công chúng", mediaCombos, 16.00, 15.00, 15.00, "Trung bình", null, T_MEDIA_ART, "7320108 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Truyền thông đa phương tiện", mediaCombos, 16.00, 15.00, 15.00, "Trung bình", null, T_MEDIA_ART, "7320104 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Công nghệ truyền thông", mediaCombos, 16.00, 15.00, 15.00, "Trung bình", null, T_MEDIA_ART, "7320106 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Truyền thông đại chúng", mediaCombos, 16.00, 15.00, 15.00, "Trung bình", null, T_MEDIA_ART, "Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Công nghệ điện ảnh - truyền hình", mediaCombos, 16.00, 15.00, 15.00, "Trung bình", null, T_MEDIA_ART, "Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Thiết kế âm thanh, ánh sáng", mediaCombos, 16.00, 15.00, 15.00, "Thấp", null, T_MEDIA_ART, "Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Quản trị dịch vụ du lịch và lữ hành", tourCombos, 16.00, 15.00, 15.00, "Trung bình", null, T_BIZ_LAW, "7810103 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Quản trị khách sạn", tourCombos, 16.00, 15.00, 15.00, "Trung bình", null, T_BIZ_LAW, "7810201 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Quản trị nhà hàng và dịch vụ ăn uống", tourCombos, 16.00, 15.00, 15.00, "Thấp", null, T_BIZ_LAW, "7810202 · Đầy đủ 3 năm THPTQG."),
        rec("DVL", "Tổ chức sự kiện", tourCombos, 16.00, 15.00, 15.00, "Trung bình", null, T_BIZ_LAW, "Đầy đủ 3 năm THPTQG."),

        // 7. KIẾN TRÚC – THIẾT KẾ – NGHỆ THUẬT
        rec("DVL", "Kiến trúc", listOf("H02", "V00", "V01"), 16.00, 15.00, 15.00, "Thấp", null, T_MEDIA_ART, "7580101 · Đầy đủ 3 năm THPTQG (có môn năng khiếu Vẽ)."),
        rec("DVL", "Thiết kế đồ họa", designCombos, 16.00, 15.00, 15.00, "Trung bình", null, T_MEDIA_ART, "7210403 · Đầy đủ 3 năm THPTQG (có môn năng khiếu Vẽ)."),
        rec("DVL", "Thiết kế nội thất", designCombos, 16.00, 15.00, 15.00, "Thấp", null, T_MEDIA_ART, "7580108 · Đầy đủ 3 năm THPTQG (có môn năng khiếu Vẽ)."),
        rec("DVL", "Thiết kế thời trang", designCombos, 16.00, 15.00, 15.00, "Trung bình", null, T_MEDIA_ART, "7210404 · Đầy đủ 3 năm THPTQG (có môn năng khiếu Vẽ)."),
        rec("DVL", "Thiết kế công nghiệp", designCombos, 16.00, 15.00, 15.00, "Thấp", null, T_MEDIA_ART, "7210402 · Đầy đủ 3 năm THPTQG (có môn năng khiếu Vẽ)."),
        rec("DVL", "Thiết kế mỹ thuật số", designCombos, 16.00, 15.00, 15.00, "Trung bình", null, T_MEDIA_ART, "Đầy đủ 3 năm THPTQG (có môn năng khiếu Vẽ)."),
        rec("DVL", "Thanh nhạc", listOf("S00"), 18.00, 18.00, 18.00, "Thấp", null, T_MEDIA_ART, "7210205 · Đầy đủ 3 năm · Nhóm Nghệ thuật (yêu cầu NK1≥5, NK2≥7)."),
        rec("DVL", "Piano", listOf("N00"), 18.00, 18.00, 18.00, "Thấp", null, T_MEDIA_ART, "7210208 · Đầy đủ 3 năm · Nhóm Nghệ thuật (yêu cầu NK1≥5, NK2≥7)."),
        rec("DVL", "Diễn viên kịch, điện ảnh - truyền hình", listOf("S00"), 18.00, 18.00, 18.00, "Thấp", null, T_MEDIA_ART, "7210234 · Đầy đủ 3 năm · Nhóm Nghệ thuật (yêu cầu NK1≥5, NK2≥7)."),
        rec("DVL", "Đạo diễn điện ảnh - truyền hình", listOf("S00"), 18.00, 18.00, 18.00, "Thấp", null, T_MEDIA_ART, "7210235 · Đầy đủ 3 năm · Nhóm Nghệ thuật (yêu cầu NK1≥5, NK2≥7)."),
    )
}
