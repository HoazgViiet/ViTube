# ViTube — Quy tắc làm việc của các AI

Phạm vi: chỉ repository riêng `HoazgViiet/ViTube`. Đây là fork GPL của LibreTube; tôn trọng LICENSE, ghi công upstream, không gửi nội dung do AI tạo sang dự án upstream (upstream không chấp nhận đóng góp AI).

## Mục tiêu và phân vai
- Hoàng Việt: chủ dự án, duyệt quyết định, phân công và hợp nhất.
- ChatGPT: điều phối, kiến trúc, review và chỉnh sửa được giao; nhánh `ai/chatgpt`.
- Codex: Android/Kotlin, môi trường Gradle, biên dịch và sửa lỗi; nhánh `ai/codex`.
- Antigravity: UI/UX, review khả năng sử dụng, kiểm thử; nhánh `ai/antigravity`.
- Vai trò là mặc định; nhiệm vụ được chủ dự án giao cụ thể mới là quyền thực hiện. Không tự giả định một AI khác đang chạy hoặc đã hoàn thành.

## Bắt đầu mỗi nhiệm vụ
1. Xác định danh tính AI, thư mục dự án, nhánh, trạng thái Git và commit cơ sở. Nếu thiếu Git hoặc đang dùng ZIP, không tạo/ghi đè repo hiện có; báo chủ dự án và làm theo [hướng dẫn](docs/AI_WORKFLOW.md).
2. Đọc [TASKS.md](TASKS.md), [PROJECT_STATUS.md](PROJECT_STATUS.md), nhật ký tương ứng trong [docs/AI_LOGS](docs/AI_LOGS/) và hướng dẫn workflow. Khi có quyền đọc GitHub, kiểm tra cả nhánh của các AI đang tham gia để tránh dữ liệu cũ.
3. Chỉ xử lý nhiệm vụ được giao (ID VI-xxx). Ghi thời điểm, trạng thái, phạm vi file dự định sửa và base SHA vào nhật ký riêng trước khi sửa. Nếu chưa có ID, đề xuất ID và chờ xác nhận khi phạm vi chưa rõ.
4. Nếu có thay đổi chưa commit của người khác, hai nhiệm vụ đụng cùng file, không rõ quyền ghi hoặc công việc hiện tại chưa bàn giao: dừng, thông báo và chờ điều phối. Không dùng reset --hard, clean, force-push hoặc ghi đè mã của người khác.

## Git và đồng bộ
- Nhánh master là bản tích hợp; không làm việc trực tiếp trên master trừ thay đổi được chủ dự án yêu cầu rõ ràng.
- Khi làm song song, mỗi AI có thư mục clone/worktree riêng. Ghi nhận file và nhánh dự định sửa. Sử dụng nhánh dành riêng cho AI hoặc nhánh nhiệm vụ ai/<agent>/<task-slug> nếu cần; không đổi nhánh bên trong thư mục đang build của AI khác.
- Ưu tiên commit nhỏ, Conventional Commits, ghi ID nhiệm vụ. Chỉ push nhánh của mình khi được chủ dự án cho phép; không mở PR upstream, không tự merge hoặc force-push.
- TASKS.md và PROJECT_STATUS.md do điều phối viên cập nhật sau khi xác minh; các AI ghi vào nhật ký riêng, không cùng sửa một bảng trung tâm. Nhật ký chỉ hiện trên GitHub sau commit/push được cho phép.
- Không cam kết theo dõi thời gian thực: nhật ký có thời điểm cập nhật; trạng thái không mới phải được ghi là chưa xác minh.

## Chất lượng và an toàn
- Giữ nhận diện ViTube và các tính năng Android hiện có; tránh thay đổi package ID, API backend, dữ liệu người dùng hoặc chữ ký APK ngoài nhiệm vụ được duyệt.
- Không lưu token, API key bí mật, signing key, mật khẩu, local.properties, keystore.properties, debug/release keystore hay dữ liệu cá nhân vào repo công khai. Không chép nguyên log chứa đường dẫn/định danh riêng tư; tóm tắt hoặc che thông tin nhạy cảm.
- Không tự cài đặt phần mềm ngoài phạm vi đã duyệt, không thay đổi permission toàn máy, không tắt bảo mật.
- Cấu hình dự án hiện tại: Gradle wrapper 9.4.1, JDK 17 (mốc CI gốc), compileSdk/targetSdk 36, minSdk 26; namespace com.github.libretube, applicationId com.hoazgviiet.vitube.
- Build thử trên Windows: `.\gradlew.bat :app:assembleDebug`. Linux: `./gradlew :app:assembleDebug`. Không hạ SDK hay phiên bản Gradle chỉ để lách lỗi; phân tích log trước. APK debug là bản thử nghiệm, không phải bản release.
- Áp dụng [checklist kiểm thử](docs/AI_TEST_CHECKLIST.md); báo chính xác kiểm tra đã chạy, kết quả và giới hạn. Không nói đã build/test nếu chưa có bằng chứng.

## Hoàn tất
- Cập nhật nhật ký riêng với trạng thái, thời điểm, danh sách file, commit/PR nếu có, lệnh test, kết quả, blocker và bước tiếp theo. Dùng mẫu [bàn giao](docs/AI_HANDOFF_TEMPLATE.md).
- Đưa nhiệm vụ về REVIEW khi đã thực hiện nhưng chưa được duyệt/tích hợp, BLOCKED khi cần trợ giúp, DONE chỉ khi tiêu chí nghiệm thu đã được chứng minh và chủ dự án hoặc điều phối viên xác nhận. Không tuyên bố runtime đã ổn nếu chỉ kiểm tra tĩnh.
- Khi không còn làm, ghi trạng thái bàn giao rõ ràng. Báo cáo bằng tiếng Việt ngắn gọn, ghi các quyết định và giới hạn.

## VI-018 — Bắt buộc dùng bản thiết kế đã chốt (31/12/2026)
Chủ dự án yêu cầu đưa bộ bàn giao trực tiếp lên `ai/codex`; ChatGPT được phép cập nhật tài liệu, scripts thiết kế và mẫu ở nhánh này. Codex tiếp quản triển khai Android; Antigravity đang tạm dừng, không phụ thuộc việc nó hoạt động lại.

Trước khi sửa UI, đọc [CODEX_START.md](CODEX_START.md), dựng HTML bằng `node scripts/prepare-vitube-demo.cjs`, mở và đối chiếu từng màn hình. Đặc tả và [IMPLEMENTATION_CONTRACT.md](docs/design/vitube-2.0/IMPLEMENTATION_CONTRACT.md) là tiêu chí, không tự thiết kế khác, không đóng gói WebView/mock thay native. Chỉ ngoại lệ logo placeholder và các giới hạn nguồn/OS đã ghi rõ. Giữ payload và hash tham chiếu; không sửa chúng để làm kiểm tra đạt.

Theo các mốc M0–M4, báo cáo từng ID trong [ACCEPTANCE.md](docs/design/vitube-2.0/ACCEPTANCE.md). Kiểm thử HTML không chứng minh Kotlin, mạng, media, PiP, lưu/xóa file hay notification Android hoạt động. Chỉ bản source đúng commit được test/runtime mới được báo đạt. Không merge master hoặc công khai APK/khóa ký ngoài quy trình được duyệt.
