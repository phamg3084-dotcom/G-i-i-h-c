package com.example.data.catalog

import com.example.data.model.AdmissionRecord

// Dữ liệu tuyển sinh đầy đủ Đại học Cần Thơ (CTU · Mã Bộ GD&ĐT: TCT)
// Nguồn điểm: diemthi.tuyensinh247.com/diem-chuan/dai-hoc-can-tho-TCT.html & công bố CTU 2024–2026
// Nguồn học phí: tuyensinh.ctu.edu.vn/chuong-trinh-dai-tra/177-thong-tin/944-hoc-phi.html (năm học 2026–2027, Khóa 52; ĐC chung K51 trở về trước: 695.000đ/TC)
object CtuAdmissionsDb {
    private const val T_PED = "Hỗ trợ học phí (NĐ 116 · 807k/TC)"
    private const val T_ECON = "844.000đ/TC (~114,5 triệu/khóa)"
    private const val T_ECON_CLC = "844.000đ/TC (~114,5 triệu/khóa); CLC ~44 triệu/năm"
    private const val T_ENG = "966.000đ/TC (~150,3 triệu/khóa)"
    private const val T_ENG_CLC = "966.000đ/TC (~150,3 triệu/khóa); CLC ~44 triệu/năm"
    private const val T_OTHER = "807–966 nghìn/TC (~27,4–33,4 triệu/năm)"
    private const val T_OTHER_CLC = "807–966 nghìn/TC (~27,4–33,4 triệu/năm); CLC/TT ~44 triệu/năm"
    private const val T_VET = "1.016.000đ/TC (~166,6 triệu/khóa); CLC ~44 triệu/năm"

    val records: List<AdmissionRecord> = listOf(
        // 1. SƯ PHẠM & GIÁO DỤC (714)
        rec("TCT", "Sư phạm Toán học", listOf("A00", "A01", "B08", "D07"), 26.79, 27.67, 28.12, "Thấp", null, T_PED, "7140209 · Đầy đủ 3 năm, cao nhất CTU 2026."),
        rec("TCT", "Sư phạm Vật lý", listOf("A00", "A01", "A02", "X06"), 26.22, 27.19, 27.62, "Thấp", null, T_PED, "7140211 · Đầy đủ 3 năm."),
        rec("TCT", "Sư phạm Hóa học", listOf("A00", "B00", "D07", "X10"), 26.60, 27.23, 27.93, "Thấp", null, T_PED, "7140212 · Đầy đủ 3 năm."),
        rec("TCT", "Sư phạm Sinh học", listOf("A02", "B00", "B03"), 25.38, 25.52, 26.60, "Thấp", null, T_PED, "7140213 · Đầy đủ 3 năm."),
        rec("TCT", "Sư phạm Tin học", listOf("A00", "A01", "D01", "X26"), 24.56, 24.50, 26.16, "Thấp", null, T_PED, "7140210 · Đầy đủ 3 năm."),
        rec("TCT", "Sư phạm Ngữ văn", listOf("C00", "D14", "D15"), 27.83, 28.23, 27.16, "Thấp", null, T_PED, "7140217 · Đầy đủ 3 năm."),
        rec("TCT", "Sư phạm Lịch sử", listOf("C00", "D14", "X70"), 28.43, 28.61, 27.82, "Thấp", null, T_PED, "7140218 · Đầy đủ 3 năm, cao nhất CTU 2024–2025."),
        rec("TCT", "Sư phạm Địa lý", listOf("C00", "C04", "D15"), 27.90, 28.32, 27.25, "Thấp", null, T_PED, "7140219 · Đầy đủ 3 năm."),
        rec("TCT", "Sư phạm Tiếng Anh", listOf("D01", "D14", "D15"), 26.93, 26.78, 27.06, "Trung bình", null, T_PED, "7140231 · Đầy đủ 3 năm."),
        rec("TCT", "Sư phạm Tiếng Pháp", listOf("D01", "D03"), 23.70, 22.51, 23.54, "Trung bình", null, T_PED, "7140233 · Đầy đủ 3 năm."),
        rec("TCT", "Sư phạm Khoa học tự nhiên", listOf("A00", "A01", "A02", "B00"), 25.81, 25.99, 27.09, "Thấp", null, T_PED, "7140247 · Đầy đủ 3 năm."),
        rec("TCT", "Sư phạm Lịch sử và Địa lý", listOf("C00", "D14", "D15", "X70", "X74"), null, 28.46, 26.77, "Thấp", null, T_PED, "7140249."),
        rec("TCT", "Giáo dục Mầm non", listOf("C00", "D01"), 25.95, 25.87, 25.82, "Thấp", null, T_PED, "7140201 · Đầy đủ 3 năm."),
        rec("TCT", "Giáo dục Tiểu học", listOf("A00", "C01", "C04", "D01"), 25.65, 26.09, 26.85, "Thấp", null, T_PED, "7140202 · Đầy đủ 3 năm."),
        rec("TCT", "Giáo dục Công dân", listOf("C00", "C19", "D14", "D15", "X70"), 27.31, 27.71, 26.68, "Thấp", null, T_PED, "7140204 · Đầy đủ 3 năm."),
        rec("TCT", "Giáo dục Thể chất", listOf("T00", "T01", "T06"), 25.60, 23.23, 25.36, "Thấp", null, T_PED, "7140206 · Đầy đủ 3 năm."),
        rec("TCT", "Tâm lý học giáo dục", listOf("C00", "D01"), null, 26.75, 24.15, "Thấp", null, T_OTHER, "7310403."),

        // 2. NGÔN NGỮ – XÃ HỘI – BÁO CHÍ – LUẬT (722, 731, 732, 738)
        rec("TCT", "Ngôn ngữ Anh", listOf("D01", "D14", "D15"), 25.20, 24.48, 24.37, "Cao", null, T_OTHER_CLC, "7220201 · Đầy đủ 3 năm; CTCLC 2026: 23,40; Hậu Giang: 21,60."),
        rec("TCT", "Ngôn ngữ Pháp", listOf("D01", "D03"), 21.00, 20.60, 20.15, "Cao", null, T_OTHER, "7220203 · Đầy đủ 3 năm."),
        rec("TCT", "Triết học", listOf("C00", "D01", "D14"), 25.51, 25.41, 23.55, "Thấp", null, T_OTHER, "7229001 · Đầy đủ 3 năm."),
        rec("TCT", "Văn học", listOf("C00", "D01", "D14"), 26.10, 26.50, 25.47, "Trung bình", null, T_OTHER, "7229030 · Đầy đủ 3 năm."),
        rec("TCT", "Chính trị học", listOf("C00", "D01", "D14"), 25.90, 26.29, 25.08, "Thấp", null, T_OTHER, "7310201 · Đầy đủ 3 năm."),
        rec("TCT", "Xã hội học", listOf("C00", "D01", "D14"), 26.19, 26.12, 24.01, "Thấp", null, T_OTHER, "7310301 · Đầy đủ 3 năm."),
        rec("TCT", "Báo chí", listOf("C00", "D01", "D14", "D15"), 26.87, 26.75, 24.90, "Trung bình", null, T_OTHER, "7320101 · Đầy đủ 3 năm."),
        rec("TCT", "Truyền thông đa phương tiện", listOf("A00", "A01", "D01", "X02"), 24.94, 24.11, 23.90, "Trung bình", null, T_OTHER, "7320104 · Đầy đủ 3 năm."),
        rec("TCT", "Thông tin - Thư viện", listOf("C00", "D01", "D14"), null, 17.81, 19.65, "Trung bình", null, T_OTHER, "7320201."),
        rec("TCT", "Luật", listOf("A00", "C00", "D01", "D03"), 26.01, 25.97, 23.88, "Trung bình", null, T_ECON, "7380101 · Đầy đủ 3 năm."),
        rec("TCT", "Luật kinh tế", listOf("A00", "C00", "D01"), null, 26.39, 24.50, "Trung bình", null, T_ECON, "7380107."),

        // 3. KINH TẾ – QUẢN TRỊ – TÀI CHÍNH (731, 734)
        rec("TCT", "Kinh tế", listOf("A00", "A01", "C02", "D01"), 24.10, 21.61, 22.51, "Trung bình", null, T_ECON, "7310101 · Đầy đủ 3 năm."),
        rec("TCT", "Quản trị kinh doanh", listOf("A00", "A01", "C02", "D01"), 24.05, 21.50, 22.24, "Trung bình", null, T_ECON_CLC, "7340101 · CTCLC 2026: 20,01; Hậu Giang: 17,10."),
        rec("TCT", "Marketing", listOf("A00", "A01", "C02", "D01"), 24.60, 22.96, 23.40, "Trung bình", null, T_ECON, "7340115 · Đầy đủ 3 năm."),
        rec("TCT", "Kinh doanh quốc tế", listOf("A00", "A01", "C02", "D01"), 24.80, 22.47, 23.54, "Trung bình", null, T_ECON_CLC, "7340120 · CTCLC 2026: 21,50."),
        rec("TCT", "Kinh doanh thương mại", listOf("A00", "A01", "C02", "D01"), 24.61, 21.75, 22.40, "Trung bình", null, T_ECON, "7340121 · Đầy đủ 3 năm."),
        rec("TCT", "Thương mại điện tử", listOf("A00", "A01", "C02", "D01"), null, 22.23, 22.41, "Trung bình", null, T_ECON, "7340122."),
        rec("TCT", "Tài chính - Ngân hàng", listOf("A00", "A01", "C02", "D01"), 24.80, 22.90, 23.97, "Trung bình", null, T_ECON_CLC, "7340201 · CTCLC 2026: 20,85."),
        rec("TCT", "Kế toán", listOf("A00", "A01", "C02", "D01"), 24.20, 22.61, 23.78, "Cao", null, T_ECON, "7340301 · Khu Sóc Trăng 2026: 19,30."),
        rec("TCT", "Kiểm toán", listOf("A00", "A01"), 24.58, 21.75, 23.09, "Cao", null, T_ECON, "7340302 · Đầy đủ 3 năm."),

        // 4. KHOA HỌC TỰ NHIÊN – TOÁN – CNTT – AI (742, 744, 746, 748)
        rec("TCT", "Sinh học", listOf("A02", "B00", "B08"), 23.30, 19.61, 21.36, "Thấp", null, T_OTHER, "7420101 · Đầy đủ 3 năm."),
        rec("TCT", "Công nghệ sinh học", listOf("A02", "B00", "D08"), 23.50, 20.20, 21.53, "Thấp", null, T_OTHER_CLC, "7420201 · CTTT 2026: 15,00."),
        rec("TCT", "Hóa học", listOf("A00", "B00", "D07"), 23.15, 22.28, 24.63, "Thấp", null, T_OTHER, "7440112 · Đầy đủ 3 năm."),
        rec("TCT", "Khoa học môi trường", listOf("A00", "B00", "D07"), null, 15.00, 15.00, "Thấp", null, T_OTHER, "7440301."),
        rec("TCT", "Toán ứng dụng", listOf("A00", "A01", "A02", "B00"), 22.85, 21.77, 23.80, "Trung bình", null, T_OTHER, "7460112 · Đầy đủ 3 năm."),
        rec("TCT", "Thống kê", listOf("A00", "A01"), null, 18.41, 19.24, "Trung bình", null, T_OTHER, "7460201."),
        rec("TCT", "Khoa học máy tính", listOf("A00", "A01", "X06", "X26"), 24.40, 23.07, 23.22, "Trung bình", null, T_ENG, "7480101 · Đầy đủ 3 năm."),
        rec("TCT", "Mạng máy tính và truyền thông dữ liệu", listOf("A00", "A01", "X06", "X26"), 22.85, 21.01, 20.70, "Trung bình", null, T_ENG_CLC, "7480102 · CTCLC 2026: 18,85."),
        rec("TCT", "Kỹ thuật phần mềm", listOf("A00", "A01", "X06", "X26"), 24.83, 23.05, 22.20, "Trung bình", null, T_ENG_CLC, "7480103 · CTCLC 2026: 20,10."),
        rec("TCT", "Hệ thống thông tin", listOf("A00", "A01", "X06", "X26"), 22.80, 21.38, 20.85, "Trung bình", null, T_ENG_CLC, "7480104 · CTCLC 2026: 19,28."),
        rec("TCT", "Kỹ thuật máy tính", listOf("A00", "A01", "X06", "X07"), 23.60, 24.00, 24.03, "Thấp", null, T_ENG, "7480106 · Thiết kế vi mạch bán dẫn · Đầy đủ 3 năm."),
        rec("TCT", "Công nghệ thông tin", listOf("A00", "A01", "X06", "X26"), 25.35, 24.78, 23.73, "Trung bình", null, T_ENG_CLC, "7480201 · CTCLC 2026: 21,40; Hậu Giang: 17,60."),
        rec("TCT", "An toàn thông tin", listOf("A00", "A01", "X06", "X26"), 23.75, 22.50, 22.85, "Trung bình", null, T_ENG, "7480202 · Đầy đủ 3 năm."),
        rec("TCT", "Trí tuệ nhân tạo", listOf("A00", "A01", "X06", "X26"), null, null, 20.55, "Thấp", null, T_ENG, "Mở mới CTU 2026."),

        // 5. KỸ THUẬT – CÔNG NGHỆ – XÂY DỰNG – KIẾN TRÚC (751, 752, 754, 758)
        rec("TCT", "Công nghệ kỹ thuật hóa học", listOf("A00", "B00", "D07", "X11"), 23.25, 22.59, 24.61, "Thấp", null, T_ENG, "7510401 · Đầy đủ 3 năm."),
        rec("TCT", "Quản lý công nghiệp", listOf("A00", "A01", "D01", "X27"), 22.95, 20.61, 21.83, "Trung bình", null, T_ENG, "7510601 · Đầy đủ 3 năm."),
        rec("TCT", "Logistics và Quản lý chuỗi cung ứng", listOf("A00", "A01", "D01"), 24.55, 23.65, 24.32, "Trung bình", null, T_ENG, "7510605 · Khu Sóc Trăng 2026: 17,75."),
        rec("TCT", "Kỹ thuật cơ khí", listOf("A00", "A01", "X06", "X07"), 22.25, 22.05, 23.84, "Thấp", null, T_ENG_CLC, "7520103 · CTCLC 2026: 19,50."),
        rec("TCT", "Kỹ thuật cơ điện tử", listOf("A00", "A01", "D07", "X06"), 23.45, 22.35, 24.22, "Thấp", null, T_ENG, "7520114 · Đầy đủ 3 năm."),
        rec("TCT", "Kỹ thuật ô tô", listOf("A00", "A01", "X06", "X07"), 24.00, 22.15, 23.20, "Thấp", null, T_ENG, "7520130 · Đầy đủ 3 năm."),
        rec("TCT", "Kỹ thuật điện", listOf("A00", "A01", "D07", "X06"), 23.45, 21.80, 23.60, "Thấp", null, T_ENG_CLC, "7520201 · CTCLC 2026: 20,86."),
        rec("TCT", "Kỹ thuật điện tử - viễn thông", listOf("A00", "A01", "X06", "X07"), 22.60, 20.95, 22.69, "Thấp", null, T_ENG, "7520207 · Đầy đủ 3 năm."),
        rec("TCT", "Kỹ thuật Y sinh", listOf("A00", "A01", "A02", "B08"), 21.00, 21.00, 22.00, "Thấp", null, T_ENG, "7520212 · Đầy đủ 3 năm."),
        rec("TCT", "Kỹ thuật điều khiển và tự động hóa", listOf("A00", "A01", "X06"), 24.35, 23.35, 25.33, "Thấp", null, T_ENG_CLC, "7520216 · CTCLC 2026: 22,00."),
        rec("TCT", "Kỹ thuật vật liệu", listOf("A00", "B00", "D07", "X11"), 20.50, 19.70, 21.51, "Thấp", null, T_ENG, "7520309 · Đầy đủ 3 năm."),
        rec("TCT", "Kỹ thuật môi trường", listOf("A00", "A01", "B00", "D07"), 20.50, 15.00, 15.95, "Thấp", null, T_ENG, "7520320 · Đầy đủ 3 năm."),
        rec("TCT", "Vật lý kỹ thuật", listOf("A00", "A01", "A02", "C01"), 21.00, 21.55, 22.46, "Thấp", null, T_ENG, "7520401 · Đầy đủ 3 năm."),
        rec("TCT", "Công nghệ thực phẩm", listOf("A00", "B00", "D07"), 23.50, 20.28, 21.55, "Thấp", null, T_ENG_CLC, "7540101 · CTCLC 2026: 15,00."),
        rec("TCT", "Công nghệ sau thu hoạch", listOf("A00", "B00", "D07"), 20.50, 15.00, 15.00, "Thấp", null, T_ENG, "7540104 · Đầy đủ 3 năm."),
        rec("TCT", "Công nghệ chế biến thủy sản", listOf("A00", "B00", "D07"), 20.00, 15.40, 16.30, "Thấp", null, T_ENG, "7540105 · Đầy đủ 3 năm."),
        rec("TCT", "Kiến trúc", listOf("V00", "V01", "V02", "V03"), 22.75, 18.10, 15.50, "Thấp", null, T_ENG, "7580101 · Có môn năng khiếu vẽ · Đầy đủ 3 năm."),
        rec("TCT", "Quy hoạch vùng và đô thị", listOf("A00", "A01", "B00", "D07"), 20.00, 15.00, 15.00, "Thấp", null, T_ENG, "7580105 · Đầy đủ 3 năm."),
        rec("TCT", "Kỹ thuật xây dựng", listOf("A00", "A01", "X06", "X07"), 21.75, 16.10, 18.50, "Thấp", null, T_ENG_CLC, "7580201 · CTCLC 2026: 15,00."),
        rec("TCT", "Kỹ thuật xây dựng công trình thủy", listOf("A00", "A01", "X06", "X07"), 19.00, 15.00, 15.00, "Thấp", null, T_ENG, "7580202 · Đầy đủ 3 năm."),
        rec("TCT", "Kỹ thuật xây dựng công trình giao thông", listOf("A00", "A01", "X06", "X07"), 15.00, 15.00, 15.00, "Thấp", null, T_ENG, "7580205 · Gồm Đường sắt tốc độ cao."),
        rec("TCT", "Kỹ thuật cấp thoát nước", listOf("A00", "A01"), null, 15.00, 15.00, "Thấp", null, T_ENG, "7580213."),
        rec("TCT", "Kỹ thuật tài nguyên nước", listOf("A00", "A01"), 19.00, 15.00, 15.00, "Thấp", null, T_ENG, "7580212 · Đầy đủ 3 năm."),

        // 6. NÔNG – LÂM – THỦY SẢN – THÚ Y – DU LỊCH – MÔI TRƯỜNG (762, 764, 781, 785)
        rec("TCT", "Khoa học đất", listOf("A00", "B00"), null, 15.00, 15.00, "Thấp", null, T_OTHER, "7620103."),
        rec("TCT", "Chăn nuôi", listOf("A00", "B00"), 15.00, 15.00, 15.00, "Thấp", null, T_OTHER, "7620105 · Đầy đủ 3 năm."),
        rec("TCT", "Nông học", listOf("A00", "B00"), 15.00, 15.00, 15.00, "Thấp", null, T_OTHER, "7620109 · Đầy đủ 3 năm."),
        rec("TCT", "Khoa học cây trồng", listOf("A00", "B00"), 15.00, 15.00, 15.00, "Thấp", null, T_OTHER, "7620110 · Gồm Nông nghiệp công nghệ cao."),
        rec("TCT", "Bảo vệ thực vật", listOf("A00", "B00"), 15.00, 15.00, 15.00, "Thấp", null, T_OTHER, "7620112 · Đầy đủ 3 năm."),
        rec("TCT", "Công nghệ rau hoa quả và cảnh quan", listOf("A00", "B00"), null, 15.00, null, "Thấp", null, T_OTHER, "CTU 2025."),
        rec("TCT", "Kinh tế nông nghiệp", listOf("A00", "A01", "D01"), null, 16.00, 20.10, "Trung bình", null, T_ECON, "7620115 · Hậu Giang 2026: 15,00."),
        rec("TCT", "Phát triển nông thôn", listOf("A00", "B00", "D01"), 15.00, null, null, "Thấp", null, T_OTHER, "CTU 2024."),
        rec("TCT", "Khuyến nông", listOf("A00", "B00", "D01"), 15.00, null, null, "Thấp", null, T_OTHER, "CTU 2024."),
        rec("TCT", "Lâm sinh", listOf("A00", "B00"), null, 15.00, null, "Thấp", null, T_OTHER, "CTU 2025."),
        rec("TCT", "Nuôi trồng thủy sản", listOf("A00", "B00"), 15.00, 15.00, 15.00, "Thấp", null, T_OTHER_CLC, "7620301 · CTTT 2026: 15,00."),
        rec("TCT", "Bệnh học thủy sản", listOf("A00", "B00"), 17.50, 15.00, 15.00, "Thấp", null, T_OTHER, "7620302 · Đầy đủ 3 năm."),
        rec("TCT", "Quản lý thủy sản", listOf("A00", "B00"), 15.00, 15.00, 15.00, "Thấp", null, T_OTHER, "7620305 · Đầy đủ 3 năm."),
        rec("TCT", "Thú y", listOf("A00", "B00"), 22.75, 20.00, 20.00, "Thấp", null, T_VET, "7640101 · CTCLC 2026: 18,00."),
        rec("TCT", "Du lịch", listOf("C00", "D01", "D14", "D15"), 24.10, 26.00, 23.90, "Trung bình", null, T_OTHER, "7810101 · Hậu Giang: 21,85; Sóc Trăng: 20,15."),
        rec("TCT", "Quản trị dịch vụ du lịch và lữ hành", listOf("A00", "A01", "C02", "D01"), 25.20, 21.40, 21.85, "Trung bình", null, T_OTHER_CLC, "7810103 · CTCLC 2026: 19,20."),
        rec("TCT", "Quản trị khách sạn", listOf("C00", "D01"), 24.00, null, null, "Trung bình", null, T_OTHER, "CTU 2024."),
        rec("TCT", "Quản lý tài nguyên và môi trường", listOf("A00", "B00", "D01"), 17.10, null, 15.11, "Thấp", null, T_OTHER, "7850101."),
        rec("TCT", "Kinh tế tài nguyên thiên nhiên", listOf("A00", "A01", "D01"), 18.05, 18.05, 19.40, "Trung bình", null, T_ECON, "7850102 · Đầy đủ 3 năm."),
        rec("TCT", "Quản lý đất đai", listOf("A00", "A01", "D01"), 16.90, 16.90, 16.50, "Trung bình", null, T_OTHER, "7850103 · Đầy đủ 3 năm."),
    )
}
