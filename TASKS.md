# ViTube — Bảng nhiệm vụ

Nguồn điều phối trung tâm (ảnh chụp tiến độ, không phải dữ liệu thời gian thực). Người cập nhật: Hoàng Việt/điều phối viên sau khi đối chiếu nhật ký và bằng chứng trên GitHub. Mỗi AI cập nhật nhật ký riêng trên nhánh của mình.

Cập nhật: 31/12/2026 (GMT+7).

| ID | Nhiệm vụ | Chủ nhiệm | Trạng thái snapshot | Phạm vi | Bằng chứng / bước tiếp theo |
|---|---|---|---|---|---|
| VI-001 | Đổi thương hiệu và làm mới UI | ChatGPT | DONE (mã nguồn) | app/res, ThemeHelper, branding | [Commit b928f42](https://github.com/HoazgViiet/ViTube/commit/b928f428a1a77e6bd9a0469861f0c94c866ffa74), kiểm tra tĩnh; runtime thuộc VI-005 |
| VI-002 | Quy trình tạo APK bằng GitHub Actions | ChatGPT | IN_PROGRESS (build chờ) | .github/workflows/vitube-apk.yml | [Run 52797854565](https://github.com/HoazgViiet/ViTube/actions/runs/52797854565): queued lần kiểm tra khởi tạo; đợi artifact hoặc chẩn đoán lỗi |
| VI-003 | Cài môi trường Android và build trên Windows | Codex | IN_PROGRESS (người dùng báo) | môi trường local, D:\ViTube-master | Ảnh người dùng cho thấy SDK Manager đã cài các gói và Codex chuẩn bị chạy assembleDebug; chưa có APK hoặc kết quả build được xác minh |
| VI-004 | Review thiết kế, accessibility, trải nghiệm sử dụng | Antigravity | TODO (đề xuất) | app/src/main/res; đọc/review trước | Chờ chủ dự án giao; không sửa để tránh đụng quá trình build hiện tại |
| VI-005 | Kiểm thử APK trên Android | Hoàng Việt / AI hỗ trợ | BLOCKED | bản debug đã cài, luồng chính | Cần APK build thành công; thực hiện checklist, đặc biệt phát video/livestream |
| VI-006 | Thiết lập phối hợp ba AI | ChatGPT | REVIEW | tài liệu và nhánh AI | Chủ dự án kiểm tra hướng dẫn, quy tắc và kết nối nhật ký |
| VI-007 | Kết nối Antigravity và đồng bộ nhật ký | Antigravity / ChatGPT xác minh | DONE | chỉ nhật ký Antigravity | [Commit e446095](https://github.com/HoazgViiet/ViTube/commit/e4460954f85969391da641027f8b1242374b5610); đã đọc được nhật ký trên GitHub, không đổi code |

| VI-018 | Chốt đặc tả ViTube 2.0 và điều phối triển khai | ChatGPT / Codex | REVIEW (thiết kế); Android TODO | [Đặc tả đã duyệt](docs/VITUBE_2_0_APPROVED_SPEC.md) | 9/9 nhóm đã duyệt; tích hợp trên ai/codex sau kiểm tra worktree, ưu tiên P0 dữ liệu, chưa build/runtime |

## Trạng thái
- TODO: chưa được bắt đầu hoặc mới đề xuất.
- IN_PROGRESS: đã có người nhận, có thời điểm và phạm vi rõ ràng.
- BLOCKED: có trở ngại, cần thông tin/hành động cụ thể.
- REVIEW: đã thực hiện, có bằng chứng, chờ review/merge/nghiệm thu.
- DONE: tiêu chí của đúng nhiệm vụ đã được xác minh; không đồng nghĩa toàn ứng dụng đã kiểm thử.
- CANCELLED: chủ dự án quyết định dừng.

## Thêm nhiệm vụ
Cấp ID duy nhất, mô tả mục tiêu/tiêu chí, chủ nhiệm, nhánh, phạm vi dự kiến và điều kiện bàn giao. Phân việc không trùng file; chỉ một AI sửa một phần tại một thời điểm. Không tự thay đổi nhiệm vụ người khác. Khi thông tin cũ, đánh dấu "chưa xác minh" và kiểm tra nhật ký mới nhất.
