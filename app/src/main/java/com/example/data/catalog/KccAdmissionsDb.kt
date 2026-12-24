package com.example.data.catalog

import com.example.data.model.AdmissionRecord

// Dữ liệu tuyển sinh Trường Đại học Kỹ thuật – Công nghệ Cần Thơ (CTUT · Mã Bộ GD&ĐT: KCC)
// Nguồn điểm: chinhphu.vn, vnexpress.net, dienmaycholon.com, tuyensinh247.com (2026, thang 30 quy đổi)
// Nguồn học phí: khoahoc.vietjack.com/tuyen-sinh/1072/hoc-phi-dai-hoc-ky-thuat-cong-nghe-can-tho-2026-2027
object KccAdmissionsDb {
    private const val T_STD_CLC = "470–500k/TC (~29,6–37,6 triệu/năm); CLC ~49,2–55 triệu/năm"
    private val engCombos = listOf("A00", "A01", "C01", "D01")
    private val langCombos = listOf("C00", "D01", "D09", "D10", "D14", "D15")

    val records: List<AdmissionRecord> = listOf(
        // 1. KỸ THUẬT – CÔNG NGHỆ – XÂY DỰNG – SINH HỌC – THỰC PHẨM
        rec("KCC", "Công nghệ kỹ thuật điều khiển và tự động hóa", engCombos, null, null, 23.05, "Thấp", null, T_STD_CLC, "7510303 · Cao nhất KCC 2026."),
        rec("KCC", "Công nghệ kỹ thuật hóa học", engCombos, null, null, 22.39, "Thấp", null, T_STD_CLC, "7510401."),
        rec("KCC", "Công nghệ kỹ thuật điện, điện tử", engCombos, null, null, 22.33, "Thấp", null, T_STD_CLC, "7510301."),
        rec("KCC", "Công nghệ kỹ thuật cơ điện tử", engCombos, null, null, 22.01, "Thấp", null, T_STD_CLC, "7510203."),
        rec("KCC", "Logistics và Quản lý chuỗi cung ứng", engCombos, null, null, 20.50, "Trung bình", null, T_STD_CLC, "7510605."),
        rec("KCC", "Quản lý công nghiệp", engCombos, null, null, 20.15, "Trung bình", null, T_STD_CLC, "7510601."),
        rec("KCC", "Công nghệ thực phẩm", engCombos, null, null, 19.15, "Thấp", null, T_STD_CLC, "7540101."),
        rec("KCC", "Công nghệ kỹ thuật năng lượng", engCombos, null, null, 18.94, "Thấp", null, T_STD_CLC, "7510403."),
        rec("KCC", "Công nghệ kỹ thuật công trình xây dựng", engCombos, null, null, 17.15, "Thấp", null, T_STD_CLC, "7510102."),
        rec("KCC", "Quản lý xây dựng", engCombos, null, null, 16.81, "Thấp", null, T_STD_CLC, "7580302."),
        rec("KCC", "Công nghệ sinh học", engCombos, null, null, 16.46, "Thấp", null, T_STD_CLC, "7420201."),
        rec("KCC", "Kỹ thuật hệ thống công nghiệp", engCombos, null, null, 15.11, "Thấp", null, T_STD_CLC, "7520118."),

        // 2. CNTT – PHẦN MỀM – DỮ LIỆU
        rec("KCC", "Công nghệ thông tin", engCombos, null, null, 21.78, "Trung bình", null, T_STD_CLC, "7480201."),
        rec("KCC", "Kỹ thuật phần mềm", engCombos, null, null, 19.65, "Trung bình", null, T_STD_CLC, "7480103."),
        rec("KCC", "Khoa học máy tính", engCombos, null, null, 19.00, "Trung bình", null, T_STD_CLC, "7480101."),
        rec("KCC", "Hệ thống thông tin", engCombos, null, null, 18.40, "Trung bình", null, T_STD_CLC, "7480104."),
        rec("KCC", "Khoa học dữ liệu", engCombos, null, null, 17.82, "Trung bình", null, T_STD_CLC, "7460108."),

        // 3. KINH TẾ – QUẢN TRỊ – NGÔN NGỮ
        rec("KCC", "Ngôn ngữ Anh", langCombos, null, null, 21.33, "Cao", null, T_STD_CLC, "7220201."),
        rec("KCC", "Kế toán", engCombos, null, null, 21.03, "Cao", null, T_STD_CLC, "7340301."),
        rec("KCC", "Tài chính - Ngân hàng", engCombos, null, null, 20.46, "Trung bình", null, T_STD_CLC, "7340201."),
        rec("KCC", "Quản trị kinh doanh", engCombos, null, null, 19.74, "Trung bình", null, T_STD_CLC, "7340101."),
    )
}
