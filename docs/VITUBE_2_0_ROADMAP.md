# ViTube 2.0 — Advanced Roadmap

Ngày khởi động: 31/12/2026 (GMT+7). Chủ dự án: Hoàng Việt. Nền tảng: fork GPL LibreTube; giữ nhận diện ViTube riêng, không sao chép giao diện YouTube/Vanced. Mục tiêu là chức năng tương đương ở các luồng có thể hỗ trợ, không cam kết mọi dịch vụ/nội dung YouTube.

## Nguyên tắc sản phẩm
- Sử dụng ngay bằng dữ liệu cục bộ, **không bắt buộc tài khoản Google hay tài khoản khác**. Không thêm tích hợp Google; giữ khả năng đọc dữ liệu cũ và đồng bộ tùy chọn có sẵn nếu người dùng đã chọn. Không tự đổi hoặc xóa dữ liệu tài khoản cũ.
- Không yêu cầu thuê máy chủ riêng hoặc API trả phí cho trải nghiệm cục bộ; các chức năng xem video và dịch vụ tùy chọn vẫn cần mạng/nguồn hợp lệ.
- Tiếng Việt mặc định, khả năng đổi ngôn ngữ; không ép dịch nội dung do người dùng/máy chủ cung cấp.
- Hạn chế quyền Android, giữ package ID, signing và dữ liệu khi cập nhật. Giữ GPL và ghi công LibreTube.
- Mỗi thay đổi chỉ có một AI giữ quyền sửa; không đào tạo ba AI bằng cách ghi token, khóa ký hay log thô lên GitHub.

## Tiến độ & phạm vi
| Ưu tiên | Hạng mục | Tình hình | Nhiệm vụ |
|---|---|---|---|
| P0 | Cài đặt không chồng chữ, tiếng Việt | Mã sửa đã có, chờ xác nhận runtime | VI-008, VI-010 |
| P0 | Lọc Shorts ở khám phá | Mã công tắc đã có; mặc định tắt; chưa test Android | VI-009, VI-010 |
| P0 | Build + smoke test | APK cũ đã tồn tại; bản mới chưa build | VI-010 |
| P0 | Livestream bị xoay vô hạn | Báo lỗi người dùng; cần chẩn đoán có log | VI-011 |
| P1 | Playback | Nhiều tính năng sẵn: PiP, nền, audio, gesture, chất lượng Wi-Fi/4G, phụ đề, 4K theo nguồn, SponsorBlock, dislike; cần nghiệm thu, không viết lại | VI-012 |
| P1 | UI riêng & dễ dùng | Review rồi thay đổi theo từng màn hình | VI-004, VI-013 |
| P1 | Local-first | Repository cục bộ mặc định có sẵn; cần kiểm thử lưu và import/export | VI-014 |
| P2 | Ẩn Shorts các khu vực còn lại, tùy chỉnh | Đề xuất sau test VI-009 | VI-015 |
| P1 | Logo chính thức do chủ dự án gửi | Tài nguyên launcher/splash đã commit, chờ build | VI-017 |
| Release | Tích hợp & APK | Chỉ làm khi đủ bằng chứng/duyệt | VI-016 |

## Bản baseline và giao việc
- Baseline mã nguồn cho vòng kiểm thử đầu: [d43e17e7](https://github.com/HoazgViiet/ViTube/commit/d43e17e7b87b628ea0b0402690b903fc9ceba59b) trên `ai/chatgpt`, gồm VI-008 và VI-009. Nhánh master giữ tài liệu điều phối; bản code chưa merge.
- Bản bổ sung logo VI-017: [0196e3cf](https://github.com/HoazgViiet/ViTube/commit/0196e3cf9fe7755f865442268a598f9b0977649a) trên nhánh ai/chatgpt; không đổi baseline VI-010 đang kiểm thử giữa chừng, lần build sau nhận VI-017. Giữ palette teal của giao diện trừ khi chủ dự án yêu cầu thay.
- [Phiếu Codex](AI_ASSIGNMENTS/CODEX.md): VI-010 → VI-011 → VI-012; VI-014 sau baseline.
- [Phiếu Antigravity](AI_ASSIGNMENTS/ANTIGRAVITY.md): VI-004 đọc/review → VI-013 triển khai UI.
- [Bảng nhiệm vụ](../TASKS.md) và [Trung tâm tiến độ](../PROJECT_STATUS.md) là nguồn chung; từng AI ghi nhật ký riêng và pull/fetch an toàn. Không tự merge master hay branch của nhau.

## Tiêu chí release
1. Build: `gradlew :app:testDebugUnitTest :app:assembleDebug` thành công; có SHA mã nguồn, SHA-256 APK, không công khai signing key.
2. Cài mới và cập nhật không mất dữ liệu; không đăng nhập vẫn vào được Trang chủ, xem nội dung và lưu dữ liệu cục bộ.
3. Cài đặt không chồng hình: sáng/tối, cuộn nhanh, đổi submenu, quay lại từ video, font lớn. Tiếng Việt đúng, có thể đổi lại ngôn ngữ.
4. Shorts toggle kiểm thử bật/tắt với video thường, livestream, item không rõ kiểu; kiểm thử search paging; không chặn link trực tiếp, không mất dữ liệu lưu.
5. Livestream: ghi kết quả ít nhất 3 nguồn live công khai có thể phát, ít nhất 3 video thường; lỗi mạng/nguồn hiển thị rõ và không spinner vô hạn. Không hứa phát mọi live.
6. Kiểm thử phát nền, PiP, âm thanh, gesture, chất lượng, tải nội dung được phép, khôi phục dữ liệu. Phân biệt PASS/FAIL/NOT RUN và nêu Android/thiết bị.
7. Hoàng Việt duyệt báo cáo, merge và phát hành. Nếu thiếu runtime test: chỉ gọi bản thử nghiệm, không gắn nhãn stable hay 2.0 chính thức.
