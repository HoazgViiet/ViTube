# ViTube — Trung tâm tiến độ AI

> Cập nhật bàn giao VI-018 ngày31/12/2026: xem [CODEX_START.md](CODEX_START.md). Thiết kế đã duyệt; bộ HTML và hướng dẫn đã chuẩn bị. Android theo demo cuối chưa được nghiệm thu. Phần snapshot khởi tạo bên dưới được giữ làm lịch sử, không phải trạng thái hiện tại của các phiên AI.

> Bản ghi khởi tạo ngày 31/12/2026 (GMT+7). Đây không phải dashboard thời gian thực. Các AI trao đổi qua GitHub bằng commit, nhật ký, pull request và bằng chứng build. Công việc local chưa đồng bộ thì người khác không thể thấy.

## Mở nhanh
- [Bảng nhiệm vụ](TASKS.md)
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

## Trạng thái đã biết (snapshot khởi tạo, đã cũ)
- ViTube đã có thay đổi nhận diện trên master (30 file, commit b928f42); chưa có bằng chứng kiểm thử Android runtime.
- Workflow APK đã có trên master (commit e76cbf2), bản build đầu đang queued ở lần kiểm tra khởi tạo framework. Không coi APK là sẵn sàng trước khi kiểm tra artifact.
- Người dùng báo Codex trên Windows đang xử lý việc thiếu JDK/SDK. ChatGPT không truy cập được trạng thái máy Windows trực tiếp.
- Chưa có công việc Antigravity đã thực hiện được xác minh.

## Cách cập nhật
1. Mở ba nhật ký theo các link phía trên và kiểm tra thời điểm/commit cuối.
2. Kiểm tra PR, Actions, kết quả test đã đính kèm. Khi chưa có thông tin, ghi chưa xác minh.
3. Chủ dự án/điều phối viên cập nhật snapshot này và TASKS.md khi nhiệm vụ đổi trạng thái. Các AI không cùng sửa hai file trung tâm.
4. Nhật ký nên được commit và push vào nhánh tương ứng khi người dùng cho phép; không tự công khai log chứa thông tin máy, token hoặc dữ liệu cá nhân.

## Bàn giao thiết kế cuối — VI-018
- Nhánh đích ai/codex, base đọc trước bàn giao: `1f547dbcd9850a57c963f659ce4efab1f0bb4c91`. Không sửa app/Kotlin/XML trong commit bàn giao này.
- HTML chuẩn được lưu gzip/base64 kiểm tra SHA-256; script Node dựng lại đúng HTML offline. Có script tạo16 ảnh và18kiểm tra UI mô phỏng; [kết quả và giới hạn](docs/design/vitube-2.0/BROWSER_QA.md).
- [Spec đầy đủ](docs/VITUBE_2_0_APPROVED_SPEC.md), [hợp đồng](docs/design/vitube-2.0/IMPLEMENTATION_CONTRACT.md), [nghiệm thu Android](docs/design/vitube-2.0/ACCEPTANCE.md).
- ChatGPT đã chuẩn bị tài liệu/nguồn mẫu; Codex chưa được khởi chạy từ việc ghi commit này; Antigravity tạm dừng. Người dùng gửi lệnh bắt đầu cho Codex trong workspace.
- Build/runtime bản Android theo demo: NOT_RUN. Kết quả11unit tests baseline cũ không được sử dụng thay chứng cứ bản mới. Không gọi9/9thiết kế là9/9tính năng Android hoàn thành.
- Mục tiêu tiếp theo M0–M4 nằm trong CODEX_START vàTASKS. Không merge master, không force-push, không mất dữ liệu local. Trạng thái công việc chưa push của người dùng không thể xác minh từ kết nối GitHub.
