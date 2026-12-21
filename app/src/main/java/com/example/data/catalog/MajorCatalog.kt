package com.example.data.catalog

import com.example.data.model.MajorCategory

object MajorCatalog {
    val categories: List<MajorCategory> = listOf(
        MajorCategory(
            name = "1. Sư phạm & Giáo dục",
            majors = listOf(
                "Sư phạm Toán học", "Sư phạm Vật lý", "Sư phạm Hóa học", "Sư phạm Sinh học",
                "Sư phạm Tin học", "Sư phạm Ngữ văn", "Sư phạm Lịch sử", "Sư phạm Địa lý",
                "Sư phạm Tiếng Anh", "Sư phạm Tiếng Trung Quốc", "Sư phạm Tiếng Pháp", "Sư phạm Tiếng Nhật",
                "Sư phạm Khoa học tự nhiên", "Sư phạm Lịch sử và Địa lý", "Sư phạm Công nghệ",
                "Sư phạm Kỹ thuật nông nghiệp", "Sư phạm Âm nhạc", "Sư phạm Mỹ thuật",
                "Giáo dục Mầm non", "Giáo dục Tiểu học", "Giáo dục Đặc biệt",
                "Giáo dục Công dân", "Giáo dục Chính trị", "Giáo dục Thể chất",
                "Giáo dục học", "Quản lý giáo dục", "Công nghệ giáo dục", "Tâm lý học giáo dục",
            ),
        ),
        MajorCategory(
            name = "2. Y – Dược – Khoa học Sức khỏe",
            majors = listOf(
                "Y khoa", "Răng - Hàm - Mặt", "Y học cổ truyền", "Y học dự phòng",
                "Dược học", "Hóa dược", "Điều dưỡng", "Hộ sinh",
                "Kỹ thuật Xét nghiệm y học", "Kỹ thuật Hình ảnh y học", "Kỹ thuật Phục hồi chức năng",
                "Kỹ thuật Y sinh", "Dinh dưỡng", "Y tế công cộng", "Quản lý bệnh viện", "Khúc xạ nhãn khoa",
            ),
        ),
        MajorCategory(
            name = "3. CNTT – AI – Dữ liệu – Bán dẫn",
            majors = listOf(
                "Công nghệ thông tin", "Khoa học máy tính", "Kỹ thuật phần mềm", "Hệ thống thông tin",
                "Mạng máy tính và truyền thông dữ liệu", "An toàn thông tin", "Trí tuệ nhân tạo",
                "Khoa học dữ liệu", "Khoa học dữ liệu và Trí tuệ nhân tạo", "Kỹ thuật máy tính",
                "Thiết kế vi mạch", "Công nghệ tài chính", "Hệ thống thông tin quản lý",
                "Toán tin", "Kỹ thuật dữ liệu",
            ),
        ),
        MajorCategory(
            name = "4. Kỹ thuật – Công nghệ – Xây dựng",
            majors = listOf(
                "Công nghệ kỹ thuật cơ khí", "Công nghệ kỹ thuật cơ điện tử", "Công nghệ kỹ thuật ô tô",
                "Kỹ thuật ô tô", "Công nghệ kỹ thuật điện, điện tử", "Công nghệ kỹ thuật điện tử - viễn thông",
                "Công nghệ kỹ thuật điều khiển và tự động hóa", "Kỹ thuật điều khiển và tự động hóa",
                "Kỹ thuật Robot", "Công nghệ kỹ thuật nhiệt (Điện lạnh)", "Năng lượng tái tạo",
                "Công nghệ kỹ thuật hóa học", "Kỹ thuật hóa học", "Công nghệ sinh học", "Công nghệ thực phẩm",
                "Kỹ thuật xây dựng", "Công nghệ kỹ thuật công trình xây dựng",
                "Kỹ thuật xây dựng công trình giao thông", "Kỹ thuật môi trường", "Kỹ thuật dệt",
                "Quản lý công nghiệp", "Kỹ thuật tàu thủy", "Kỹ thuật hàng không", "Kỹ thuật dầu khí",
            ),
        ),
        MajorCategory(
            name = "5. Kinh tế – Tài chính – Quản trị – Logistics",
            majors = listOf(
                "Kinh tế", "Kinh tế quốc tế", "Kinh tế phát triển", "Quản trị kinh doanh",
                "Kinh doanh quốc tế", "Kinh doanh thương mại", "Thương mại điện tử", "Marketing",
                "Digital Marketing", "Tài chính - Ngân hàng", "Kế toán", "Kiểm toán",
                "Quản trị nhân lực", "Quản trị văn phòng", "Bất động sản", "Bảo hiểm",
                "Logistics và Quản lý chuỗi cung ứng", "Quản lý kinh tế", "Kinh doanh nông nghiệp",
            ),
        ),
        MajorCategory(
            name = "6. Luật – Chính trị – Xã hội – Tâm lý",
            majors = listOf(
                "Luật", "Luật kinh tế", "Luật thương mại quốc tế", "Tâm lý học",
                "Xã hội học", "Công tác xã hội", "Chính trị học", "Quản lý nhà nước",
                "Quan hệ quốc tế", "Đông phương học", "Việt Nam học", "Văn hóa học",
                "Quản lý văn hóa", "Lịch sử", "Địa lý học", "Triết học", "Thông tin - Thư viện", "Lưu trữ học",
            ),
        ),
        MajorCategory(
            name = "7. Ngôn ngữ – Truyền thông – Du lịch – Khách sạn",
            majors = listOf(
                "Ngôn ngữ Anh", "Ngôn ngữ Trung Quốc", "Ngôn ngữ Nhật", "Ngôn ngữ Hàn Quốc",
                "Ngôn ngữ Pháp", "Ngôn ngữ Đức", "Ngôn ngữ Khmer", "Tiếng Việt và Văn hóa Việt Nam",
                "Báo chí", "Truyền thông đa phương tiện", "Quan hệ công chúng", "Tổ chức sự kiện",
                "Du lịch", "Quản trị dịch vụ du lịch và lữ hành", "Quản trị khách sạn",
                "Quản trị nhà hàng và dịch vụ ăn uống", "Quản lý hoạt động bay", "Quản lý thể dục thể thao",
            ),
        ),
        MajorCategory(
            name = "8. Kiến trúc – Nghệ thuật – Nông lâm – Thủy sản",
            majors = listOf(
                "Kiến trúc", "Thiết kế nội thất", "Thiết kế đồ họa", "Thiết kế thời trang",
                "Nghệ thuật số", "Đạo diễn điện ảnh - truyền hình", "Âm nhạc học", "Thanh nhạc",
                "Biểu diễn nhạc cụ truyền thống", "Thú y", "Chăn nuôi", "Nông nghiệp",
                "Bảo vệ thực vật", "Công nghệ nông nghiệp", "Nuôi trồng thủy sản", "Lâm nghiệp",
                "Quản lý đất đai", "Quản lý tài nguyên và môi trường", "Khoa học môi trường", "Vật lý học",
            ),
        ),
    )

    val allMajorNames: List<String> = categories.flatMap { it.majors }.distinct()

    val quickMajors: List<String> = listOf(
        "Sư phạm Vật lý",
        "Y khoa",
        "Công nghệ thông tin",
        "Công nghệ kỹ thuật ô tô",
        "Logistics và Quản lý chuỗi cung ứng",
        "Luật kinh tế",
        "Marketing",
        "Kế toán",
        "Tâm lý học",
        "Ngôn ngữ Anh",
        "Thiết kế đồ họa",
        "Thú y",
    )
}
