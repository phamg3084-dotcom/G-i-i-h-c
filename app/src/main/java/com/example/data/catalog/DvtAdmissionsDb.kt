package com.example.data.catalog

import com.example.data.model.AdmissionRecord

// Dữ liệu tuyển sinh đầy đủ Trường Đại học Trà Vinh (TVU · Mã Bộ GD&ĐT: DVT)
// Nguồn: diemthi.tuyensinh247.com/diem-chuan/dai-hoc-tra-vinh-DVT.html & công bố TVU 2024–2026
object DvtAdmissionsDb {
    val records: List<AdmissionRecord> = listOf(
        // 1. SỨC KHỎE – Y DƯỢC (772)
        rec("DVT", "Y khoa", listOf("A00", "B00", "B08"), 25.00, 21.25, 23.00, "Thấp", null, "27–63,8 triệu/năm (khối SK 2025)", "7720101 · Đầy đủ 3 năm, cao nhất TVU 2026.", "Khám chữa bệnh lâm sàng đòi hỏi bác sĩ trực tiếp."),
        rec("DVT", "Răng - Hàm - Mặt", listOf("A00", "B00", "B08"), 24.60, 20.75, 22.75, "Thấp", null, "27–63,8 triệu/năm (khối SK 2025)", "7720501 · Đầy đủ 3 năm."),
        rec("DVT", "Dược học", listOf("A00", "B00"), 21.00, 19.00, 20.00, "Trung bình", null, "27–63,8 triệu/năm (khối SK 2025)", "7720201 · Đầy đủ 3 năm."),
        rec("DVT", "Kỹ thuật Xét nghiệm y học", listOf("A00", "B00"), 19.00, 21.50, 20.00, "Trung bình", null, "27–63,8 triệu/năm (khối SK 2025)", "7720601 · Đầy đủ 3 năm."),
        rec("DVT", "Kỹ thuật Phục hồi chức năng", listOf("A00", "B00"), null, 17.25, 19.00, "Thấp", null, "27–63,8 triệu/năm (khối SK 2025)"),
        rec("DVT", "Điều dưỡng", listOf("A00", "B00", "B08"), 19.00, 17.25, 18.25, "Thấp", null, "27–63,8 triệu/năm (khối SK 2025)", "7720301 · Đầy đủ 3 năm."),
        rec("DVT", "Kỹ thuật Hình ảnh y học", listOf("A00", "B00"), null, 17.25, 18.00, "Trung bình", null, "27–63,8 triệu/năm (khối SK 2025)"),
        rec("DVT", "Y học dự phòng", listOf("A00", "B00", "B08"), 19.00, 17.00, 18.00, "Thấp", null, "27–63,8 triệu/năm (khối SK 2025)", "Đầy đủ 3 năm."),
        rec("DVT", "Y tế công cộng", listOf("A00", "B00", "B08"), 19.00, null, 15.00, "Thấp"),

        // 2. XÃ HỘI – LUẬT – NGÔN NGỮ – VĂN HÓA – NGHỆ THUẬT – THỂ THAO
        rec("DVT", "Tâm lý học", listOf("C00", "C08", "C20", "D66", "X66", "X74", "X78"), null, null, 22.50, "Thấp", null, null, "7310401 · Theo Chinhphu.vn."),
        rec("DVT", "Chính trị học", listOf("C00", "C19", "C20", "D01"), null, null, 20.25, "Thấp", null, null, "7310201."),
        rec("DVT", "Ngôn ngữ Trung Quốc", listOf("D01", "D04", "D14", "D15"), 18.20, 22.50, 20.00, "Cao", null, null, "Đầy đủ 3 năm."),
        rec("DVT", "Luật", listOf("A00", "A01", "C00", "D01", "X25", "X70", "X78"), null, null, 20.00, "Trung bình", null, null, "7380101."),
        rec("DVT", "Công tác xã hội", listOf("C00", "C04", "C08", "C20", "D66", "D78", "X66", "X74", "X78"), null, null, 20.00, "Thấp", null, null, "7760101."),
        rec("DVT", "Quản lý nhà nước", listOf("C00", "C04", "D01", "D14", "X70", "X71", "X78"), null, null, 19.00, "Trung bình", null, null, "7310205."),
        rec("DVT", "Quản lý thể dục thể thao", listOf("B03", "B08", "C00", "C14", "D14", "X01", "X58"), 20.00, 22.00, 18.75, "Thấp", null, null, "7810301 · Đầy đủ 3 năm."),
        rec("DVT", "Ngôn ngữ Anh", listOf("D01", "D09", "D10", "D14", "D15", "X26", "X78"), null, null, 15.00, "Cao", null, null, "7220201."),
        rec("DVT", "Ngôn ngữ Khmer", listOf("C00", "D01", "D14", "X01", "X70", "X75", "X79"), null, null, 15.00, "Thấp", null, "Giảm 30% học phí toàn khóa", "7220106."),
        rec("DVT", "Văn hóa học", listOf("C00", "C04", "D01", "D14", "D15", "X70", "X74"), null, null, 15.00, "Trung bình", null, "Giảm 30% học phí toàn khóa", "7229040."),
        rec("DVT", "Âm nhạc học", listOf("N00"), null, null, 15.00, "Thấp", null, "Giảm 30% học phí toàn khóa", "7210201 · Có môn năng khiếu Âm nhạc."),
        rec("DVT", "Biểu diễn nhạc cụ truyền thống", listOf("N00"), null, null, 15.00, "Thấp", null, "Giảm 30% học phí toàn khóa", "7210210 · Có môn năng khiếu Âm nhạc."),

        // 3. KINH TẾ – QUẢN TRỊ – LOGISTICS – DU LỊCH
        rec("DVT", "Logistics và Quản lý chuỗi cung ứng", listOf("A00", "C14", "D01", "D84", "X03", "X23", "X26"), 18.00, 19.20, 17.00, "Trung bình", null, null, "7510605 · Đầy đủ 3 năm."),
        rec("DVT", "Quản trị dịch vụ du lịch và lữ hành", listOf("C00", "D01", "D14", "D15"), null, null, 15.25, "Trung bình"),
        rec("DVT", "Kinh tế", listOf("A00", "A01", "C01", "D01", "X25", "X26", "X53"), null, null, 15.00, "Trung bình", null, null, "7310101."),
        rec("DVT", "Quản trị kinh doanh", listOf("A00", "A01", "A08", "D01", "X02", "X25", "X27"), null, null, 15.00, "Trung bình", null, null, "7340101."),
        rec("DVT", "Thương mại điện tử", listOf("A00", "A01", "D01", "X25", "X26"), null, null, 15.00, "Trung bình"),
        rec("DVT", "Tài chính - Ngân hàng", listOf("A00", "A01", "C01", "D01", "X25", "X53", "X55"), null, null, 15.00, "Trung bình", null, null, "7340201."),
        rec("DVT", "Kế toán", listOf("A00", "A01", "C01", "D01", "X25", "X26", "X53"), null, null, 15.00, "Cao", null, null, "7340301."),
        rec("DVT", "Quản trị văn phòng", listOf("C00", "D01", "D14", "X01"), null, null, 15.00, "Cao"),

        // 4. CNTT – KỸ THUẬT – CÔNG NGHỆ – XÂY DỰNG
        rec("DVT", "Công nghệ thông tin", listOf("A00", "A01", "D01", "D07", "X06", "X26", "X27"), null, null, 15.00, "Trung bình", null, null, "7480201."),
        rec("DVT", "Trí tuệ nhân tạo", listOf("A00", "A01", "D01", "D07", "X06", "X26", "X27"), null, null, 15.00, "Thấp", null, null, "7480107."),
        rec("DVT", "Công nghệ kỹ thuật ô tô", listOf("A00", "A01", "A02", "A03", "X05", "X06", "X07"), 18.00, null, 15.00, "Thấp", null, null, "7510205."),
        rec("DVT", "Công nghệ kỹ thuật cơ khí", listOf("A00", "A01", "A02", "A03", "X05", "X06", "X07"), null, null, 15.00, "Thấp", null, null, "7510201."),
        rec("DVT", "Công nghệ kỹ thuật cơ điện tử", listOf("A00", "A01", "A02", "A03", "X05", "X06", "X07"), null, null, 15.00, "Thấp"),
        rec("DVT", "Công nghệ kỹ thuật điện, điện tử", listOf("A00", "A01", "A03", "C01", "X05", "X06", "X07"), null, null, 15.00, "Thấp", null, null, "7510301."),
        rec("DVT", "Công nghệ kỹ thuật điều khiển và tự động hóa", listOf("A00", "A01", "A03", "C01", "X05", "X06", "X07"), null, null, 15.00, "Thấp"),
        rec("DVT", "Công nghệ kỹ thuật công trình xây dựng", listOf("A00", "A01", "A03", "A04", "X05", "X06", "X07"), null, null, 15.00, "Thấp", null, null, "7510102."),
        rec("DVT", "Công nghệ kỹ thuật hóa học", listOf("A00", "B00", "D07", "X10", "X11"), null, null, 15.00, "Thấp"),
        rec("DVT", "Kỹ thuật môi trường", listOf("A00", "B00", "B08", "D07"), null, null, 15.00, "Thấp"),

        // 5. SINH HỌC – THỰC PHẨM – NÔNG NGHIỆP – THỦY SẢN – THÚ Y
        rec("DVT", "Công nghệ sinh học", listOf("A02", "B00", "B08", "X12", "X14", "X16", "X28"), null, null, 15.00, "Thấp", null, null, "7420201."),
        rec("DVT", "Công nghệ thực phẩm", listOf("A02", "B00", "B08", "X12", "X14", "X16", "X28"), null, null, 15.00, "Thấp", null, null, "7540101."),
        rec("DVT", "Công nghệ nông nghiệp", listOf("A02", "B00", "B08", "X12", "X14", "X16", "X28"), null, null, 15.00, "Thấp"),
        rec("DVT", "Nông nghiệp", listOf("A02", "B00", "B08", "X12", "X14", "X16", "X28"), null, null, 15.00, "Thấp"),
        rec("DVT", "Bảo vệ thực vật", listOf("A02", "B00", "B08", "X12", "X14", "X16", "X28"), null, null, 15.00, "Thấp", null, null, "7620112."),
        rec("DVT", "Nuôi trồng thủy sản", listOf("A02", "B00", "B08", "X12", "X14", "X16", "X28"), null, null, 15.00, "Thấp", null, null, "7620301."),
        rec("DVT", "Thú y", listOf("A02", "B00", "B08", "X12", "X14", "X16", "X28"), null, null, 15.00, "Thấp", null, null, "7640101."),
    )
}
