# VI-018 — Sửa từng phần, nghiệm thu bằng bằng chứng

Chủ dự án yêu cầu sửa cẩn thận từng phần để APK đúng demo đã chốt. Không thay thế đặc tả, không thu hẹp chín nhóm tính năng. Không quay lại làm demo mới.

## Mã nguồn đã sửa trong lượt này

| Đợt | Commit | Nội dung | Trạng thái bằng chứng |
|---|---|---|---|
| 1 | 000e185f2b1dc5f322e6c7067fd74cf1fa4dfce2 | Tách Job tải theo category; bỏ request trùng; giữ cache/scroll từng category; đúng cancellation/timeout; thêm test | Đã push. Compile cùng đợt 2 PASS. Unit test mới chưa chạy. Nguồn mạng/runtime NOT_RUN |
| 2 | 9ae332ce4daaf887352352a35ea781a80c828280 | Theme đỏ-cam sáng/tối; gear hiện trực tiếp và đóng Settings; null-safe Intent; bỏ Donate toolbar/About | CI run 53004968157 chạy assembleDebug PASS; không chạy unit/lint/runtime |
| 3 | c9c7a12c85de8d7a3557118236478a2425cbf687 | Bốn mục dưới cố định, nhãn luôn hiện, Music/Live hai route riêng; script kiểm tra tĩnh | Đã push. 42/42 kiểm tra tĩnh trên các file sửa đạt. CI run 53006158965 đang kiểm tra lúc ghi tài liệu; chưa gắn PASS cho build đợt 3 |

42 kiểm tra tĩnh bao gồm XML, menu, route và mẫu mã nguồn. Không phải 42 unit test hoặc thử nghiệm Android. Các file demo và hash tham chiếu không thay đổi.

## Lưu ý CI quan trọng
Run 53004968157 checkout đúng 9ae332c và ./gradlew assembleDebug hoàn tất. Nhưng bước ký thêm báo thiếu signingKey/ANDROID_SIGNING_KEY; upload không tìm thấy app-debug-signed.apk. Vì vậy job xanh không có nghĩa có artifact APK được upload. Không đưa khóa ký lên chat/repository; không thay chữ ký hoặc gỡ app hiện có để lách lỗi. Dùng môi trường ký debug hiện có của chủ dự án khi build/cài cập nhật bằng Codex.

## Cổng A — Đồng bộ và xác minh build trước khi sửa tiếp
1. Kiểm tra workspace thật, nhánh ai/codex, HEAD, git status và diff. Lưu/bảo toàn thay đổi local; chỉ fast-forward khi an toàn. Không reset --hard, clean, force-push hoặc merge master.
2. Đọc các log chatgpt-corrective*.md, CODEX_START.md, IMPLEMENTATION_CONTRACT.md và ACCEPTANCE.md. Không áp lại patch cũ chồng lên các commit mới.
3. Chạy `python scripts/check_vi018_repairs.py`. Script không cần package Python ngoài thư viện chuẩn.
4. Chạy `.\gradlew.bat :app:testDebugUnitTest :app:lintDebug :app:assembleDebug`. Ghi số test và kết quả thật. Kiểm tra báo cáo lint vì abortOnError=false đang tồn tại từ trước; exit 0 không có nghĩa lint sạch.
5. Ghi source SHA, trạng thái working tree, applicationId/version từ output-metadata.json, APK size và SHA-256. Debug hiện cấu hình suffix .debug; không nhầm bản release đã cài.

## Cổng B — Nguồn dữ liệu và phát thật: ưu tiên cao nhất
- Lỗi không tải Home/Music vẫn CHƯA được giải quyết bằng bằng chứng runtime. Việc tách request chỉ sửa lifecycle/concurrency, không xác nhận kiosk hoạt động.
- Xác định thiết bị qua `adb devices -l`; cần trạng thái device, không offline/unauthorized. BlueStacks của chủ dự án đã mở được APK nhưng máy Codex phải kết nối được ADB.
- Thu logcat đúng process/package lúc mở Home, Music và Live; lưu exception class, endpoint không chứa secret, mã HTTP nếu có, vùng yêu cầu, thời điểm và cách tái hiện. Không công khai token/cookie/thông tin người dùng.
- Phân biệt lỗi extractor/nguồn không hỗ trợ VN, lỗi parsing, timeout, rate limit và lỗi mạng. Không kết luận chỉ dựa vào dòng thông báo lỗi chung.
- Kiểm tra phát video trực tiếp bằng nội dung được phép sử dụng riêng với khả năng tải feed. Không đổi quốc gia ngầm, không gắn dữ liệu tìm kiếm thành chart chính thức, không hardcode video mẫu.
- Sửa đúng nguyên nhân đã tái hiện, thêm test phù hợp, build kiểm thử và thử lại trên thiết bị. Nếu chưa có log/thiết bị, đánh dấu BLOCKED/NOT_RUN và chỉ làm phần độc lập; không coi P0 đạt.

## Cổng C — Giao diện theo demo, không chỉ màu và menu
Đợt sửa hiện tại mới xử lý một phần giao diện. Các việc CHƯA hoàn thiện gồm: header dùng logo chính thức và trung tâm thông báo thực; bốn tab trên xuất hiện đồng nhất đúng ngữ cảnh; Music layout riêng; các màn hình Library/Settings chi tiết và hành vi giữ trạng thái. Không tạo bell giả trỏ sang Cài đặt để coi là trung tâm thông báo.

Đối chiếu ảnh Android với HTML tại 360/390/430dp phù hợp, theme sáng/tối/AMOLED và font lớn. Dùng theme ViTube để đối chiếu palette; không xóa lựa chọn theme khác đã lưu của người dùng. Bấm chuyển Live -> Music -> Subscriptions -> Library, rồi mở/đóng Settings. Xác nhận đủ bốn nút dưới và không có menu bị yêu cầu bỏ.

## Cổng D — Chức năng thật theo các nhóm còn lại
- Player: tua đôi, hold 2x rồi trả đúng tốc độ cũ, audio track thật, PiP trong/ngoài app, DVR/live edge; không tạo player thứ hai.
- Downloads: migration MediaStore/URI an toàn cho Movies/ViTube và Music/ViTube; tải, phát offline và xóa tệp thật sau xác nhận. Không xóa dữ liệu cũ trong migration.
- Music/search/subscriptions/library/settings: rà từng ID ACCEPTANCE.md; chỉ cung cấp lựa chọn được nguồn hỗ trợ. Những mục hiện chỉ có nền tảng không được đánh dấu hoàn chỉnh.
- Lint: tách lỗi mới với lỗi cũ; không ẩn lỗi/sửa baseline để giả số 0. Ưu tiên lỗi crash/lifecycle/layout/permission; không sửa hàng loạt locale không liên quan trong một commit.

## Cổng E — Bàn giao
Sau mỗi nhóm: commit riêng + file đã đổi + test thực chạy + ảnh/log + giới hạn + bước tiếp. APK kiểm thử được phép build để thử nhóm đang sửa; không gọi đó là bản hoàn chỉnh. Chỉ nghiệm thu toàn ViTube khi cả UI và tính năng đã được kiểm chứng. Không dùng kết quả HTML hay assembleDebug thay runtime.

## Mẫu báo cáo bắt buộc
- Commit và branch:
- Nhóm đang sửa:
- Nguyên nhân đã xác minh:
- File sửa:
- Static / unit / lint / build:
- Thiết bị + runtime / ảnh / log:
- Chức năng còn lỗi hoặc NOT_RUN:
- APK hash và package thực:
- Bước tiếp theo:
