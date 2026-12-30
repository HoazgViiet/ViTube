# ViTube — Checklist review và kiểm thử

Dùng khi sửa code; đánh dấu PASS / FAIL / NOT RUN, ghi môi trường, phiên bản commit, lệnh và bằng chứng. Không yêu cầu thử nội dung không được phép truy cập.

## Trước build
- [ ] Kiểm tra nhánh, git status, base SHA, phạm vi, không có sửa đổi ngoài nhiệm vụ.
- [ ] Không có khóa ký, mật khẩu, token, dữ liệu cá nhân, APK generated trong commit.
- [ ] Giữ license GPL và ghi công LibreTube; không đóng góp AI lên upstream.
- [ ] Kiểm tra Java, Android SDK 36, Gradle wrapper; đối chiếu cấu hình package/namespace.
- [ ] Kiểm tra XML resource, layout ID, locale, theme sáng/tối, tính tương thích.
- [ ] Xem diff, rà lỗi phụ thuộc và ảnh hưởng dữ liệu người dùng.

## Build/test tự động khi môi trường cho phép
- [ ] `gradlew.bat :app:assembleDebug` (Windows) hoặc `./gradlew :app:assembleDebug` (Linux).
- [ ] `gradlew.bat :app:testDebugUnitTest` khi phù hợp; nếu không có test hoặc chạy không được, nêu lý do.
- [ ] Kiểm tra APK không rỗng, checksum, build variant/debug, nguồn commit.
- [ ] Kiểm tra GitHub Actions khi dùng CI; lấy artifact của đúng run/commit.

## Smoke test Android (thiết bị hoặc emulator)
- [ ] Cài bản debug; mở app, logo, tên ViTube; không crash.
- [ ] Trang chủ, tìm kiếm, danh sách video, cài đặt, điều hướng.
- [ ] Theme sáng/tối, màu tương phản, cỡ chữ lớn, xoay màn hình.
- [ ] Phát một video hợp lệ, tạm dừng/seek, toàn màn hình, âm lượng.
- [ ] Kiểm tra livestream hợp lệ; ghi hành vi loading lỗi rõ ràng nếu có.
- [ ] Kiểm tra thư viện, lịch sử, đăng ký nếu dịch vụ tương ứng có thể truy cập.
- [ ] Mạng yếu, offline, phục hồi khi kết nối lại; không thay đổi xác thực/dữ liệu ngoài phạm vi.
- [ ] Không tuyên bố rằng mọi video/livestream đều hoạt động hoặc đảm bảo không quảng cáo nếu chưa được kiểm thử.

## Review và bàn giao
- [ ] Nhiệm vụ đạt tiêu chí đã giao, có commit và test thực tế; lỗi/giới hạn được ghi lại.
- [ ] Bản debug chỉ dùng thử nghiệm; không phát hành công khai khi chưa có phê duyệt, chữ ký release và review.
- [ ] Cập nhật nhật ký riêng, nêu trạng thái và người nhận. Điều phối viên duyệt bảng tiến độ.
