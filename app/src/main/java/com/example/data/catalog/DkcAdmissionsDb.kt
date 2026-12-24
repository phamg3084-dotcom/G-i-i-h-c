package com.example.data.catalog

import com.example.data.model.AdmissionRecord

// Dữ liệu tuyển sinh Trường Đại học Công nghệ TP.HCM (HUTECH · Mã Bộ GD&ĐT: DKC)
// Nguồn: diemthi.tuyensinh247.com/diem-chuan/dai-hoc-cong-nghe-tphcm-DKC.html, hutech.edu.vn, chinhphu.vn (THPTQG thang 30, 2024–2026)
object DkcAdmissionsDb {
    private val healthY = listOf("A00", "B00", "B03", "C02", "D07", "D08", "X66")
    private val healthDuoc = listOf("A00", "B00", "C02", "D07", "D08")
    private val healthDd = listOf("A00", "B00", "B03", "D07", "D08")
    private val itCombos = listOf("A00", "A01", "C01", "C02", "C03", "C04", "D01", "D09", "D10", "X01", "X02", "X03", "X07")
    private val engCombos = listOf("A00", "A01", "C01", "C02", "D01", "X02", "X03", "X07")
    private val bizCombos = listOf("A00", "A01", "C00", "C03", "C04", "D01", "D09", "D10", "D14", "D15", "X01")
    private val lawCombos = listOf("A00", "A01", "C00", "C03", "C04", "D01", "D09", "D10", "X01", "X78")
    private val langCombos = listOf("A01", "C00", "D01", "D09", "D14", "D15")
    private val mediaCombos = listOf("C00", "C01", "C04", "D01", "D14", "D15")
    private val designCombos = listOf("A00", "A01", "C01", "C04", "D01")

    val records: List<AdmissionRecord> = listOf(
        // 1. Y – DƯỢC – KHOA HỌC SỨC KHỎE – THÚ Y
        rec("DKC", "Y khoa", healthY, null, null, 22.00, "Thấp", null, null, "Ngành mới 2026 · Cao nhất HUTECH 2026 (học bạ 23, ĐGNL 750, V-SAT 285).", "Khám chữa bệnh trực tiếp, trách nhiệm pháp lý & chuyên môn cao."),
        rec("DKC", "Dược học", healthDuoc, 21.00, 19.00, 20.00, "Trung bình", null, null, "7720201 · Đầy đủ 3 năm THPTQG (2026: học bạ 20, ĐGNL 720, V-SAT 270)."),
        rec("DKC", "Điều dưỡng", healthDd, 19.00, 17.00, 18.00, "Thấp", null, null, "7720301 · Đầy đủ 3 năm THPTQG (2026: học bạ 18, ĐGNL 650, V-SAT 250)."),
        rec("DKC", "Kỹ thuật Xét nghiệm y học", healthDd, 19.00, 17.00, 18.00, "Trung bình", null, null, "7720601 · Đầy đủ 3 năm THPTQG (2026: học bạ 18, ĐGNL 650)."),
        rec("DKC", "Thú y", listOf("A00", "B00", "B03", "C02", "D07", "D08"), 18.00, 15.00, 15.00, "Thấp", null, null, "7640101 · Đầy đủ 3 năm THPTQG."),

        // 2. CNTT – AI – DỮ LIỆU – AN NINH MẠNG
        rec("DKC", "Công nghệ thông tin", itCombos, 21.00, 15.00, 15.00, "Trung bình", null, null, "7480201 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "An toàn thông tin", itCombos, 18.00, 15.00, 15.00, "Thấp", null, null, "7480202 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "An ninh mạng", itCombos, null, null, 15.00, "Thấp", null, null, "Ngành mới 2026."),
        rec("DKC", "Khoa học máy tính", itCombos, null, 15.00, 15.00, "Trung bình", null, null, "7480101 · 2025–2026 THPTQG."),
        rec("DKC", "Khoa học dữ liệu", itCombos, 17.00, 15.00, 15.00, "Trung bình", null, null, "7480107 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Kỹ thuật máy tính", itCombos, null, 15.00, 15.00, "Thấp", null, null, "7480106."),
        rec("DKC", "Trí tuệ nhân tạo", itCombos, null, 15.00, 15.00, "Thấp", null, null, "7480108."),
        rec("DKC", "Kỹ thuật Robot", engCombos, null, 15.00, 15.00, "Thấp"),
        rec("DKC", "Hệ thống thông tin quản lý", bizCombos, 17.00, 15.00, 15.00, "Trung bình", null, null, "7340405 · Đầy đủ 3 năm THPTQG."),

        // 3. KỸ THUẬT – CÔNG NGHỆ – XÂY DỰNG – SINH HỌC – THỰC PHẨM
        rec("DKC", "Công nghệ kỹ thuật ô tô", engCombos, 20.00, 15.00, 15.00, "Thấp", null, null, "7510205 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Kỹ thuật cơ khí", engCombos, 16.00, 15.00, 15.00, "Thấp", null, null, "7520103 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Kỹ thuật cơ điện tử", engCombos, 16.00, 15.00, 15.00, "Thấp", null, null, "7520114 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Kỹ thuật điều khiển và tự động hóa", engCombos, 16.00, 15.00, 15.00, "Thấp", null, null, "7520216 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Kỹ thuật điện", engCombos, null, 15.00, 15.00, "Thấp", null, null, "7520201."),
        rec("DKC", "Công nghệ kỹ thuật điện, điện tử", engCombos, null, 15.00, 15.00, "Thấp", null, null, "7510301."),
        rec("DKC", "Kỹ thuật điện tử - viễn thông", engCombos, null, 15.00, 15.00, "Thấp", null, null, "7520207."),
        rec("DKC", "Kỹ thuật xây dựng", engCombos, 16.00, 15.00, 15.00, "Thấp", null, null, "7580201 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Công nghệ kỹ thuật xây dựng", engCombos, null, 15.00, 15.00, "Thấp", null, null, "7510102."),
        rec("DKC", "Quản lý xây dựng", engCombos, null, 15.00, 15.00, "Thấp", null, null, "7580302."),
        rec("DKC", "Kỹ thuật môi trường", listOf("A00", "A01", "B00", "C02", "D01", "D07"), null, 15.00, 15.00, "Thấp", null, null, "7520320."),
        rec("DKC", "Công nghệ sinh học", listOf("A00", "B00", "B03", "C02", "D07", "D08"), 16.00, 15.00, 15.00, "Thấp", null, null, "7420201 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Công nghệ thực phẩm", listOf("A00", "B00", "B03", "C02", "D07", "D08"), 17.00, 15.00, 15.00, "Thấp", null, null, "7540101 · Đầy đủ 3 năm THPTQG."),

        // 4. KINH TẾ – TÀI CHÍNH – QUẢN TRỊ – LOGISTICS
        rec("DKC", "Quản trị kinh doanh", bizCombos, 20.00, 15.00, 15.00, "Trung bình", null, null, "7340101 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Marketing", bizCombos, 20.00, 15.00, 15.00, "Trung bình", null, null, "7340115 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Digital Marketing", bizCombos, 19.00, 15.00, 15.00, "Trung bình", null, null, "7340115DM · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Logistics và Quản lý chuỗi cung ứng", bizCombos, 19.00, 15.00, 15.00, "Trung bình", null, null, "7510605 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Tài chính - Ngân hàng", bizCombos, 18.00, 15.00, 15.00, "Trung bình", null, null, "7340201 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Công nghệ tài chính", bizCombos, 16.00, 15.00, 15.00, "Trung bình", null, null, "7340205 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Kế toán", bizCombos, 18.00, 15.00, 15.00, "Cao", null, null, "7340301 · Đầy đủ 3 năm THPTQG.", "Tự động hóa chứng từ và hạch toán cơ bản đang phổ biến."),
        rec("DKC", "Kiểm toán", bizCombos, null, 15.00, 15.00, "Trung bình", null, null, "7340302."),
        rec("DKC", "Thương mại điện tử", bizCombos, 18.00, 15.00, 15.00, "Trung bình", null, null, "7340122 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Kinh doanh quốc tế", bizCombos, 17.00, 15.00, 15.00, "Trung bình", null, null, "7340120 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Kinh doanh thương mại", bizCombos, 17.00, 15.00, 15.00, "Trung bình", null, null, "7340121 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Kinh tế quốc tế", bizCombos, 17.00, 15.00, 15.00, "Trung bình", null, null, "7310106 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Kinh tế số", bizCombos, 16.00, 15.00, 15.00, "Trung bình", null, null, "7310109 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Quản trị nhân lực", bizCombos, 16.00, 15.00, 15.00, "Trung bình", null, null, "7340404 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Bất động sản", bizCombos, 16.00, 15.00, 15.00, "Trung bình", null, null, "7340116 · Đầy đủ 3 năm THPTQG."),

        // 5. LUẬT – XÃ HỘI – TÂM LÝ
        rec("DKC", "Luật", lawCombos, 17.00, 15.00, 20.00, "Trung bình", null, null, "7380101 · Đầy đủ 3 năm THPTQG (2026: học bạ 20, ĐGNL 720, V-SAT 270)."),
        rec("DKC", "Luật kinh tế", lawCombos, 17.00, 15.00, 20.00, "Trung bình", null, null, "7380107 · Đầy đủ 3 năm THPTQG (2026: học bạ 20, ĐGNL 720, V-SAT 270)."),
        rec("DKC", "Luật thương mại quốc tế", lawCombos, 16.00, 15.00, 15.00, "Trung bình", null, null, "7380109 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Tâm lý học", bizCombos, 16.00, 15.00, 15.00, "Thấp", null, null, "7310401 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Quan hệ quốc tế", bizCombos, null, 15.00, 15.00, "Trung bình", null, null, "7310206."),
        rec("DKC", "Đông phương học", bizCombos, 16.00, 15.00, 15.00, "Trung bình", null, null, "7310608 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Việt Nam học", bizCombos, null, 15.00, 15.00, "Trung bình", null, null, "7310630."),

        // 6. NGÔN NGỮ – TRUYỀN THÔNG – DU LỊCH – KHÁCH SẠN – THỂ THAO
        rec("DKC", "Ngôn ngữ Anh", langCombos, 17.00, 15.00, 15.00, "Cao", null, null, "7220201 · Đầy đủ 3 năm THPTQG.", "AI dịch thuật & soạn thảo tự động phát triển mạnh."),
        rec("DKC", "Ngôn ngữ Trung Quốc", langCombos, 17.00, 15.00, 15.00, "Cao", null, null, "7220204 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Ngôn ngữ Nhật", langCombos, 17.00, 15.00, 15.00, "Cao", null, null, "7220209 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Ngôn ngữ Hàn Quốc", langCombos, 17.00, 15.00, 15.00, "Cao", null, null, "7220210 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Truyền thông đa phương tiện", mediaCombos, 20.00, 15.00, 15.00, "Trung bình", null, null, "7320104 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Quan hệ công chúng", mediaCombos, 18.00, 15.00, 15.00, "Trung bình", null, null, "7320108 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Công nghệ điện ảnh - truyền hình", mediaCombos, 17.00, 15.00, 15.00, "Trung bình", null, null, "Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Tổ chức sự kiện", bizCombos, 16.00, 15.00, 15.00, "Trung bình", null, null, "Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Quản trị dịch vụ du lịch và lữ hành", bizCombos, 17.00, 15.00, 15.00, "Trung bình", null, null, "7810103 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Quản trị khách sạn", bizCombos, 17.00, 15.00, 15.00, "Trung bình", null, null, "7810201 · Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Quản trị nhà hàng và dịch vụ ăn uống", bizCombos, null, 15.00, 15.00, "Thấp", null, null, "7810202."),
        rec("DKC", "Quản lý thể dục thể thao", bizCombos, null, 15.00, 15.00, "Thấp", null, null, "7810301."),

        // 7. KIẾN TRÚC – THIẾT KẾ – NGHỆ THUẬT
        rec("DKC", "Kiến trúc", designCombos, 17.00, 15.00, 15.00, "Thấp", null, null, "7580101 · Đầy đủ 3 năm THPTQG (có xét năng khiếu Vẽ)."),
        rec("DKC", "Thiết kế đồ họa", designCombos, 19.00, 15.00, 15.00, "Trung bình", null, null, "7210403 · Đầy đủ 3 năm THPTQG (có xét năng khiếu Vẽ)."),
        rec("DKC", "Thiết kế nội thất", designCombos, 16.00, 15.00, 15.00, "Thấp", null, null, "7580108 · Đầy đủ 3 năm THPTQG (có xét năng khiếu Vẽ)."),
        rec("DKC", "Thiết kế thời trang", designCombos, 16.00, 15.00, 15.00, "Trung bình", null, null, "7210404 · Đầy đủ 3 năm THPTQG (có xét năng khiếu Vẽ)."),
        rec("DKC", "Nghệ thuật số", designCombos, 17.00, 15.00, 15.00, "Trung bình", null, null, "Đầy đủ 3 năm THPTQG."),
        rec("DKC", "Thanh nhạc", listOf("N00"), 16.00, 15.00, 15.00, "Thấp", null, null, "7210205 · Đầy đủ 3 năm THPTQG (có thi môn năng khiếu)."),
    )
}
