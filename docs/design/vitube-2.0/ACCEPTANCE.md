# VI-018 — Ma trận nghiệm thu Android

**Tất cả mục dưới đây hiện là NOT_RUN trên bản Android theo demo cuối.** 18 kiểm tra HTML trong BROWSER_QA.md không thay thế các kiểm thử này. Ghi PASS/FAIL/BLOCKED/NOT_RUN, commit, thiết bị/API, bước tái hiện và link bằng chứng cho từng ID. Không tự đánh dấu PASS chỉ vì có mã nguồn hoặc ảnh mẫu. Dữ liệu live chỉ được kiểm thử khi có nguồn thật, không dùng kênh trả phí/riêng tư để vượt quyền.

| ID | Mục | Điều kiện đạt |
|---|---|---|
| BASE-01 | Baseline | HEAD/branch/toolchain/local changes được ghi; build source đúng commit, không mất thay đổi |
| BASE-02 | Tích hợp | Logo/locale/Shorts/UI có review nguồn; không chép đè file mới; app ID/chữ ký không đổi |
| HOME-01 | Điều hướng | Bốn tab đúng thứ tự và chia đều; header/nav cố định hợp lý; Music không lẫn Đăng ký |
| HOME-02 | Nguồn thật VN | Home không hardcode Music; dữ liệu/nhãn nguồn chứng minh được; không fallback quốc gia ngầm |
| HOME-03 | State | Online/rỗng/lỗi/mạng chậm/mất mạng đều kết thúc loading, lỗi Việt + Retry; dữ liệu rỗng không thành công giả |
| HOME-04 | Vòng đời | Đổi tab nhanh, quay lại, xoay màn hình không nhận response cũ vào tab mới, không crash/callback view đã hủy |
| UI-01 | Hình | So sánh Home/Music/Đăng ký/Live/Library/Settings/player với ảnh ở cùng kích thước logic; dùng logo thật |
| UI-02 | Chi tiết | Không thanh ĐANG XEM; video sát header; không scrollbar trắng/xám; vẫn vuốt được; icon bánh răng không méo |
| UI-03 | Theme | Sáng/Tối/AMOLED, xoay và font lớn không chồng/cắt/che nút; vùng chạm dùng được |
| PLAYER-01 | Media | Phát/pause/tua/next/prev trên video thật, giữ vị trí đúng; next khác seek |
| PLAYER-02 | Double tap | Trái/phải đúng bước5/10/15/20/30/60s, mặc định10; clamp biên, chạm một lần không bị tua |
| PLAYER-03 | Hold2x | Đang1.25x giữ~450ms lên2x, thả về1.25x; cancel/đổi app/đổi video/khóa không mắc2x; không đổi tốc độ lưu |
| PLAYER-04 | Năng lực nguồn | Quality/subtitle chỉ mức thật có; đổi không reset vị trí; không 4K/phụ đề giả |
| PLAYER-05 | Bản âm thanh | Nhiều track mới có chọn; chỉ tên ngôn ngữ; VI ưu tiên có điều kiện, không cóVI thì bản gốc; đổi âm thanh thật |
| PLAYER-06 | Khóa/fullscreen | Không thao tác ngoài ý muốn, mở khóa được; xoay/fullscreen giữ trạng thái |
| MUSIC-01 | Nhận diện | Tab và player/search nhạc riêng; về Đăng ký/Library trả ViTube, nhạc còn mini player |
| MUSIC-02 | Nguồn | Bài mới/filter/sort/search lấy dữ liệu thật, ngày/biểu đồ không gán nhãn sai |
| MUSIC-03 | Phiên nghe | Audio/video giữ vị trí/queue; background, màn hình khóa, Bluetooth, audio focus hoạt động đúng nguồn/OS |
| MUSIC-04 | Queue/timer | Thêm/xóa/sắp xếp, random/repeat, sleep timer dừng đúng; không fake lyrics |
| SEARCH-01 | Cơ bản | Gợi ý/không dấu, loại nội dung, kết quả/page/empty/error, giữ query khi quay lại |
| SEARCH-02 | Nâng cao | Filter ngày/thời lượng/chất lượng/sort thật có hỗ trợ, không chỉ đổi nhãn |
| SEARCH-03 | Link/mic/history | Link hợp lệ mở đúng ID, lỗi link an toàn, mic quyền bị từ chối xử lý rõ; history tắt/xóa được |
| SUB-01 | Kênh | Đăng/hủy/nhóm/tìm/chuông riêng lưu cục bộ, cập nhật không mất dữ liệu |
| SUB-02 | Feed | Đã xem/chưa xem/live đúng metadata và trạng thái, không hiển thị Music page |
| SUB-03 | Import/export | JSON/CSV hợp lệ/không hợp lệ/duplicate; giới hạn kích thước; không mất danh sách cũ khi import lỗi |
| DL-01 | Tải thật | Media hợp lệ, định dạng/quality thật, bytes/progress/pause/resume/cancel/retry đúng, không timer giả |
| DL-02 | Lưu/Offline | Movies/ViTube và Music/ViTube qua API OS, mặc định tự lưu; offline phát file thật; Wi-Fi only |
| DL-03 | Xóa | Confirm rồi xóa đúng tệp thật; hủy/từ chối quyền/SD mất kết nối không báo thành công sai; file xóa ngoài được phản ánh |
| LIB-01 | Resume | Dừng vị trí, restart app, tiếp tục đúng; nhiều card nhỏ cuộn ngang, không cap4, See all2col |
| LIB-02 | Nội dung | History video/music, Watch later, playlist tạo/đổi tên/reorder/delete; thống kê không tăng khi pause |
| LIB-03 | Loại bỏ | Không Favorites và Backup/Restore ở Library; không xóa dữ liệu cũ hoặc bỏ import kênh |
| SETTINGS-01 | Điều hướng | Bánh răng lần2 trả đúng trang, scroll, query, media position; Back Android tương ứng |
| SETTINGS-02 | Persist | Cài đặt áp dụng thật và còn sau relaunch; setting không hỗ trợ phải giải thích/disabled |
| NOTICE-01 | Thông báo | Quyền notification, từng kênh/loại, tắt không gửi, bấm mở đúng nội dung; không hứa realtime nếu polling |
| PIP-01 | Nội bộ | Kéo/resize/ẩn mép/khôi phục video đúng; không hai player; X dừng đúng phiên |
| PIP-02 | Hệ thống | Home/chuyển app trên Android thật có PiP, quyền tắt không crash; OS resize/stash tùy khả năng; không launcher giả |
| LIVE-01 | Danh sách | Đang trực tiếp/filter kênh/thể loại thật; không Sắp diễn ra/hẹn lịch, không tự nhận quốc gia khi thiếu metadata |
| LIVE-02 | DVR | Có DVR: lùi rồi tới, clamp biên, live delay và Về trực tiếp; không DVR: tua disabled có lý do |
| LIVE-03 | Giữ ổn định | Nguồn live hiện tốt không bị regress; chat đọc chỉ khi nguồn hỗ trợ; PiP live tiếp tục cùng phiên |
| QA-01 | Kiểm thử | testDebugUnitTest, lintDebug, assembleDebug có log exit code; kiểm tra cài mới/cập nhật và thiết bị online |
| QA-02 | Phát hành thử | APK riêng không ghi đè bản ổn, source SHA/SHA256/cỡ file/signing identity; không commit APK hoặc khóa |
| QA-03 | Trung thực | Liệt kê còn BLOCKED/NOT_RUN; không DONE toàn bộ khi chưa kiểm thử; không dữ liệu/mock/phím demo trong APK |

## Mẫu bằng chứng mỗi mốc
- Commit nguồn và trạng thái worktree khi build.
- Tham chiếu màn hình HTML + ảnh Android tương ứng, chế độ/theme/kích thước logic.
- Trường hợp test và kết quả, API/thiết bị hoặc emulator online.
- Lệnh và exit code; log đã che token/định danh riêng tư.
- Media ID công khai dùng để đối chứng và thời điểm kiểm tra (nguồn có thể thay đổi).
- Hạn chế nguồn/OS và UI giải thích cho người dùng.
- Đường dẫn APK, checksum; chưa có thiết bị thì ghi NOT_RUN, không suy từ 11 tests baseline cũ.

Codex cập nhật trạng thái từng ID trong báo cáo riêng `docs/AI_LOGS/codex.md` hoặc tệp báo cáo theo mốc; không tự sửa tiêu chí để biến FAIL thành PASS. ChatGPT/chủ dự án nghiệm thu trước khi merge master.
