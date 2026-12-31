# VI-018 — Đợt sửa 2: nhận diện và Cài đặt

AI: ChatGPT. Nhánh ai/codex. Tiếp nối 000e185f2b1dc5f322e6c7067fd74cf1fa4dfce2.

- Sửa bảng màu Theme.ViTube sáng/tối từ xanh sang đỏ-cam, nền tối #111113. Bản sáng dùng màu nhấn đậm hơn để giữ tương phản chữ trắng. Không ép lại theme khác do người dùng đã chọn.
- Gear vector đối xứng 24dp; nút Cài đặt hiện trực tiếp trên toolbar. Gear trong Settings đóng Activity thay vì khởi chạy MainActivity mới. Giữ back stack trước đó.
- Bảo vệ onNewIntent của SettingsActivity khi Intent không có data URI.
- Bỏ Donate khỏi menu chính và trang Giới thiệu; giữ giấy phép, ghi công và các liên kết còn lại. Constant nguồn cũ chưa xóa để không gây lỗi tham chiếu từ phần khác chưa rà soát.
- Không thêm chuông giả, không đổi engine/player, package ID, DB, APK signing hoặc nguồn media.

Kiểm tra tại lượt sửa: 6 file XML đã parse và 4 assertion tham chiếu Donate trong các file đã sửa. Đây không phải AAPT/lint/UI runtime. Kotlin, unit test, lint, build và Android runtime: NOT_RUN.

Trạng thái REVIEW. Việc còn lại: điều hướng 4 mục, tách Music/Live, header/logo/chuông hoàn chỉnh, đối chiếu ảnh, nguồn Việt Nam thật, tải/xóa MediaStore và nghiệm thu player. Codex phải build/test theo từng commit, không gọi bản này là ViTube 2.0 hoàn chỉnh.
