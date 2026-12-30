# ViTube — Trung tâm tiến độ AI

> Bản ghi cập nhật ngày 31/12/2026 (GMT+7). Đây không phải dashboard thời gian thực. Các AI trao đổi qua GitHub bằng commit, nhật ký, pull request và bằng chứng build. Công việc local chưa đồng bộ thì người khác không thể thấy.

## Mở nhanh
- [Bảng nhiệm vụ](TASKS.md)
- [Lộ trình ViTube 2.0](docs/VITUBE_2_0_ROADMAP.md)
- [Phiếu giao việc Codex](docs/AI_ASSIGNMENTS/CODEX.md)
- [Phiếu giao việc Antigravity](docs/AI_ASSIGNMENTS/ANTIGRAVITY.md)
- [Quy tắc chung AGENTS.md](AGENTS.md)
- [Quy trình phối hợp / cài đặt Windows](docs/AI_WORKFLOW.md)
- [Mẫu nhật ký bàn giao](docs/AI_HANDOFF_TEMPLATE.md)
- [Checklist kiểm thử](docs/AI_TEST_CHECKLIST.md)
- [Nhật ký ChatGPT — nhánh riêng](https://github.com/HoazgViiet/ViTube/blob/ai/chatgpt/docs/AI_LOGS/chatgpt.md)
- [Nhật ký Codex — nhánh riêng](https://github.com/HoazgViiet/ViTube/blob/ai/codex/docs/AI_LOGS/codex.md)
- [Nhật ký Antigravity — nhánh riêng](https://github.com/HoazgViiet/ViTube/blob/ai/antigravity/docs/AI_LOGS/antigravity.md)
- [Các nhánh](https://github.com/HoazgViiet/ViTube/branches)
- [Pull requests của fork](https://github.com/HoazgViiet/ViTube/pulls)
- [GitHub Actions](https://github.com/HoazgViiet/ViTube/actions)
- [Build APK hiện tại](https://github.com/HoazgViiet/ViTube/actions/runs/52797854565)

## Trạng thái đã biết — kick-off 2.0
- Master giữ bản tích hợp trước đây; các chỉnh sửa VI-008 + VI-009 đã commit trên [ai/chatgpt](https://github.com/HoazgViiet/ViTube/commit/d43e17e7b87b628ea0b0402690b903fc9ceba59b), chưa merge và chưa build Android.
- VI-008: nền danh sách Cài đặt, insets, ưu tiên tiếng Việt; cần xác nhận runtime.
- VI-009: công tắc ẩn Shorts trong Home/Xu hướng/Kênh đăng ký/Tìm kiếm và lời chào local-first không cần tài khoản. Kiểm tra tĩnh 3 XML, 556/556 khóa dịch; 2 unit test đã viết chưa chạy.
- Workflow APK #52797854565 đã kết thúc cancelled; không có bằng chứng artifact của run đó. Codex đã xác nhận APK cũ tồn tại trên máy Windows bằng kích thước/hash ([nhật ký Codex](https://github.com/HoazgViiet/ViTube/blob/ai/codex/docs/AI_LOGS/codex.md)); commit build và runtime chưa xác minh. VI-003 REVIEW.
- Codex đã ghi checkpoint VI-010 lên GitHub ([8851c6f](https://github.com/HoazgViiet/ViTube/commit/8851c6fc6a2f975b78737c555f02af74ff8cee75)): đang dò lại JDK/SDK, Gradle và runtime chưa chạy tại thời điểm checkpoint. VI-011/012/014 vẫn chờ baseline.
- Antigravity đã được giao VI-004 (review độc lập) rồi VI-013 (UI layout). Tình trạng thực thi mới **chưa xác minh**.
- VI-017: logo đỏ-cam do chủ dự án cung cấp đã áp dụng vào launcher/splash trên [ai/chatgpt — 0196e3cf](https://github.com/HoazgViiet/ViTube/commit/0196e3cf9fe7755f865442268a598f9b0977649a); nguồn ảnh giữ nguyên, bản adaptive/round/monochrome và main/debug đã chuẩn bị; chưa build. Codex không dừng build VI-010 đang chạy; lần build kế tiếp dùng VI-017. Antigravity giữ logo, không đổi palette chung khi chưa được yêu cầu.
- VI-016: chỉ tích hợp khi người dùng duyệt sau build/test. Không thay đổi nhánh ai/codex/ai/antigravity thay mặt họ.
- Repo fork hiện tắt Issues; dùng tài liệu nhiệm vụ và nhật ký nhánh là cơ chế chính, không tuyên bố theo dõi thời gian thực.

## Cách cập nhật
1. Mở ba nhật ký theo các link phía trên và kiểm tra thời điểm/commit cuối.
2. Kiểm tra PR, Actions, kết quả test đã đính kèm. Khi chưa có thông tin, ghi chưa xác minh.
3. Chủ dự án/điều phối viên cập nhật snapshot này và TASKS.md khi nhiệm vụ đổi trạng thái. Các AI không cùng sửa hai file trung tâm.
4. Nhật ký nên được commit và push vào nhánh tương ứng khi người dùng cho phép; không tự công khai log chứa thông tin máy, token hoặc dữ liệu cá nhân.
