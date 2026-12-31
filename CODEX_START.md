# BẮT ĐẦU TẠI ĐÂY — ViTube 2.0 theo demo đã chốt

Nhiệm vụ VI-018. Chủ dự án đã duyệt triển khai Android trên `ai/codex`. Tài liệu này là bàn giao để Codex thực thi trong phiên làm việc của chủ dự án, không phải thông báo Codex đã chạy. Không merge `master`.

> Cập nhật sau review APK: đọc [các cổng sửa và nghiệm thu từng phần](docs/VI_018_REPAIR_GATES.md) trước khi tiếp tục. Đã có ba commit sửa source 000e185f, 9ae332c, c9c7a12; không áp lại patch cũ. Chạy `python scripts/check_vi018_repairs.py` rồi unit/lint/build và kiểm thử thiết bị. Giao diện và nguồn media toàn dự án chưa được nghiệm thu.

## Trước khi viết mã
1. Đọc `AGENTS.md`; kiểm tra `git status`, nhánh, HEAD, thay đổi chưa commit và nhật ký. Bảo toàn mọi công việc local, không `reset --hard`, `clean` hay force-push. Fetch và cập nhật fast-forward chỉ khi an toàn. Nếu có xung đột hoặc đồng thời có người sửa cùng file, dừng phần đó và báo rõ.
2. Đọc [đặc tả đã duyệt](docs/VITUBE_2_0_APPROVED_SPEC.md), [quy tắc triển khai](docs/design/vitube-2.0/IMPLEMENTATION_CONTRACT.md), [nghiệm thu Android](docs/design/vitube-2.0/ACCEPTANCE.md).
3. Dựng nguyên vẹn bản HTML tham chiếu bằng lệnh sau, không tải dữ liệu ngoài:

```powershell
node scripts/prepare-vitube-demo.cjs
```

HTML nằm tại `docs/design/vitube-2.0/ViTube_2.0_demo_final.html`. SHA-256 phải là `22293dd2294498ecdcdf0b71dd7ec1fdd0da84a2d3c37cbad177b86a12440d36`. **Đây là chính bản đã duyệt được nén không mất dữ liệu, không phải một bản thiết kế mới.** Chỉ bỏ thêm một mục menu giả lập màn hình điện thoại còn sót, theo yêu cầu đã nêu của chủ dự án.
4. Mở HTML trong trình duyệt, xem trang và thao tác thực. Không chỉ đọc đặc tả chữ rồi tự thiết kế. Có thể chạy `python scripts/check-vitube-demo.py --browser <duong-dan-Chrome>` để tạo 16 ảnh tham chiếu và kiểm tra giao diện mô phỏng. Chi tiết môi trường ở [README](docs/design/vitube-2.0/README.md). Thiếu trình duyệt thì báo thiếu đối chiếu hình, không đánh dấu UI đạt.
5. Ghi checkpoint của Codex: base SHA, phạm vi file, mốc đang làm, lệnh test và kết quả. Đọc các file thật trước khi sửa; tận dụng Kotlin/XML và dịch vụ phát có sẵn. Không đóng gói HTML vào WebView thay ứng dụng native.

## Thứ tự thực thi
- **M0 — Baseline & tích hợp:** đối chiếu các nhánh; tích hợp chọn lọc Việt hóa/Shorts/logo từ `ai/chatgpt`, review XML từ `ai/antigravity`. Antigravity đang tạm dừng; không chờ nó thực thi, Codex tiếp quản phần còn lại, ChatGPT review. Không merge toàn nhánh mù quáng. Build baseline, ghi lỗi hiện có.
- **M1 — P0 nguồn dữ liệu:** tách Home khỏi việc ép MUSIC/VN; kiểm tra nguồn thật cho Home, Music, Live; không đổi quốc gia ngầm, không gán kết quả tìm kiếm thành bảng xếp hạng chính thức. Phân biệt Loading/Content/Empty/Error; timeout, retry, hủy đúng vòng đời; không gộp lỗi thành danh sách rỗng. Có test lỗi mạng và kết quả rỗng.
- **M2 — Giao diện và trình phát:** làm đúng màn hình đã duyệt, loại bỏ mục thừa; audio-track, tua đôi, giữ2x, DVR và PiP dùng khả năng thật. Không thay engine phát livestream đã hoạt động; sửa điều khiển/live edge theo khả năng nguồn.
- **M3 — Chín nhóm chức năng:** Music, tìm kiếm, đăng ký, tải xuống, thư viện, cài đặt, thông báo và Live theo bảng nghiệm thu. Không tự mở rộng EQ/crossfade/iOS/PWA. Các mục nguồn chưa hỗ trợ ghi BLOCKED, không làm giả.
- **M4 — QA và bàn giao:** chạy unit/lint/build, kiểm thử thiết bị online, chụp ảnh Android để so với HTML cùng kích thước logic; cài mới và nâng cấp không mất dữ liệu. Báo source SHA, APK SHA-256, đường dẫn, test đã chạy/chưa chạy và lỗi còn lại. Chỉ dùng DONE khi tiêu chí được chứng minh.

Tiếp tục mốc tiếp theo sau khi kiểm tra mốc hiện tại đạt, không dừng ở viết kế hoạch. Khi bị chặn, ghi chính xác blocker, bảo toàn thay đổi và hoàn thành các phần độc lập an toàn; không hứa làm nền sau khi phiên dừng. Không báo hoàn thiện chỉ vì Gradle báo thành công.
