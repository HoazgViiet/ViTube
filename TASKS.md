# ViTube — Bảng nhiệm vụ

Nguồn điều phối trung tâm (ảnh chụp tiến độ, không phải dữ liệu thời gian thực). Người cập nhật: Hoàng Việt/điều phối viên sau khi đối chiếu nhật ký và bằng chứng trên GitHub. Mỗi AI cập nhật nhật ký riêng trên nhánh của mình.

Cập nhật: 31/12/2026 (GMT+7).

| ID | Nhiệm vụ | Chủ nhiệm | Trạng thái snapshot | Phạm vi | Bằng chứng / bước tiếp theo |
|---|---|---|---|---|---|
| VI-001 | Đổi thương hiệu và làm mới UI | ChatGPT | DONE (mã nguồn) | app/res, ThemeHelper, branding | [Commit b928f42](https://github.com/HoazgViiet/ViTube/commit/b928f428a1a77e6bd9a0469861f0c94c866ffa74), kiểm tra tĩnh; runtime thuộc VI-005 |
| VI-002 | Quy trình tạo APK bằng GitHub Actions | ChatGPT | BLOCKED (run đã cancelled) | .github/workflows/vitube-apk.yml | [Run 52797854565](https://github.com/HoazgViiet/ViTube/actions/runs/52797854565) kết thúc cancelled; build local ưu tiên |
| VI-003 | Cài môi trường Android và build trên Windows | Codex | REVIEW (APK local tồn tại) | môi trường local, D:\ViTube-master | [Nhật ký Codex](https://github.com/HoazgViiet/ViTube/blob/ai/codex/docs/AI_LOGS/codex.md): xác nhận APK 21.464.915 byte/hash trùng; chưa xác minh commit nguồn hoặc runtime |
| VI-004 | Review thiết kế, accessibility, trải nghiệm sử dụng | Antigravity | TODO (đã giao) | đọc/review giao diện trên baseline VI-009 | Đọc [phiếu Antigravity](docs/AI_ASSIGNMENTS/ANTIGRAVITY.md), ghi phát hiện; không sửa trước khi xác định phạm vi |
| VI-005 | Kiểm thử APK trên Android | Hoàng Việt / AI hỗ trợ | IN_PROGRESS (người dùng đã báo lỗi) | bản debug đã cài, luồng chính | Ảnh Cài đặt chồng hình dẫn đến VI-008; cần kiểm thử lại baseline mới |
| VI-006 | Thiết lập phối hợp ba AI | ChatGPT | REVIEW | tài liệu và nhánh AI | Chủ dự án kiểm tra hướng dẫn, quy tắc và kết nối nhật ký |
| VI-007 | Kết nối Antigravity và đồng bộ nhật ký | Antigravity / ChatGPT xác minh | DONE | chỉ nhật ký Antigravity | [Commit e446095](https://github.com/HoazgViiet/ViTube/commit/e4460954f85969391da641027f8b1242374b5610); đã đọc được nhật ký trên GitHub, không đổi code |
| VI-008 | Sửa Cài đặt chồng hình, mặc định tiếng Việt | ChatGPT | REVIEW | nhánh ai/chatgpt; locale, Cài đặt | [d6dda218](https://github.com/HoazgViiet/ViTube/commit/d6dda218a922030d068711c784af774cc71212fd); chờ VI-010 build/runtime |
| VI-009 | ViTube 2.0: lọc Shorts trong khám phá, chào cục bộ không tài khoản | ChatGPT | REVIEW | nhánh ai/chatgpt; DiscoveryFilter, Home/Trends/Search, preference, strings, test | [d43e17e7](https://github.com/HoazgViiet/ViTube/commit/d43e17e7b87b628ea0b0402690b903fc9ceba59b); 556/556 khóa dịch; unit/runtime chưa chạy |
| VI-010 | Baseline ViTube 2.0: build, unit test, xác minh VI-008/009 | Codex | IN_PROGRESS (checkpoint Codex đã đồng bộ) | worktree kiểm thử riêng, không đổi mã nguồn baseline | [Phiếu Codex](docs/AI_ASSIGNMENTS/CODEX.md); build từ commit VI-009, test và ghi hash APK |
| VI-011 | Chẩn đoán và khắc phục livestream xoay vô hạn | Codex | TODO (đã giao, sau VI-010) | player/service/media extractor; không đụng locale/discovery/UI | Thu log có che dữ liệu; phân loại lỗi nguồn/mạng/decoder; timeout, retry có giới hạn, fallback audio/video nếu phù hợp |
| VI-012 | Kiểm thử/hoàn thiện trình phát nâng cao | Codex | TODO (sau VI-011) | player/service và test; tránh viết lại tính năng có sẵn | Phát nền, PiP, cử chỉ, tua, âm thanh, Wi-Fi/4G, 4K theo nguồn/thiết bị; báo khả năng codec |
| VI-013 | UI/UX riêng ViTube 2.0, accessibility | Antigravity | TODO (đã giao, sau VI-004) | layout Home/discovery/library, drawable mới riêng; không đổi logic player, strings, general_settings hoặc activity_settings | Kiểm tra trước, thay đổi nhỏ; giữ IDs và binding, kiểm thử sáng/tối, font lớn, thiết bị nhỏ |
| VI-014 | Kiểm thử dữ liệu cục bộ không tài khoản | Codex + Hoàng Việt | TODO (sau VI-010) | kiểm thử local history, subscriptions, playlists/import-export | Không thêm Google, không bật sync bắt buộc, không xóa dữ liệu cũ |
| VI-015 | Phạm vi Shorts còn lại và tùy chỉnh nâng cao | ChatGPT | TODO (sau VI-009 review) | channel tab/related/recommendations; rà soát trước | Không chặn link trực tiếp, không xóa danh sách đã lưu; không sửa player khi Codex giữ quyền |
| VI-016 | Tích hợp, kiểm thử hồi quy và đóng gói ViTube 2.0 | ChatGPT điều phối / Codex build / Hoàng Việt duyệt | TODO (sau nghiệm thu P0/P1) | nhánh tích hợp khi được phép; release APK, notes, checksum | Không merge thiếu review, không đổi package/signing key chỉ để build, không gắn nhãn stable nếu chưa test |
| VI-017 | Logo ViTube 2.0 do chủ dự án chọn | ChatGPT | REVIEW (tài nguyên đã commit) | launcher/splash, mặc định main/debug; không đổi palette UI | [0196e3cf](https://github.com/HoazgViiet/ViTube/commit/0196e3cf9fe7755f865442268a598f9b0977649a); chờ lần build sau VI-010, kiểm thử launcher/splash trên Android |

## Trạng thái
- TODO: chưa được bắt đầu hoặc mới đề xuất.
- IN_PROGRESS: đã có người nhận, có thời điểm và phạm vi rõ ràng.
- BLOCKED: có trở ngại, cần thông tin/hành động cụ thể.
- REVIEW: đã thực hiện, có bằng chứng, chờ review/merge/nghiệm thu.
- DONE: tiêu chí của đúng nhiệm vụ đã được xác minh; không đồng nghĩa toàn ứng dụng đã kiểm thử.
- CANCELLED: chủ dự án quyết định dừng.

## Thêm nhiệm vụ
Cấp ID duy nhất, mô tả mục tiêu/tiêu chí, chủ nhiệm, nhánh, phạm vi dự kiến và điều kiện bàn giao. Phân việc không trùng file; chỉ một AI sửa một phần tại một thời điểm. Không tự thay đổi nhiệm vụ người khác. Khi thông tin cũ, đánh dấu "chưa xác minh" và kiểm tra nhật ký mới nhất.
