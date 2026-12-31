# VI-018 — Sửa tuần tự sau nghiệm thu APK thử nghiệm

AI: ChatGPT. Nhánh được chủ dự án giao: ai/codex. Base: 38434c714dfb25fb08546bc80b67f1e3af94bbac. Tiếp nối checkpoint trong chatgpt.md; không sửa nhật ký Codex, master, dữ liệu hoặc chữ ký ứng dụng.

## Đợt 1 — Luồng tải nội dung
- Tách Job tải theo từng category; Music/Live không hủy chéo nhau.
- Chỉ tải khi view RESUMED, bỏ lần gọi trùng ở onViewCreated, tái dùng cache và yêu cầu đang chạy.
- Cập nhật map LiveData đồng bộ trên Main để không làm mất kết quả category khác do postValue gộp cập nhật.
- Lưu vị trí cuộn riêng cho từng category; thu hồi binding và TabLayoutMediator theo vòng đời view.
- Phân biệt timeout của chính request với timeout/hủy từ caller; không công bố kết quả của request đã hủy.
- Thêm test cho parent timeout, nullable payload và lỗi parsing. Giữ test content/empty/network/cancellation trước đó.
- Không thay nguồn kiosk, không thêm dữ liệu giả, không tuyên bố lỗi nguồn VN đã được giải quyết.

Kiểm tra đã làm: đọc và review nguồn; 4 assertion văn bản trên bản sửa. Kotlin compilation, unit test, lint, APK và runtime: NOT_RUN (môi trường hiện tại không có Android SDK/Gradle/Kotlin compiler). Những test thêm vào chưa được gọi là PASS. Cần Codex chạy test/build tại máy phát triển và đọc logcat nguồn thật.

Trạng thái: REVIEW — mã nguồn đã sửa, chưa nghiệm thu Android. Bước kế: sửa nhận diện/menu/điều hướng theo demo bằng commit riêng; sau đó kiểm tra nguồn thực trên thiết bị trước khi coi P0 đạt.
