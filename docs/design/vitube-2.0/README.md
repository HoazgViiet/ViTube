# Mẫu giao diện ViTube 2.0 đã duyệt

## Nguồn và cách mở
Bản upload gốc `ViTube_2.0_demo_final.html` có SHA-256 `01bd17d3660be49670c514f5f48a1ebe58dde5b72d3ca79dc06ceec2d27c9710`. Rà cuối phát hiện còn một mục `Ra màn hình điện thoại (demo)` trong menu video; đã bỏ đúng mục này theo yêu cầu chủ dự án. Không sửa lại thiết kế khác. Bản chuẩn sau dọn có 103193 byte, SHA-256 `22293dd2294498ecdcdf0b71dd7ec1fdd0da84a2d3c37cbad177b86a12440d36`.

HTML được lưu không mất dữ liệu dưới dạng gzip/base64 trong `source/`. Manifest kiểm tra từng phần và cả HTML. Lệnh Node built-in sau dựng lại đúng HTML vào thư mục này; không cần mạng, npm install hoặc API key:

```powershell
node scripts/prepare-vitube-demo.cjs
node scripts/prepare-vitube-demo.cjs --check
```

Script không ghi đè HTML có hash khác; giữ file đó để đối chiếu trước khi thay. File dựng lại được gitignore để tránh sửa nhầm bản đã khóa. Không chỉnh payload/hash chỉ để làm test qua. Khi chủ dự án duyệt thiết kế mới phải có phiên bản và nhật ký riêng.

## Ảnh và kiểm tra có thể tái lập
Mở HTML bằng Chrome/Edge hoặc dùng script Playwright. Môi trường đã chạy kiểm tra: Node 22, Python/Playwright, Chromium 144.0.7559.96. Với Playwright và Chromium có sẵn:

```powershell
python scripts/check-vitube-demo.py --browser "C:\Program Files\Google\Chrome\Application\chrome.exe"
```

Hoặc `python scripts/check-vitube-demo.py` để dùng Chromium của Playwright. Nếu chưa có Playwright, chuẩn bị môi trường ảo riêng theo chính sách workspace, không tự cài hệ thống hoặc tải lại Android toolchain. Phụ thuộc kiểm tra thiết kế không phải phụ thuộc của APK.

Script dùng `page.set_content` để tránh giới hạn điều hướng file của môi trường, tạo `generated/*.png` và `generated/browser-checks.json`. Không có giả lập localStorage được tiêm vào; khả năng lưu bền trên origin thật chưa kiểm thử. Các fixture dữ liệu chỉ phục vụ chụp ảnh HTML, tuyệt đối không đưa vào source Android production.

Danh mục ảnh: 01 Home; 02 Music; 03 Kênh đăng ký; 04 Live; 05 Thư viện có 7 mục lịch sử mẫu; 06 Cài đặt; 07 Video sát header; 08 giữ2x; 09 menu trình phát; 10 bản âm thanh; 11 trình phát Music; 12 PiP nội bộ; 13 tải xuống; 14 live player; Home ở 360px và430px. Các ảnh đầy đủ cũng có trong gói ZIP bàn giao của cuộc trò chuyện. Không bắt buộc commit ảnh Android hoặc log nhạy cảm; chỉ đưa bằng chứng đã kiểm tra không chứa dữ liệu riêng tư.

## Ranh giới mẫu/ứng dụng
- Mẫu là chuẩn bố cục, khoảng cách, nhóm chức năng và hành vi đã duyệt; không phải nguồn video, API, thuật toán đề xuất hay tài nguyên để phát hành.
- Thumbnail vẽ, tên mẫu, lượt xem, bình luận, đồng hồ nhạc, tiến độ tải, nhắc sau10s, nguồn ngôn ngữ và cửa sổ DVR5phút là mô phỏng. Tất cả phải thay bằng dữ liệu/trạng thái thật.
- Logo V vuông trong HTML chỉ là placeholder: dùng logo chủ dự án ở VI-017 trong `ai/chatgpt`. Đây là ngoại lệ có chủ đích, không lấy logo mẫu làm logo phát hành.
- Không đưa footer “Bản demo giao diện”, nút thử nghiệm, màn hình điện thoại giả hay đoạn gọi toast giả thành chức năng APK. PiP hệ thống là API Android, không vẽ launcher lên app.
- Xóa tệp trên Android, âm thanh/phụ đề thật, phát nền, PiP hệ thống, nguồn VN và thông báo nền đều cần kiểm thử riêng. Không suy ra đã hoạt động từ ảnh hoặc test JS.

## Thứ tự ưu tiên khi có khác biệt
Quyết định mới được chủ dự án duyệt > `IMPLEMENTATION_CONTRACT.md` (làm rõ thay đổi cuối) + `VITUBE_2_0_APPROVED_SPEC.md` > HTML đã khóa > mã nguồn/nhật ký cũ. Không tự chọn thêm tính năng từ các demo cũ. Hướng dẫn thi hành của chủ dự án cao hơn mô phỏng tiện ích trong HTML. Nếu có xung đột chưa giải quyết, ghi rõ hai nguồn và hỏi đúng một quyết định cần thiết; không tự thiết kế lại.
