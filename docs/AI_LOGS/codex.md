# Nhật ký Codex

Nhánh mặc định: ai/codex. Chỉ Codex/chủ dự án cập nhật file này. Thêm checkpoint theo mẫu docs/AI_HANDOFF_TEMPLATE.md; cập nhật thời điểm và bằng chứng thực tế. Không công khai thông tin riêng tư.

## 31/12/2026 (GMT+7) — VI-003 (snapshot do ChatGPT tạo từ thông tin người dùng)
- AI phụ trách: Codex.
- Trạng thái: IN_PROGRESS (báo cáo người dùng, chưa xác minh local).
- Nguồn: người dùng cung cấp ảnh Codex nói không tìm thấy JDK/Android SDK và dự định cài JDK 17 trước SDK 36.
- Thư mục hiện tại do người dùng cung cấp: D:\ViTube-master; chưa rõ có Git hay chỉ là ZIP.
- Đã thực hiện: chưa có bằng chứng xác minh cài đặt thành công hoặc thay đổi code.
- Kiểm thử APK: NOT RUN / chưa xác minh.
- File/commit local: chưa xác minh.
- Bước tiếp theo: Codex tự ghi checkpoint thực tế khi hoàn tất phiên hiện tại. Không ghi đè thư mục đang build.
- Đồng bộ: snapshot khởi tạo trên GitHub; chưa có nhật ký trực tiếp từ Codex.

## 2026-12-31 00:46 (GMT+7) — VI-003 (kết quả build Windows)
- AI: Codex
- Trạng thái: REVIEW
- Nhánh / base SHA: ai/codex / 3d2cc87d0df93dbcefa052d11c20c6d70f5c9249
- Phạm vi file dự kiến: chỉ docs/AI_LOGS/codex.md; giữ nguyên D:\ViTube-master và APK.
- Mục tiêu / tiêu chí nghiệm thu: ghi lại kết quả build APK do người dùng vừa hoàn thành, kèm bằng chứng local có thể xác minh.
- Đã thực hiện: xác nhận repo D:\ViTube-codex là Git, đang ở ai/codex và working tree sạch trước khi sửa; đọc AGENTS.md, TASKS.md, PROJECT_STATUS.md, workflow, checklist và nhật ký ba AI. GitHub API xác nhận ai/codex đang ở base SHA nêu trên; đọc checkpoint mới nhất trên ai/chatgpt và ai/antigravity.
- File thay đổi: docs/AI_LOGS/codex.md
- Kiểm thử: PASS — kiểm tra tĩnh sự hiện diện/kích thước hai file APK: 21,464,915 byte mỗi file; SHA-256 trùng nhau (`B602FA9FEB49CE2047100DBE96BA1AB61FE487E8A1B6E4F0CF15576E3BEC6798`). Người dùng báo build vừa hoàn thành; không chạy lại Gradle trong phiên này. Unit test và smoke test Android: NOT RUN.
- Bằng chứng: APK debug đầu ra và bản `ViTube.apk` được thấy trong D:\ViTube-master; hash kiểm tra bằng `Get-FileHash -Algorithm SHA256`. Nguồn commit của APK chưa xác minh.
- Quyết định / giới hạn: không sao chép APK/JDK/SDK/cache/khóa ký/dữ liệu nhạy cảm vào repo; không cập nhật TASKS.md hoặc PROJECT_STATUS.md. Kết quả xác nhận artifact tồn tại và không rỗng, chưa chứng minh runtime.
- Blocker: `git fetch` local bị từ chối quyền ghi `.git/FETCH_HEAD`; dùng GitHub API chỉ đọc để đối chiếu remote ai/codex. Commit/push local cần quyền ghi Git metadata.
- Bước tiếp theo / người nhận bàn giao: Hoàng Việt/điều phối viên review kết quả và kiểm thử runtime theo VI-005 khi có thiết bị phù hợp.
- Đồng bộ: PUSHED — commit 3cc3d5b38 đã được đẩy thành công lên ai/codex.

## 2026-12-31 01:00 (GMT+7) — VI-010 (bắt đầu baseline ViTube 2.0)
- AI: Codex
- Trạng thái: IN_PROGRESS
- Nhánh / base SHA: nhật ký trên ai/codex / mã nguồn kiểm thử `d43e17e7b87b628ea0b0402690b903fc9ceba59b` (VI-008 + VI-009)
- Phạm vi file dự kiến: chỉ nhật ký `docs/AI_LOGS/codex.md`; mã nguồn chỉ đọc trong worktree kiểm thử `D:\ViTube-v2-test`; APK debug đầu ra sẽ lưu ngoài repo. Không sửa mã nguồn baseline.
- Mục tiêu / tiêu chí nghiệm thu: chạy `.\gradlew.bat :app:testDebugUnitTest :app:assembleDebug`, xác minh nguồn commit và SHA-256 APK; kiểm thử runtime nếu thiết bị sẵn có.
- Đã thực hiện: đọc phiếu Codex, roadmap, trạng thái, nhật ký AI; fetch origin; xác minh nhánh `ai/codex` sạch và baseline đúng SHA. Ghi nhận JDK/SDK chưa được tìm thấy qua PATH, biến môi trường và vị trí cài đặt mặc định; đang kiểm tra cấu hình/cài đặt còn lại.
- File thay đổi dự kiến: docs/AI_LOGS/codex.md (log); không sửa file mã nguồn.
- Kiểm thử: NOT RUN — chưa tạo worktree/chưa chạy Gradle.
- Bằng chứng: `origin/ai/chatgpt` tại `d43e17e7b87b628ea0b0402690b903fc9ceba59b`; `origin/master` tại `ce3dfc6e1` tại thời điểm fetch.
- Quyết định / giới hạn: làm VI-010 trước VI-011; không đổi nhánh hoặc thư mục `D:\ViTube-master`/Antigravity, không merge `master`.
- Blocker: chưa xác định được JDK 17 và Android SDK 36 trong môi trường process hiện tại.
- Bước tiếp theo / người nhận bàn giao: hoàn tất dò cấu hình Android sẵn có, tạo worktree riêng từ baseline đã xác nhận và chạy test/build; nếu toolchain thực sự không khả dụng, báo blocker kèm kết quả dò.
- Đồng bộ: LOCAL ONLY (checkpoint trước khi bắt đầu test).
