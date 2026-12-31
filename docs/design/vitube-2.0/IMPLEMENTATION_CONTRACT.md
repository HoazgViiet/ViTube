# VI-018 — Hợp đồng triển khai theo demo

## Những điều không được thay đổi
Android native, repo `HoazgViiet/ViTube`, nhánh tích hợp `ai/codex`; giữ package/chữ ký/dữ liệu và GPL, không merge master. Antigravity tạm dừng; Codex thực thi, ChatGPT review. Tài liệu ở đây làm rõ bản spec đã chốt, không giao thêm việc cho Antigravity và không chặn dự án vì nó hết hạn mức.

Thứ tự hiển thị đúng bản HTML cuối: trên `Trang chủ | Âm nhạc | Kênh đăng ký | Trực tiếp`, dưới `Trang chủ | Âm nhạc | Đăng ký | Thư viện`. Không lấy thứ tự từ tin nhắn/demo cũ. Bốn mục trên chia đều chiều ngang, gap4; không vuốt ngang danh mục chính. Music chỉ là ngữ cảnh của Music, không đổi trang Đăng ký thành Music vì nhạc vẫn đang chạy.

Video sát header chính, không thanh ĐANG XEM, không mũi tên/bánh răng ở hàng thừa, không nút Ra/Về màn hình điện thoại giả. Giữ bánh răng/PiP trên video. Nút Cài đặt toàn app hoạt động bật/tắt, trở về đúng trang/scroll/từ khóa/trạng thái phát.

Bỏ Donate, Trailers, Podcasts/Phát sóng, Gaming, bộ chọn quốc gia/cờ VN. Không có mục Sắp diễn ra hoặc hẹn lịch live. Thư viện bỏ Yêu thích và Sao lưu/khôi phục; giữ nút thích và dữ liệu cũ, giữ nhập/xuất đăng ký. Không EQ, crossfade, normalization, iOS hay PWA trong đợt này.

## Thông số đo từ HTML, không phải tùy ý vẽ lại
Mẫu max-width480 CSSpx, ảnh tham chiếu chính390x844, kiểm tra thêm360 và430. Nền gốc `#111113`, surface `#27272c`, nhấn `#ed5039`/`#ff6247`, chữ `#f5f5f5`, phụ `#a7a7af`; header min60, padding12/13; logo33; icon nét22, stroke1.8; nav icon24. Tab cao37, bo7, khe4; thẻ ảnh16:9 bo10, lề12. Đọc CSS thực tế của từng theme và từng màn hình, không áp một kích thước cho mọi view.

Chuyển sang dp/sp theo mật độ Android và font scale, không sao chép kích thước pixel vật lý của ảnh. Giữ tỷ lệ/nhịp cách/độ tương phản; hit target ít nhất48dp bằng vùng chạm hoặc padding phù hợp, không tạo chữ quá nhỏ. Hỗ trợ font lớn, safe area và xoay màn hình. Chỉ ẩn scrollbar chrome, không tắt thao tác cuộn và không ẩn SeekBar. Dùng logo VI-017 thật, không vẽ lại logo V mẫu. Không nhận thiết kế teal cũ là đúng mẫu đỏ-cam.

## Đường vào mã nguồn cần rà soát
Các tên dưới là điểm xuất phát, không là lệnh ghi đè toàn file. Kiểm tra lại cấu trúc và commit hiện tại trước khi chỉnh.

| Khu vực | Điểm vào hiện có / cần kiểm tra | Công việc |
|---|---|---|
| Home/Live/Music discovery | HomeFragment, HomeViewModel, TrendsFragment, TrendsViewModel, NewPipeMediaServiceRepository | Sửa nguồn và trạng thái, bố cục bốn khu vực đúng demo |
| Nhận diện/locale | ThemeHelper, LocaleHelper, LibreTubeApp, res/values*, resources VI-017 | Tích hợp tiếng Việt/logo, màu sắc và theme đúng, không mất lựa chọn |
| Player | PlayerFragment, PlayerHelper, OnlinePlayerService, AbstractPlayerService | Tái sử dụng player, thêm cử chỉ2x/audio selection; không tạo hai phiên phát |
| Search | SearchResultViewModel, repo search, resources tìm kiếm | Bộ lọc thực có nguồn hỗ trợ, UI Music/video riêng |
| Đăng ký/Library | DatabaseHelper, UserDataRepository, viewmodel/subscription hiện có, fragment_library | Dữ liệu cục bộ, resume/list/playlist, nhóm kênh; migration không xóa dữ liệu |
| Tải xuống | Download service/worker/repository và MediaStore/SAF hiện có | Tải thật, trạng thái thật, delete thật đúng URI; không giả phần trăm bằng timer |
| PiP | PlayerFragment/service và capability OS | Giữ vị trí/âm thanh, xin quyền khi cần, kiểm thử ngoài app; không phụ thuộc overlay permission nếu PiP chuẩn đủ |
| Cài đặt/thông báo | PreferenceKeys, XML preferences, NotificationHelper/worker | Persist, kênh thông báo, quyền runtime, giới hạn nền |

## Dữ liệu và tính năng phụ thuộc nguồn
- Không ép MUSIC làm Home duy nhất. Kiểm tra lỗi VN trên nguồn hiện dùng; có test empty/error/timeout/cancel. `list != null` không chứng minh có nội dung. Không tự fallback quốc gia khác.
- Không quảng cáo dữ liệu tìm kiếm là chart chính thức, ngày upload là ngày phát hành album, ngôn ngữ Việt là bằng chứng quốc gia. Nguồn nào không đủ metadata phải báo rõ giới hạn; không nói 100% video/live thuộc VN nếu không thể xác minh.
- Danh sách chất lượng, audio track và phụ đề từ metadata thật; không cố định144p–4K cho mọi video. Bỏ hậu tố lồng tiếng; ưu tiên VI có điều kiện rồi bản gốc. Lựa chọn không có thì vô hiệu/giải thích.
- Double tap mặc định10s, lưu bước tua; hold2x chỉ tạm thời, thả/cancel/blur/đổi trang khôi phục tốc độ cũ. Không dùng hold2x cho live. Không tranh sự kiện slider/PiP/khóa màn hình.
- DVR đọc timeline/seekable window thật, clamp start/live edge, nút Về trực tiếp. Không cố định300s của demo vào Android. Nếu nguồn không DVR, không fake tua. Giữ engine livestream đang hoạt động, không sửa cơ chế nguồn phát ngoài phạm vi không cần thiết.
- Tải nguồn hợp lệ vào Movies/ViTube hoặc Music/ViTube. Delete có xác nhận: chỉ xóa đúng tệp/URI người chọn; cập nhật DB khi OS xác nhận xóa. Từ chối quyền/hủy hộp thoại thì tệp còn và danh sách giữ đúng. Không hứa xóa khỏi backup/cloud hoặc xóa vật lý không thể khôi phục.
- Không cần Google login; đăng ký/like là local, không giả rằng đã tương tác tài khoản YouTube. Mic/notification/PiP/storage cần degrade rõ khi không được quyền. Không vượt truy cập hoặc tự trả phí/API key.

## Tích hợp an toàn
Review chọn lọc VI-008/009/017 từ ai/chatgpt và VI-013 từ ai/antigravity; giữ cả sửa của Codex phát sinh. Không cherry-pick cả nhánh để rồi ghi đè Home, locale hoặc player mới. Chỉ bỏ code cũ khi đã có regression test chứng minh phần thay thế. Ghi path đã thay và lý do trong log, checkpoint mỗi mốc. Không dừng ở APK compile; chỉ bàn giao bản nghiệm thu sau checklist thiết bị và so sánh hình.
