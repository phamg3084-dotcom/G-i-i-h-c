package com.example.data.catalog

import com.example.data.model.AdmissionRecord

// Dữ liệu tuyển sinh đầy đủ Trường Đại học Đồng Tháp (DThU · Mã Bộ GD&ĐT: SPD)
// Nguồn: diemthi.tuyensinh247.com/diem-chuan/dai-hoc-dong-thap-SPD.html & công bố DThU 2024–2026
// Lưu ý: chỉ gồm hệ Đại học chính quy (loại trừ 51140201 Giáo dục Mầm non Cao đẳng).
object SpdAdmissionsDb {
    val records: List<AdmissionRecord> = listOf(
        // 1. SƯ PHẠM & GIÁO DỤC (714)
        rec("SPD", "Sư phạm Toán học", listOf("A00", "A01", "A02", "C01", "C02", "D01"), 26.33, 27.99, 25.65, "Thấp", null, "Hỗ trợ học phí (NĐ 116)", "7140209 · Đầy đủ 3 năm, đồng cao nhất DThU 2026.", "Giảng dạy, định hướng tư duy học sinh khó thay thế."),
        rec("SPD", "Sư phạm Vật lý", listOf("A00", "A01", "A02", "C01", "X06", "X07"), 25.80, 28.20, 25.10, "Thấp", null, "Hỗ trợ học phí (NĐ 116)", "7140211 · Đầy đủ 3 năm.", "Cần tương tác sư phạm & thực nghiệm trực tiếp."),
        rec("SPD", "Sư phạm Hóa học", listOf("A00", "B00", "C02", "D07", "X10", "X11"), 25.94, 28.40, 25.33, "Thấp", null, "Hỗ trợ học phí (NĐ 116)", "7140212 · Đầy đủ 3 năm."),
        rec("SPD", "Sư phạm Sinh học", listOf("A02", "B00", "B03", "D08", "X14", "X16"), 24.86, 27.50, 23.57, "Thấp", null, "Hỗ trợ học phí (NĐ 116)", "7140213 · Đầy đủ 3 năm."),
        rec("SPD", "Sư phạm Tin học", listOf("A00", "A01", "C01", "D01", "X02", "X06"), 23.76, 25.45, 22.07, "Thấp", null, "Hỗ trợ học phí (NĐ 116)", "7140210 · Đầy đủ 3 năm."),
        rec("SPD", "Sư phạm Ngữ văn", listOf("C00", "C03", "C04", "D14", "D15", "X70", "X74"), 27.31, 27.21, 25.22, "Thấp", null, "Hỗ trợ học phí (NĐ 116)", "7140217 · Đầy đủ 3 năm."),
        rec("SPD", "Sư phạm Lịch sử", listOf("A07", "C00", "C03", "D09", "D14", "X70"), 27.84, 28.10, 25.65, "Thấp", null, "Hỗ trợ học phí (NĐ 116)", "7140218 · Đầy đủ 3 năm, đồng cao nhất DThU 2026."),
        rec("SPD", "Sư phạm Địa lý", listOf("A07", "C00", "C04", "D10", "D15", "X74"), 27.43, 27.58, 25.42, "Thấp", null, "Hỗ trợ học phí (NĐ 116)", "7140219 · Đầy đủ 3 năm."),
        rec("SPD", "Sư phạm Tiếng Anh", listOf("D01", "D13", "D14", "D15"), 25.43, 24.26, 24.51, "Trung bình", null, "Hỗ trợ học phí (NĐ 116)", "7140231 · Đầy đủ 3 năm."),
        rec("SPD", "Sư phạm Tiếng Trung Quốc", listOf("D01", "D04", "D14", "D15", "D45", "D65"), null, null, 23.47, "Trung bình", null, "Hỗ trợ học phí (NĐ 116)", "7140238B · 2025 theo tổ hợp: 23,38–25,23."),
        rec("SPD", "Sư phạm Công nghệ", listOf("A00", "A01", "A02", "X03", "X04", "X07", "X08", "X27", "X28"), 24.10, 24.95, 21.25, "Thấp", null, "Hỗ trợ học phí (NĐ 116)", "7140246 · Đầy đủ 3 năm."),
        rec("SPD", "Sư phạm Khoa học tự nhiên", listOf("A00", "A01", "A02", "B00", "B08", "D07"), 24.63, 26.47, 22.98, "Thấp", null, "Hỗ trợ học phí (NĐ 116)", "7140247 · Đầy đủ 3 năm."),
        rec("SPD", "Sư phạm Lịch sử và Địa lý", listOf("C00", "C03", "C04", "D14", "D15", "X70", "X74"), 26.98, 27.10, 24.79, "Thấp", null, "Hỗ trợ học phí (NĐ 116)", "7140249 · Đầy đủ 3 năm."),
        rec("SPD", "Sư phạm Âm nhạc", listOf("N00", "N01"), 25.30, 25.90, 25.48, "Thấp", null, "Hỗ trợ học phí (NĐ 116)", "7140221 · Có môn năng khiếu, đầy đủ 3 năm."),
        rec("SPD", "Sư phạm Mỹ thuật", listOf("H00", "H07"), 22.50, null, 22.50, "Thấp", null, "Hỗ trợ học phí (NĐ 116)", "7140222 · Có môn năng khiếu; 2025 theo tổ hợp: 21,02–23,24."),
        rec("SPD", "Giáo dục Tiểu học", listOf("B03", "C01", "C03", "C04", "D01"), 25.27, null, 23.73, "Thấp", null, "Hỗ trợ học phí (NĐ 116)", "7140202."),
        rec("SPD", "Giáo dục Mầm non", listOf("M00", "M05", "X01", "X70", "X74"), 26.41, 23.71, 23.55, "Thấp", null, "Hỗ trợ học phí (NĐ 116)", "7140201 · Bậc Đại học (có tổ hợp năng khiếu M00/M05)."),
        rec("SPD", "Giáo dục Công dân", listOf("C00", "D01", "D14", "X01", "X70", "X74"), 26.98, 26.74, 24.66, "Thấp", null, "Hỗ trợ học phí (NĐ 116)", "7140204 · Đầy đủ 3 năm."),
        rec("SPD", "Giáo dục Chính trị", listOf("C00", "X01", "X70", "X74"), 26.80, 26.80, 24.80, "Thấp", null, "Hỗ trợ học phí (NĐ 116)", "7140205 · Đầy đủ 3 năm."),
        rec("SPD", "Giáo dục Thể chất", listOf("T00", "T01", "T02", "T03", "T06", "T15"), 25.70, null, 23.80, "Thấp", null, "Hỗ trợ học phí (NĐ 116)", "7140206 · Có môn năng khiếu TDTT."),
        rec("SPD", "Công nghệ giáo dục", listOf("A00", "C01", "D01", "X03", "X26", "X27"), null, null, 19.05, "Trung bình"),

        // 2. NGÔN NGỮ – XÃ HỘI – TRUYỀN THÔNG – LUẬT (722, 731, 732, 738, 776)
        rec("SPD", "Ngôn ngữ Anh", listOf("D01", "D13", "D14", "D15"), 22.51, 25.00, 21.95, "Cao", null, null, "7220201 · Đầy đủ 3 năm; Biên-phiên dịch, TA kinh doanh, TA du lịch.", "AI dịch thuật & soạn thảo tự động phát triển mạnh."),
        rec("SPD", "Ngôn ngữ Trung Quốc", listOf("C00", "C03", "C04", "D01", "D14", "D15"), 23.70, 24.00, 22.01, "Cao", null, null, "7220204 · Đầy đủ 3 năm."),
        rec("SPD", "Quản lý văn hóa", listOf("C00", "C03", "C04", "D14", "X70", "X74"), 23.48, null, 21.70, "Trung bình", null, null, "7229042 · Chuyên ngành Tổ chức sự kiện."),
        rec("SPD", "Tâm lý học giáo dục", listOf("C00", "C03", "C04", "D01", "X70", "X74"), 24.20, null, 22.75, "Thấp", null, null, "7310403."),
        rec("SPD", "Địa lý học", listOf("A07", "C00", "C03", "C04", "D15", "X74"), 25.20, 25.81, 23.10, "Trung bình", null, null, "7310501 · Chuyên ngành Địa lý du lịch, đầy đủ 3 năm."),
        rec("SPD", "Việt Nam học", listOf("C00", "C03", "C04", "D01", "X70", "X74"), 23.93, null, 22.17, "Trung bình", null, null, "7310630 · HDV du lịch, Quản lý nhà hàng & khách sạn."),
        rec("SPD", "Truyền thông đa phương tiện", listOf("C00", "C03", "C04", "X70", "X74", "X78"), null, null, 23.00, "Trung bình", null, null, "7320104."),
        rec("SPD", "Công tác xã hội", listOf("C00", "D14", "X01", "X70", "X74"), 23.81, 18.00, 22.50, "Thấp", null, null, "7760101 · Đầy đủ 3 năm."),
        rec("SPD", "Luật", listOf("C00", "C03", "C04", "D01", "X01"), 24.21, 18.00, 21.70, "Trung bình", null, null, "7380101 · Đầy đủ 3 năm."),

        // 3. KINH TẾ – QUẢN TRỊ – TÀI CHÍNH – LOGISTICS (731, 734, 751)
        rec("SPD", "Quản lý kinh tế", listOf("A00", "A01", "D01", "D10", "X01"), 16.35, null, 17.00, "Trung bình", null, null, "7310110."),
        rec("SPD", "Quản trị kinh doanh", listOf("A00", "A01", "D01", "D10", "X01"), 16.50, 17.00, 17.70, "Trung bình", null, null, "7340101 · Gồm QTKD & Quản trị Marketing, đầy đủ 3 năm."),
        rec("SPD", "Kinh doanh quốc tế", listOf("A00", "A01", "D01", "D10", "X01"), 15.00, null, 16.00, "Trung bình", null, null, "7340120."),
        rec("SPD", "Tài chính - Ngân hàng", listOf("A00", "A01", "D01", "D10", "X01"), 18.50, 17.00, 18.50, "Trung bình", null, null, "7340201 · Đầy đủ 3 năm."),
        rec("SPD", "Kế toán", listOf("A00", "A01", "D01", "D10", "X01"), 19.10, 17.00, 19.88, "Cao", null, null, "7340301 · Đầy đủ 3 năm."),
        rec("SPD", "Quản lý công", listOf("A00", "A01", "C03", "D01", "X01"), 19.60, null, 20.76, "Trung bình", null, null, "7340403."),
        rec("SPD", "Logistics và Quản lý chuỗi cung ứng", listOf("A00", "A01", "C01", "C02", "D01", "X27"), 19.21, null, 20.55, "Trung bình", null, null, "7510605."),

        // 4. CNTT – KHOA HỌC TỰ NHIÊN – KỸ THUẬT – XÂY DỰNG (742, 744, 748, 751, 752, 758)
        rec("SPD", "Công nghệ thông tin", listOf("A00", "A01", "A02", "C01", "D01", "X02"), 16.00, 18.00, 19.35, "Trung bình", null, null, "7480201 · Đầy đủ 3 năm."),
        rec("SPD", "Khoa học máy tính", listOf("A00", "A01", "A02", "C01", "D01", "X02"), 16.89, null, 15.00, "Trung bình", null, null, "7480101 · CNPM, Mạng & an ninh, AI ứng dụng."),
        rec("SPD", "An ninh mạng", listOf("A00", "A01", "A02", "C01", "D01", "X02"), null, null, 16.45, "Thấp", null, null, "7480208 · Mở mới 2026."),
        rec("SPD", "Vật lý học", listOf("A00", "A01", "A02", "C01", "X06", "X07"), null, null, 22.19, "Thấp", null, null, "Mở mới 2026."),
        rec("SPD", "Sinh học", listOf("A02", "B00", "B03", "D08", "X14", "X16"), null, null, 15.00, "Thấp", null, null, "7420101."),
        rec("SPD", "Công nghệ sinh học", listOf("A00", "A02", "B00", "B03", "C02", "D08"), 18.11, null, 18.50, "Thấp", null, null, "7420201 · Gồm CNSH & Công nghệ sinh học số."),
        rec("SPD", "Công nghệ kỹ thuật ô tô", listOf("A00", "A01", "C01", "X06", "X07"), null, null, 19.30, "Thấp", null, null, "7510205."),
        rec("SPD", "Kỹ thuật điện, điện tử", listOf("A00", "A01", "A02", "C01", "D01", "X02"), null, null, 21.21, "Thấp", null, null, "7520215 · Chương trình gắn với Vi mạch bán dẫn."),
        rec("SPD", "Công nghệ nông nghiệp", listOf("A00", "A01", "A02", "X03", "X04", "X07", "X08", "X27", "X28"), null, null, 15.00, "Thấp", null, null, "7519002."),
        rec("SPD", "Kỹ thuật xây dựng", listOf("A00", "A01", "C01", "C02", "D01", "X03"), 15.92, null, 15.00, "Thấp", null, null, "7580201."),
        rec("SPD", "Kỹ thuật xây dựng công trình giao thông", listOf("A00", "A01", "C01", "C02", "D01", "X03"), null, null, 15.00, "Thấp", null, null, "7580205."),

        // 5. THỰC PHẨM – MÔI TRƯỜNG – NÔNG NGHIỆP – THỦY SẢN – THÚ Y – THỂ THAO (744, 754, 762, 764, 781, 785)
        rec("SPD", "Công nghệ thực phẩm", listOf("A00", "B00", "B03", "C02", "D07", "D08"), 18.30, null, 20.90, "Thấp", null, null, "7540101."),
        rec("SPD", "Khoa học môi trường", listOf("A00", "B00", "B03", "B08", "C02", "D07", "D08"), 15.79, 17.00, 15.00, "Thấp", null, null, "7440301 · Đầy đủ 3 năm; An toàn sức khỏe môi trường."),
        rec("SPD", "Quản lý tài nguyên và môi trường", listOf("A00", "B00", "B03", "C02", "D07", "D08"), 16.00, null, 15.00, "Thấp", null, null, "7850101."),
        rec("SPD", "Quản lý đất đai", listOf("A00", "A01", "B00", "C01", "C02", "D07"), 15.00, 17.00, 16.00, "Trung bình", null, null, "7850103 · Đầy đủ 3 năm."),
        rec("SPD", "Khoa học đất", listOf("A00", "B00", "B03", "B08", "C02", "D07"), null, null, 15.00, "Thấp", null, null, "7620103 · Công nghệ phân bón và sản xuất sạch."),
        rec("SPD", "Nông học", listOf("A00", "B00", "B03", "C02", "D07", "D08"), 17.90, null, 15.00, "Thấp", null, null, "7620109 · BVTV, Trồng trọt, Chăn nuôi thú y & thủy sản."),
        rec("SPD", "Nuôi trồng thủy sản", listOf("A00", "B00", "B03", "C02", "D07", "D08"), 15.00, 17.00, 15.00, "Thấp", null, null, "7620301 · Đầy đủ 3 năm."),
        rec("SPD", "Bệnh học thủy sản", listOf("A00", "B00", "B03", "C02", "D07", "D08"), null, null, 15.00, "Thấp", null, null, "7620302."),
        rec("SPD", "Thú y", listOf("A00", "B00", "B03", "B08", "C02"), null, null, 20.20, "Thấp", null, null, "7640101."),
        rec("SPD", "Huấn luyện thể thao", listOf("T00", "T01", "T02", "T03", "T06", "T15"), null, null, 22.41, "Thấp", null, null, "7810302 · Có môn năng khiếu TDTT."),
    )
}
