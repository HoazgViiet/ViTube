# Phiếu giao việc — Codex

Được chủ dự án giao ngày 31/12/2026, trạng thái TODO cho đến khi Codex ghi checkpoint. Nhánh sở hữu: `ai/codex`. Repo duy nhất: `HoazgViiet/ViTube`. Đọc AGENTS.md, TASKS.md, PROJECT_STATUS.md và [Roadmap](../VITUBE_2_0_ROADMAP.md) từ origin/master; không ghi vào nhánh khác.

## VI-010 (P0) — Build + xác minh baseline trước khi sửa
- Base chính xác: [d43e17e7b87b628ea0b0402690b903fc9ceba59b](https://github.com/HoazgViiet/ViTube/commit/d43e17e7b87b628ea0b0402690b903fc9ceba59b), chứa VI-008 và VI-009; `git fetch origin`, kiểm tra Git status, xác minh SHA; nếu worktree còn thay đổi đừng reset hoặc ghi đè. Tạo **worktree kiểm thử riêng** từ SHA; có thể dùng thư mục D:\ViTube-v2-test nếu chưa tồn tại, không đổi nhánh D:\ViTube-master hoặc D:\ViTube-antigravity.
- Tái sử dụng JDK 17, SDK 36, Gradle cache đã cài. Nếu fetch bị từ chối quyền Git metadata, xin quyền thao tác cụ thể hoặc báo blocker, không ghi đè thư mục.
- Chạy `.\gradlew.bat :app:testDebugUnitTest :app:assembleDebug`; kiểm thử DiscoveryFilterTest; lưu APK debug bên ngoài repo với tên `ViTube-2.0-test.apk` và SHA-256. Không commit APK/keystore.
- Nếu có Android emulator/điện thoại, test VI-008/VI-009 theo roadmap. Nếu không có thiết bị, giao APK cho chủ dự án và ghi NOT RUN. Nếu có lỗi nguồn baseline, lưu log rút gọn và báo ChatGPT; không tự sửa file ChatGPT đang sở hữu.
- Ghi checkpoint nhật ký riêng (bao gồm commit nguồn và SHA artifact), push commit nhật ký lên nhánh riêng khi quyền cho phép.

## VI-011 (P0) — Livestream
Chỉ bắt đầu sau khi baseline build, hoặc ghi rõ blocker. Tạo nhánh nhiệm vụ/worktree từ baseline đã xác nhận, không thay đổi master.
- Phạm vi logic: `api/NewPipeMediaServiceRepository.kt`, các source/stream & player Kotlin, `services/OnlinePlayerService.kt`, player viewmodel/options, test liên quan. Không chạm UI layout, locale, DiscoveryFilter, DatabaseHelper, GeneralSettings, strings (nếu cần chuỗi mới thì báo điều phối).
- Dùng livestream công khai mà thiết bị có thể phát, ghi logcat đã che thông tin cá nhân. Phân biệt extraction/network/manifest/decoder và buffering.
- Thực hiện biện pháp theo nguyên nhân chứng minh được: lỗi rõ, timeout/retry hữu hạn có hủy, giữ luồng video thường, fallback chất lượng/format nếu có nguồn tương thích. Không thêm server trả phí, không làm giả khả năng chạy mọi live.
- Kiểm thử 3 live + 3 video thường, mất mạng rồi kết nối lại; kết quả và giới hạn; báo REVIEW, không tự merge.

## VI-012, VI-014
- VI-012 sau VI-011: kiểm thử trước khi bổ sung PiP, phát nền, gesture, 4K theo decoder/nguồn, chất lượng mạng, audio-only, tua, lặp, phụ đề, SponsorBlock; chỉ sửa lỗi có bằng chứng. Không viết lại các tính năng đã có.
- VI-014: không Google, cài mới và update giữ data; kiểm thử đăng ký kênh, lịch sử, playlist, import/export file. Không ép tạo account, không đổi dữ liệu cũ.
- Bàn giao: nhật ký `docs/AI_LOGS/codex.md`, commit cụ thể, diff stat, test PASS/FAIL/NOT RUN, tên APK/hash (không public APK/debug key). Hoàng Việt duyệt tích hợp.

## Bổ sung VI-017 — logo do chủ dự án chọn
- Commit logo mới: [0196e3cf9fe7755f865442268a598f9b0977649a](https://github.com/HoazgViiet/ViTube/commit/0196e3cf9fe7755f865442268a598f9b0977649a) chứa VI-008/009/017; không dừng build baseline cũ nếu đã bắt đầu. Sau VI-010, fetch và dùng bổ sung này ở lần build kế tiếp; nếu có thay đổi riêng đang chạy, không ghi đè, báo diff cho điều phối viên.
- Kiểm thử icon mặc định ở launcher (tròn/bo góc), themed icon, splash và header Welcome/About; bản debug cũng phải có logo đỏ-cam mới. Nếu đang dùng icon thay thế cũ, chọn icon mặc định để kiểm tra. Không thay package ID, signing hay palette toàn giao diện.
