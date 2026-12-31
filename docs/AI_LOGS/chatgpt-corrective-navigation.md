# VI-018 — Đợt sửa 3: thanh điều hướng và phân tách nội dung

AI: ChatGPT. Base 9ae332ce4daaf887352352a35ea781a80c828280; nhánh ai/codex theo chỉ định chủ dự án.

- Thanh dưới cố định Trang chủ / Âm nhạc / Đăng ký / Thư viện; giữ ID và thứ tự chỉ mục cũ để không phá cấu hình start destination.
- Hiện nhãn cả bốn mục, không kéo giãn riêng mục đang chọn. Bỏ entry chỉnh ẩn/đảo menu cũ; không xóa giá trị preference hoặc dữ liệu cá nhân.
- Music luôn dùng category MUSIC. Live có destination riêng; bấm Live từ Home không còn thay preference của Music. Bỏ dải hai tab Music/Live cũ, giữ lại cùng adapter và player.
- Chặn start index không hợp lệ bằng getOrNull, fallback Home.
- Chưa hoàn thiện header logo/chuông, layout Music đầy đủ hay bốn tab trên xuyên suốt các trang; không tuyên bố UI đã giống 100% demo.

Nguồn kiosk VN và Android runtime vẫn chưa xác minh. Không thay nguồn, không mock dữ liệu, không đổi player/DB/signing. Kotlin build đợt này chờ CI/Codex.

Bằng chứng trước đợt này: CI run 53004968157 build commit 9ae332c bằng ./gradlew assembleDebug thành công. Không có testDebugUnitTest/lint trong run đó. Action ký thêm báo thiếu signingKey và không tìm thấy app-debug-signed.apk để upload; do vậy build thành công nhưng không có artifact APK đã ký được đính kèm. Không thay keystore của người dùng để lách lỗi này.
