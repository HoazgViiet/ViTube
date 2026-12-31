# Kết quả kiểm tra bản tham chiếu HTML — 31/12/2026

Nguồn: bản chuẩn SHA-256 `22293dd2294498ecdcdf0b71dd7ec1fdd0da84a2d3c37cbad177b86a12440d36`.
Node syntax check PASS. Giải nén/checksum PASS. Chromium 144.0.7559.96, Playwright `set_content`, viewport chính390x844, thêm360x844 và430x844. 18 assertion PASS, 16 ảnh được chụp, không có pageerror trong các thao tác đã thử. Đã xem trực quan bảng12 màn hình chính. Chưa kiểm thử Android hoặc toàn bộ tính năng HTML.

18 assertion: thứ tự tab; Music context; Đăng ký tách Music; mở Settings; bấm lần2 về Đăng ký; không thanh ĐANG XEM; video sát header; vị trí/slider đồng nhất; doubletap phải+10s; hold2x; thả về1.25x; không menu màn hình điện thoại; DVR tua tới sau lùi; Về trực tiếp; không tràn ngang360; tab bằng nhau360; không tràn ngang430; tab bằng nhau430.

Giới hạn: một số trang/ảnh dùng fixture state để chụp, không chứng minh end-to-end nghiệp vụ. Kéo bằng hai ngón/PiP hệ thống, hiệu năng điện thoại, mic, nguồn YouTube, media thật, filesystem, xóa tệp, localStorage lưu bền và dịch vụ nền NOT_RUN. Điều hướng file trong môi trường bị chặn nên đọc nội dung HTML trực tiếp vào Chromium; không đưa storage shim vào test. Tái lập bằng `scripts/check-vitube-demo.py`, kết quả chi tiết ở `generated/browser-checks.json`. Các assertion HTML không được dùng để đánh dấu ma trận Android PASS.
