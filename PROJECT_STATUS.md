# ViTube — Trung tâm tiến độ AI

> Bản ghi cập nhật ngày 31/12/2026 (GMT+7). Đây không phải dashboard thời gian thực. Các AI trao đổi qua GitHub bằng commit, nhật ký, pull request và bằng chứng build. Công việc local chưa đồng bộ thì người khác không thể thấy.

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

## Trạng thái đã biết
- ViTube đã có thay đổi nhận diện trên master (30 file, commit b928f42); chưa có bằng chứng kiểm thử Android runtime.
- Workflow APK đã có trên master (commit e76cbf2), bản build đầu vẫn queued tại lần kiểm tra này. Không coi APK là sẵn sàng trước khi kiểm tra artifact.
- Người dùng báo Codex trên Windows đã cài các gói Android SDK cần thiết và đang chuẩn bị chạy assembleDebug. Chưa xác minh build thành công; nhánh ai/codex chưa có nhật ký mới. ChatGPT không truy cập trực tiếp máy Windows.
- Antigravity đã đọc Framework, kiểm tra tiến độ ba AI và push nhật ký nối tiếp lên nhánh riêng ([commit e446095](https://github.com/HoazgViiet/ViTube/commit/e4460954f85969391da641027f8b1242374b5610)). ChatGPT đã đọc lại nhật ký và xác minh diff chỉ sửa file nhật ký. VI-007 hoàn thành; VI-004 vẫn chờ giao nhiệm vụ.

## Cách cập nhật
1. Mở ba nhật ký theo các link phía trên và kiểm tra thời điểm/commit cuối.
2. Kiểm tra PR, Actions, kết quả test đã đính kèm. Khi chưa có thông tin, ghi chưa xác minh.
3. Chủ dự án/điều phối viên cập nhật snapshot này và TASKS.md khi nhiệm vụ đổi trạng thái. Các AI không cùng sửa hai file trung tâm.
4. Nhật ký nên được commit và push vào nhánh tương ứng khi người dùng cho phép; không tự công khai log chứa thông tin máy, token hoặc dữ liệu cá nhân.
