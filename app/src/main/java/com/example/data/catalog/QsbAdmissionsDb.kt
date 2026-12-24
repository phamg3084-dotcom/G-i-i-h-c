package com.example.data.catalog

import com.example.data.model.AdmissionRecord

// Dữ liệu tuyển sinh Trường ĐH Bách khoa – ĐHQG TP.HCM (HCMUT · Mã Bộ GD&ĐT: QSB)
// Nguồn điểm: diemthi.tuyensinh247.com/diem-chuan/dai-hoc-bach-khoa-hcm-QSB.html & công bố HCMUT 2024–2026
// Nguồn học phí: hcmut.edu.vn/bai-viet/thong-bao-muc-thu-hoc-phi--nam-hoc-2026-2027
// Lưu ý: QSB dùng điểm Xét tuyển tổng hợp — 2024 thang 90 (quy đổi /90×30), 2025–2026 thang 100 (quy đổi /100×30).
object QsbAdmissionsDb {
    private const val TUITION_STD_EN = "31,5 triệu/năm (chuẩn); 88 triệu/năm (TA/TT)"
    private const val TUITION_STD_ONLY = "31,5 triệu/năm (15,75 triệu/HK · chuẩn)"
    private const val TUITION_NEW_EN = "31,5 triệu/năm (chuẩn); TA ưu đãi HK1: 20,9 triệu/HK"
    private const val TUITION_EN_ONLY = "88 triệu/năm (44 triệu/HK · CT TA)"

    val records: List<AdmissionRecord> = listOf(
        // 1. CNTT – BÁN DẪN – ĐIỆN – TỰ ĐỘNG HÓA
        rec("QSB", "Kỹ thuật bán dẫn", listOf("A00", "A01", "X06", "X07"), null, null, 25.74, "Thấp", null, TUITION_NEW_EN, "Mở mới 2026, cao nhất QSB · 2026: 85,80/100 (TA: 82,66/100)."),
        rec("QSB", "Thiết kế vi mạch", listOf("A00", "A01", "X06", "X07"), null, null, 25.65, "Thấp", null, TUITION_EN_ONLY, "CT tiếng Anh 2026 · 85,51/100 (cao nhất khối TA QSB)."),
        rec("QSB", "Khoa học máy tính", listOf("A00", "A01", "X06", "X07"), 28.05, 25.62, 25.64, "Trung bình", null, TUITION_STD_EN, "Mã 106 · 2024: 84,16/90 | 2025: 85,41/100 | 2026: 85,45/100 (TA: 84,23)."),
        rec("QSB", "Kỹ thuật máy tính", listOf("A00", "A01", "X06", "X07"), 27.62, 24.87, 25.49, "Thấp", null, TUITION_STD_EN, "Mã 107 · 2024: 82,87/90 | 2025: 82,91/100 | 2026: 84,98/100 (TA: 81,54)."),
        rec("QSB", "Khoa học dữ liệu", listOf("A00", "A01", "X06", "X07"), 27.38, 25.15, 25.49, "Trung bình", null, TUITION_NEW_EN, "Mã 146 · 2024: 82,14/90 | 2025: 83,85/100 | 2026: 84,97/100."),
        rec("QSB", "Kỹ thuật điện", listOf("A00", "A01", "X06", "X07"), 26.68, 24.23, 25.29, "Thấp", null, TUITION_STD_EN, "Mã 108 (nhóm Điện-ĐT-VT-TĐH-TKVM) · 2024: 80,03/90 | 2025: 80,77/100 | 2026: 84,29/100."),
        rec("QSB", "Kỹ thuật điện tử - viễn thông", listOf("A00", "A01", "X06", "X07"), 26.68, 24.23, 25.29, "Thấp", null, TUITION_STD_EN, "Mã 108 (nhóm Điện-ĐT-VT-TĐH-TKVM) · 2024: 80,03/90 | 2025: 80,77/100 | 2026: 84,29/100."),
        rec("QSB", "Kỹ thuật điều khiển và tự động hóa", listOf("A00", "A01", "X06", "X07"), 26.68, 24.23, 25.29, "Thấp", null, TUITION_STD_EN, "Mã 108 (nhóm Điện-ĐT-VT-TĐH-TKVM) · 2024: 80,03/90 | 2025: 80,77/100 | 2026: 84,29/100."),

        // 2. CƠ KHÍ – CƠ ĐIỆN TỬ – ROBOT – Ô TÔ – HÀNG KHÔNG – LOGISTICS
        rec("QSB", "Kỹ thuật cơ điện tử", listOf("A00", "A01", "X06", "X07"), 27.11, 24.55, 25.31, "Thấp", null, TUITION_STD_EN, "Mã 110 · 2024: 81,33/90 | 2025: 81,82/100 | 2026: 84,36/100 (TA: 82,14)."),
        rec("QSB", "Kỹ thuật Robot", listOf("A00", "A01", "X06", "X07"), null, null, 23.56, "Thấp", null, TUITION_EN_ONLY, "CT tiếng Anh 2026 (thuộc Cơ điện tử) · 78,53/100."),
        rec("QSB", "Kỹ thuật hệ thống công nghiệp và Logistics", listOf("A00", "A01", "X06", "X07"), 26.70, 24.16, 24.72, "Trung bình", null, TUITION_STD_EN, "Mã 128 · 2024: 80,10/90 | 2025: 80,52/100 | 2026: 82,40/100."),
        rec("QSB", "Vật lý kỹ thuật", listOf("A00", "A01", "X06", "X07"), 24.62, 22.98, 24.60, "Thấp", null, TUITION_STD_ONLY, "Mã 137 · 2024: 73,86/90 | 2025: 76,61/100 | 2026: 82,01/100."),
        rec("QSB", "Kỹ thuật cơ khí", listOf("A00", "A01", "X06", "X07"), 24.63, 22.63, 24.23, "Thấp", null, TUITION_STD_EN, "Mã 109 · 2024: 73,89/90 | 2025: 75,43/100 | 2026: 80,75/100 (TA: 79,07)."),
        rec("QSB", "Kỹ thuật tàu thủy", listOf("A00", "A01", "X06", "X07"), 25.13, 22.99, 24.11, "Thấp", null, TUITION_STD_ONLY, "Mã 145 (song ngành Tàu thủy - Hàng không) · 2024: 75,38/90 | 2025: 76,63/100 | 2026: 80,37/100."),
        rec("QSB", "Kỹ thuật hàng không", listOf("A00", "A01", "X06", "X07"), 25.13, 22.99, 24.11, "Thấp", null, TUITION_STD_ONLY, "Mã 145 (song ngành Tàu thủy - Hàng không) · 2024: 75,38/90 | 2025: 76,63/100 | 2026: 80,37/100."),
        rec("QSB", "Quản lý công nghiệp", listOf("A00", "A01", "X06", "X07"), null, 22.79, 24.05, "Trung bình", null, TUITION_STD_EN, "Mã 123 · 2025: 75,98/100 | 2026: 80,17/100."),
        rec("QSB", "Kỹ thuật nhiệt", listOf("A00", "A01", "X06", "X07"), 24.00, 22.05, 23.97, "Thấp", null, TUITION_STD_ONLY, "Mã 140 · 2024: 72,01/90 | 2025: 73,50/100 | 2026: 79,91/100."),
        rec("QSB", "Cơ kỹ thuật", listOf("A00", "A01", "X06", "X07"), 24.90, 22.79, 23.89, "Thấp", null, TUITION_STD_ONLY, "Mã 138 · 2024: 74,70/90 | 2025: 75,98/100 | 2026: 79,62/100."),
        rec("QSB", "Kỹ thuật ô tô", listOf("A00", "A01", "X06", "X07"), 26.07, 22.90, 23.79, "Thấp", null, TUITION_STD_EN, "Mã 142 · 2024: 78,22/90 | 2025: 76,34/100 | 2026: 79,30/100."),
        rec("QSB", "Bảo dưỡng công nghiệp", listOf("A00", "A01", "X06", "X07"), 21.81, 19.68, 22.59, "Thấp", null, TUITION_STD_ONLY, "Mã 141 · 2024: 65,44/90 | 2025: 65,59/100 | 2026: 75,31/100."),

        // 3. HÓA – THỰC PHẨM – SINH HỌC – VẬT LIỆU – DỆT MAY
        rec("QSB", "Kỹ thuật hóa học", listOf("A00", "B00", "B08", "D07", "X10", "X11"), 25.79, 22.63, 23.72, "Thấp", null, TUITION_STD_EN, "Mã 114 (nhóm Hóa-TP-SH) · 2024: 77,36/90 | 2025: 75,43/100 | 2026: 79,08/100 (TA: 69,22)."),
        rec("QSB", "Công nghệ thực phẩm", listOf("A00", "B00", "B08", "D07", "X10", "X11"), 25.79, 22.63, 23.72, "Thấp", null, TUITION_STD_EN, "Mã 114 (nhóm Hóa-TP-SH) · 2024: 77,36/90 | 2025: 75,43/100 | 2026: 79,08/100 (TA: 58,77)."),
        rec("QSB", "Công nghệ sinh học", listOf("A00", "B00", "B08", "D07", "X10", "X11"), 25.79, 22.63, 23.72, "Thấp", null, TUITION_STD_EN, "Mã 114 (nhóm Hóa-TP-SH) · 2024: 77,36/90 | 2025: 75,43/100 | 2026: 79,08/100 (TA: 59,96)."),
        rec("QSB", "Kỹ thuật vật liệu", listOf("A00", "A01", "X06", "X07"), 22.83, 21.33, 23.66, "Thấp", null, TUITION_STD_ONLY, "Mã 129 · 2024: 68,50/90 | 2025: 71,10/100 | 2026: 78,88/100."),
        rec("QSB", "Kỹ thuật dệt", listOf("A00", "A01", "X06", "X07"), 18.50, 18.23, 20.98, "Thấp", null, TUITION_STD_ONLY, "Mã 112 (nhóm Dệt - May) · 2024: 55,51/90 | 2025: 60,75/100 | 2026: 69,92/100."),

        // 4. XÂY DỰNG – KIẾN TRÚC – MÔI TRƯỜNG – DẦU KHÍ – ĐỊA CHẤT
        rec("QSB", "Kỹ thuật dầu khí", listOf("A00", "A01", "X06", "X07"), 22.04, 18.00, 22.15, "Thấp", null, TUITION_STD_EN, "Tách từ nhóm 120 năm 2026 · 2024: 66,11/90 | 2025: 60,00/100 | 2026: 73,82/100 (TA: 55,76)."),
        rec("QSB", "Kiến trúc", listOf("A00", "A01", "C01", "X06", "X07"), 23.62, 20.23, 21.47, "Thấp", null, TUITION_STD_EN, "Mã 117 · 2024: 70,85/90 | 2025: 67,42/100 | 2026: 71,57/100."),
        rec("QSB", "Kỹ thuật môi trường", listOf("A00", "A01", "B00", "D07", "X07", "X11"), 20.66, 18.28, 20.81, "Thấp", null, TUITION_STD_EN, "Mã 125 (nhóm Tài nguyên & Môi trường) · 2024: 61,98/90 | 2025: 60,93/100 | 2026: 69,38/100."),
        rec("QSB", "Kỹ thuật xây dựng", listOf("A00", "A01", "X06", "X07"), 20.67, 16.52, 20.61, "Thấp", null, TUITION_STD_EN, "Mã 115 (nhóm XD & QLDA XD) · 2024: 62,01/90 | 2025: 55,05/100 | 2026: 68,69/100."),
        rec("QSB", "Kỹ thuật địa chất", listOf("A00", "A01", "X06", "X07"), 22.04, 18.00, 19.68, "Thấp", null, TUITION_STD_ONLY, "Tách từ nhóm 120 năm 2026 · 2024: 66,11/90 | 2025: 60,00/100 | 2026: 65,60/100."),
    )
}
