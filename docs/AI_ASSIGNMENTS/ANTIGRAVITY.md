# Phiếu giao việc — Antigravity

Được chủ dự án giao ngày 31/12/2026, trạng thái TODO cho đến khi Antigravity ghi checkpoint. Nhánh sở hữu: `ai/antigravity`. Repo duy nhất: `HoazgViiet/ViTube`. Đọc AGENTS.md, TASKS.md, PROJECT_STATUS.md và [Roadmap](../VITUBE_2_0_ROADMAP.md) từ origin/master; không sửa nhánh của AI khác.

## VI-004 (P0, bắt đầu bằng review chỉ đọc)
- Baseline giao diện cần review: [d43e17e7b87b628ea0b0402690b903fc9ceba59b](https://github.com/HoazgViiet/ViTube/commit/d43e17e7b87b628ea0b0402690b903fc9ceba59b), gồm bản sửa VI-008 và công tắc Shorts VI-009. Fetch origin và kiểm tra worktree sạch; nếu cần tạo worktree riêng từ SHA. Không reset --hard hay ghi đè thư mục Codex.
- Kiểm tra màn hình Home, Cài đặt (chồng hình trong ảnh người dùng, sáng/tối), tìm kiếm, thư viện, màn hình player và trạng thái lỗi. Nếu không có emulator/APK, review tĩnh và ghi giới hạn.
- Review accessibility: tương phản, font lớn, vùng chạm, TalkBack, màn hình nhỏ, padding/insets; rà chữ sót English ngoài nội dung do nguồn cung cấp. Ghi bảng lỗi, mức P0/P1/P2, file/line, đề xuất nhỏ. Không thay mã trước khi ghi rõ phạm vi dự kiến.
- Không tự nhận đã chạy thiết bị. Ghép kết quả Codex VI-010 khi nhận handoff.

## VI-013 (P1) — Nâng cấp UI riêng ViTube
- Sau VI-004 và baseline build OK: ưu tiên Home/discovery, danh sách video, thư viện; sau đó mới chỉnh giao diện trình phát khi Codex bàn giao. Giữ màu teal và bản sắc riêng; không sao chép giao diện proprietary, không thêm login Google.
- Phạm vi đầu tiên: `app/src/main/res/layout/fragment_home.xml`, `fragment_library.xml`, `video_row.xml`, `video_tag_row.xml` (các file ảnh hưởng cần đăng ký scope trước), drawable mới chuyên biệt. Đọc tên file thực tế trước khi sửa; giữ resource ID và ViewBinding; không chạm player Kotlin/service, schema DB, locale, BasePreferenceFragment, activity_settings.xml, general_settings.xml, strings.xml hoặc palette toàn app mà chưa xin bàn giao.
- Đề xuất chuỗi tiếng Việt còn thiếu bằng danh sách key/text cho ChatGPT thay vì cùng sửa strings. Với màn chồng hình sau bản sửa VI-008, cung cấp bằng chứng và hướng xử lý để ChatGPT/Codex điều phối.
- Kiểm tra render sáng/tối, text scale lớn, landscape, navigation, cuộn và quay lại từ video; kèm ảnh nếu có. Tránh animation gây giật, chữ đè nhau và thêm copy không cần thiết.
- Nhật ký riêng `docs/AI_LOGS/antigravity.md`: ghi base, scope, file, test thật, screenshot/link nếu có, blocker, trạng thái REVIEW. Push nhánh riêng được giao; không merge master.

## Bổ sung VI-017 — logo do chủ dự án chọn
- Logo đỏ-cam nền tối ở commit [0196e3cf9fe7755f865442268a598f9b0977649a](https://github.com/HoazgViiet/ViTube/commit/0196e3cf9fe7755f865442268a598f9b0977649a); giữ icon nguồn/hình dạng/màu, không tự vẽ lại hay sửa drawable, mipmap và SplashScreenTheme do ChatGPT sở hữu. Giữ palette teal UI hiện hành cho tới khi có yêu cầu đổi màu rộng hơn. Khi có APK logo mới, review icon/splash; không đổi code player hoặc ghi đè baseline đang build.
