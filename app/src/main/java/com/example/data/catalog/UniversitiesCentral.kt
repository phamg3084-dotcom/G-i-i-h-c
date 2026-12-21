package com.example.data.catalog

import com.example.data.model.University

// 50 trường Đại học & Học viện Miền Trung – Tây Nguyên (KHÔNG gồm Cao đẳng)
val universitiesCentral: List<University> = listOf(
    // Đà Nẵng & ĐH Đà Nẵng
    University("DDK", "Trường ĐH Bách khoa – ĐH Đà Nẵng", "Trung", "Đà Nẵng", "Công lập"),
    University("DDQ", "Trường ĐH Kinh tế – ĐH Đà Nẵng", "Trung", "Đà Nẵng", "Công lập"),
    University("DDF", "Trường ĐH Ngoại ngữ – ĐH Đà Nẵng", "Trung", "Đà Nẵng", "Công lập"),
    University("DDS", "Trường ĐH Sư phạm – ĐH Đà Nẵng", "Trung", "Đà Nẵng", "Công lập"),
    University("DSK", "Trường ĐH Sư phạm Kỹ thuật – ĐH Đà Nẵng", "Trung", "Đà Nẵng", "Công lập"),
    University("VKU", "Trường ĐH CNTT & TT Việt – Hàn (ĐH Đà Nẵng)", "Trung", "Đà Nẵng", "Công lập"),
    University("DDY", "Trường Y Dược – ĐH Đà Nẵng", "Trung", "Đà Nẵng", "Công lập"),
    University("DDV", "Viện Nghiên cứu & Đào tạo Việt – Anh (ĐHĐN)", "Trung", "Đà Nẵng", "Công lập"),
    University("DTU", "Đại học Duy Tân", "Trung", "Đà Nẵng", "Tư thục"),
    University("DAD", "Trường ĐH Đông Á", "Trung", "Đà Nẵng", "Tư thục"),
    University("DPT", "Trường ĐH Kiến trúc Đà Nẵng", "Trung", "Đà Nẵng", "Tư thục"),
    University("TDK", "Trường ĐH Thể dục Thể thao Đà Nẵng", "Trung", "Đà Nẵng", "Công lập"),
    University("DYT", "Trường ĐH Kỹ thuật Y – Dược Đà Nẵng", "Trung", "Đà Nẵng", "Công lập"),
    University("FPT-DN", "Trường ĐH FPT (Đà Nẵng)", "Trung", "Đà Nẵng", "Tư thục"),
    // Huế & ĐH Huế
    University("DHY", "Trường ĐH Y – Dược – ĐH Huế", "Trung", "Thừa Thiên Huế", "Công lập"),
    University("DHS", "Trường ĐH Sư phạm – ĐH Huế", "Trung", "Thừa Thiên Huế", "Công lập"),
    University("DHT", "Trường ĐH Khoa học – ĐH Huế", "Trung", "Thừa Thiên Huế", "Công lập"),
    University("DHK", "Trường ĐH Kinh tế – ĐH Huế", "Trung", "Thừa Thiên Huế", "Công lập"),
    University("DHF", "Trường ĐH Ngoại ngữ – ĐH Huế", "Trung", "Thừa Thiên Huế", "Công lập"),
    University("DHL", "Trường ĐH Nông Lâm – ĐH Huế", "Trung", "Thừa Thiên Huế", "Công lập"),
    University("DHA", "Trường ĐH Luật – ĐH Huế", "Trung", "Thừa Thiên Huế", "Công lập"),
    University("DHN", "Trường ĐH Nghệ thuật – ĐH Huế", "Trung", "Thừa Thiên Huế", "Công lập"),
    University("DHH", "Trường Du lịch – ĐH Huế", "Trung", "Thừa Thiên Huế", "Công lập"),
    University("HVA", "Học viện Âm nhạc Huế", "Trung", "Thừa Thiên Huế", "Công lập"),
    University("PXU", "Trường ĐH Phú Xuân", "Trung", "Thừa Thiên Huế", "Tư thục"),
    // Bắc Trung Bộ (Thanh Hóa -> Quảng Trị)
    University("HDT", "Trường ĐH Hồng Đức", "Trung", "Thanh Hóa", "Công lập"),
    University("DVD", "Trường ĐH Văn hóa, Thể thao & Du lịch Thanh Hóa", "Trung", "Thanh Hóa", "Công lập"),
    University("TDV", "Trường ĐH Vinh", "Trung", "Nghệ An", "Công lập"),
    University("SKV", "Trường ĐH Sư phạm Kỹ thuật Vinh", "Trung", "Nghệ An", "Công lập"),
    University("YNA", "Trường ĐH Y khoa Vinh", "Trung", "Nghệ An", "Công lập"),
    University("NAU", "Trường ĐH Kinh tế Nghệ An", "Trung", "Nghệ An", "Công lập"),
    University("DCN", "Trường ĐH Công nghiệp Vinh", "Trung", "Nghệ An", "Tư thục"),
    University("DHTH", "Trường ĐH Hà Tĩnh", "Trung", "Hà Tĩnh", "Công lập"),
    University("DQB", "Trường ĐH Quảng Bình", "Trung", "Quảng Bình", "Công lập"),
    // Nam Trung Bộ (Quảng Nam -> Bình Thuận)
    University("DQU", "Trường ĐH Quảng Nam", "Trung", "Quảng Nam", "Công lập"),
    University("DTP", "Trường ĐH Phạm Văn Đồng", "Trung", "Quảng Ngãi", "Công lập"),
    University("DQN", "Trường ĐH Quy Nhơn", "Trung", "Bình Định", "Công lập"),
    University("DQT", "Trường ĐH Quang Trung", "Trung", "Bình Định", "Tư thục"),
    University("DPY", "Trường ĐH Phú Yên", "Trung", "Phú Yên", "Công lập"),
    University("TSN", "Trường ĐH Nha Trang", "Trung", "Khánh Hòa", "Công lập"),
    University("UKH", "Trường ĐH Khánh Hòa", "Trung", "Khánh Hòa", "Công lập"),
    University("TBD", "Trường ĐH Thái Bình Dương", "Trung", "Khánh Hòa", "Tư thục"),
    University("KQK", "Trường Sĩ quan Không quân", "Trung", "Khánh Hòa", "Quân đội / Công an"),
    University("HQH", "Học viện Hải quân", "Trung", "Khánh Hòa", "Quân đội / Công an"),
    University("DPT-BT", "Trường ĐH Phan Thiết", "Trung", "Bình Thuận", "Tư thục"),
    // Tây Nguyên (Lâm Đồng, Đắk Lắk, Kon Tum)
    University("TDL", "Trường ĐH Đà Lạt", "Trung", "Lâm Đồng", "Công lập"),
    University("DYD", "Trường ĐH Yersin Đà Lạt", "Trung", "Lâm Đồng", "Tư thục"),
    University("LQO", "Học viện Lục quân", "Trung", "Lâm Đồng", "Quân đội / Công an"),
    University("TTN", "Trường ĐH Tây Nguyên", "Trung", "Đắk Lắk", "Công lập"),
    University("BMU", "Trường ĐH Y Dược Buôn Ma Thuột", "Trung", "Đắk Lắk", "Tư thục"),
)
