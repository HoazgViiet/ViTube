# ViTube — Bảng nhiệm vụ

Nguồn điều phối trung tâm (ảnh chụp tiến độ, không phải dữ liệu thời gian thực). Người cập nhật: Hoàng Việt/điều phối viên sau khi đối chiếu nhật ký và bằng chứng trên GitHub. Mỗi AI cập nhật nhật ký riêng trên nhánh của mình.

Cập nhật khởi tạo: 31/12/2026 (GMT+7).

| ID | Nhiệm vụ | Chủ nhiệm | Trạng thái snapshot | Phạm vi | Bằng chứng / bước tiếp theo |
|---|---|---|---|---|---|
| VI-001 | Đổi thương hiệu và làm mới UI | ChatGPT | DONE (mã nguồn) | app/res, ThemeHelper, branding | [Commit b928f42](https://github.com/HoazgViiet/ViTube/commit/b928f428a1a77e6bd9a0469861f0c94c866ffa74), kiểm tra tĩnh; runtime thuộc VI-005 |
| VI-002 | Quy trình tạo APK bằng GitHub Actions | ChatGPT | IN_PROGRESS (build chờ) | .github/workflows/vitube-apk.yml | [Run 52797854565](https://github.com/HoazgViiet/ViTube/actions/runs/52797854565): queued lần kiểm tra khởi tạo; đợi artifact hoặc chẩn đoán lỗi |
| VI-003 | Cài môi trường Android và build trên Windows | Codex | IN_PROGRESS (người dùng báo) | môi trường local, D:\ViTube-master | Ảnh người dùng cho thấy Codex đang chuẩn bị cài JDK 17, chưa xác minh APK hoặc thay đổi local |
| VI-004 | Review thiết kế, accessibility, trải nghiệm sử dụng | Antigravity | TODO (đề xuất) | app/src/main/res; đọc/review trước | Chờ chủ dự án giao; không sửa để tránh đụng quá trình build hiện tại |
| VI-005 | Kiểm thử APK trên Android | Hoàng Việt / AI hỗ trợ | BLOCKED | bản debug đã cài, luồng chính | Cần APK build thành công; thực hiện checklist, đặc biệt phát video/livestream |
| VI-006 | Thiết lập phối hợp ba AI | ChatGPT | REVIEW | tài liệu và nhánh AI | Chủ dự án kiểm tra hướng dẫn, quy tắc và kết nối nhật ký |

## Trạng thái
- TODO: chưa được bắt đầu hoặc mới đề xuất.
- IN_PROGRESS: đã có người nhận, có thời điểm và phạm vi rõ ràng.
- BLOCKED: có trở ngại, cần thông tin/hành động cụ thể.
- REVIEW: đã thực hiện, có bằng chứng, chờ review/merge/nghiệm thu.
- DONE: tiêu chí của đúng nhiệm vụ đã được xác minh; không đồng nghĩa toàn ứng dụng đã kiểm thử.
- CANCELLED: chủ dự án quyết định dừng.

## Thêm nhiệm vụ
Cấp ID duy nhất, mô tả mục tiêu/tiêu chí, chủ nhiệm, nhánh, phạm vi dự kiến và điều kiện bàn giao. Phân việc không trùng file; chỉ một AI sửa một phần tại một thời điểm. Không tự thay đổi nhiệm vụ người khác. Khi thông tin cũ, đánh dấu "chưa xác minh" và kiểm tra nhật ký mới nhất.

## Cập nhật VI-018 — bàn giao demo cuối, 31/12/2026
Các trạng thái khởi tạo phía trên là lịch sử, không phải trạng thái live. Nhật ký Codex đã ghi baseline d43e17e7 build và11 unit tests đạt, runtime lúc đó NOT_RUN; không áp kết quả ấy cho ViTube2.0 theo demo cuối. Antigravity hiện tạm dừng; Codex tiếp quản phần còn lại, ChatGPT review.

| Mốc | Nhiệm vụ | Chủ nhiệm | Trạng thái hiện tại | Bằng chứng/điều kiện |
|---|---|---|---|---|
| VI-018/HANDOFF | Mẫu HTML có checksum, script dựng/chụp, spec, hợp đồng, ma trận nghiệm thu | ChatGPT | REVIEW — đã chuẩn bị bộ bàn giao | [CODEX_START](CODEX_START.md);18 assertion HTML đạt, không chứng minh Android |
| VI-018/M0 | Kiểm tra worktree, baseline, tích hợp chọn lọc logo/locale/UI | Codex | TODO | Không ghi đè thay đổi local; checkpoint source SHA |
| VI-018/M1 | P0 Home/Music/Live VN và loading/error/empty/retry | Codex | TODO | Nguồn thật, test mạng/timeout/cancellation; không ép Music thành Home |
| VI-018/M2 | UI/player/2x/audio-track/DVR/PiP đúng mẫu | Codex; ChatGPT review | TODO | Hình Android đối chiếu HTML và test thao tác thật |
| VI-018/M3 | Hoàn thiện9nhóm theo đặc tả | Codex | TODO | [Ma trận nghiệm thu](docs/design/vitube-2.0/ACCEPTANCE.md) từng ID; không mock |
| VI-018/M4 | Unit/lint/build, thiết bị online, cài mới/cập nhật và APK checksum | Codex; chủ dự án nghiệm thu | TODO | Không DONE nếu thiếu test runtime, không merge master |

Không tự khởi động một agent khác bằng cách ghi bảng này. Chủ dự án mở phiên Codex; nó đọc `CODEX_START.md` và thực thi theo mốc. Các bước bị chặn được ghi BLOCKED kèm nguyên nhân, không tự đánh dấu hoàn thành.
