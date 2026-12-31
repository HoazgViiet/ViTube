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

## 2026-12-31 01:04 (GMT+7) — VI-010 (kết quả baseline)
- AI: Codex
- Trạng thái: BLOCKED
- Nhánh / base SHA: worktree `ai/vi-010-baseline` / `d43e17e7b87b628ea0b0402690b903fc9ceba59b`; nhật ký cập nhật trên `ai/codex`.
- Phạm vi file: chỉ docs/AI_LOGS/codex.md. Worktree test riêng tại D:\ViTube-v2-test; không sửa mã nguồn.
- Đã thực hiện: xác minh worktree sạch và đúng SHA; thử đúng lệnh test/build theo phiếu.
- Kiểm thử: `.\gradlew.bat :app:testDebugUnitTest :app:assembleDebug` — FAIL trước khi Gradle khởi chạy: `JAVA_HOME is not set and no 'java' command could be found in your PATH.` Do đó JUnit/assemble không chạy, không tạo APK mới; smoke test Android NOT RUN.
- Bằng chứng: fetch xác nhận `origin/ai/chatgpt` ở baseline d43e17e7; dò PATH, biến môi trường, vị trí JDK/SDK chuẩn, profile người dùng, D:\Program Files và cây D:\ViTube-master không tìm thấy `java.exe`, `adb.exe` hoặc SDK 36/local SDK config.
- Quyết định / giới hạn: không cài thêm phần mềm vì phiếu yêu cầu tái sử dụng môi trường; giữ nguyên D:\ViTube-master, APK cũ và nhánh Antigravity. Không merge master.
- Blocker: toolchain Android/JDK 17 không khả dụng trong shell phiên này.
- Bước tiếp theo / người nhận bàn giao: cung cấp/khôi phục đường dẫn JDK 17 và SDK 36 sẵn có, sau đó chạy lại cả unit test và assemble từ SHA baseline.
- Đồng bộ: PUSHED — commit b72a59713 đã được đẩy lên ai/codex.

## 2026-12-31 01:04 (GMT+7) — VI-011 (triage tĩnh sau blocker baseline)
- AI: Codex
- Trạng thái: IN_PROGRESS (nguyên nhân runtime chưa xác minh)
- Nhánh / base SHA: worktree `ai/vi-010-baseline` / `d43e17e7b87b628ea0b0402690b903fc9ceba59b`.
- Phạm vi: đọc luồng `OnlinePlayerService.kt`, `NewPipeMediaServiceRepository.kt`, `PlayerViewModel.kt`; chỉ đọc callback buffering/error trong `PlayerFragment.kt`, không sửa file UI.
- Đã thực hiện: đọc cách map HLS/DASH và StreamType, lựa chọn DASH/HLS, xử lý lỗi lấy stream và callback buffering.
- Quan sát tĩnh: `getStreams()` chuyển HLS/DASH và loại stream từ response; service dùng DASH khi nhánh video phù hợp, HLS là fallback. PlayerFragment có buffering timeout 10 phút rồi pause. Đây chỉ là đường đi/hypothesis để điều tra, chưa chứng minh liên quan lỗi live xoay vô hạn.
- Kiểm thử: NOT RUN — không có JDK/SDK/thiết bị để tái hiện hoặc lấy logcat.
- File thay đổi: chỉ docs/AI_LOGS/codex.md; mã nguồn không đổi.
- Blocker / bước tiếp theo: cần baseline APK chạy được, thiết bị/emulator và logcat đã che định danh cho một live lỗi cùng một video thường đối chứng; sau đó phân loại extraction/network/manifest/decoder trước khi sửa.
- Đồng bộ: PUSHED — nội dung VI-011 đã được đẩy cùng commit b72a59713 trên ai/codex.

## 2026-12-31 01:29 (GMT+7) — VI-010 (baseline build/test hoàn tất)
- AI: Codex
- Trạng thái: REVIEW
- Nhánh / base SHA: source baseline `d43e17e7b87b628ea0b0402690b903fc9ceba59b` (VI-008 + VI-009); log trên `ai/codex`.
- Phạm vi: chỉ build/test trong worktree baseline riêng; cập nhật docs/AI_LOGS/codex.md. Không sửa source.
- Đã thực hiện: rà cả thư mục ẩn và tool download trong D:\ViTube-master; tìm thấy JDK Microsoft OpenJDK 17.0.10 (JAVA_HOME tồn tại ở user env nhưng process chưa nhận), Android SDK 36 và adb đã có. Cấu hình user env JAVA_HOME, ANDROID_HOME, ANDROID_SDK_ROOT và PATH; dùng Gradle home riêng dưới .gradle workspace vì cache gốc đang bị khóa.
- Kiểm thử: PASS — `.\gradlew.bat :app:testDebugUnitTest :app:assembleDebug`; BUILD SUCCESSFUL, 58 task. Unit test: 11 tests, 0 failures, 0 errors, 0 skipped. Có warning deprecated AGP/Kotlin và cảnh báo Room index, không làm fail build.
- APK: PASS — debug APK từ commit nguồn d43e17e7, 21,469,471 byte; SHA-256 `7130C16970F9F401376D92E7C37B3548775BDD790B3ACA7FEEBB51F8FA880295`. Đã chép ngoài repo thành `D:\ViTube-master\ViTube-2.0-test.apk`; hash bản chép khớp. APK cũ `ViTube.apk` không bị ghi đè và không đưa lên GitHub.
- Runtime: NOT RUN — `adb devices -l` chỉ thấy `emulator-5554` ở trạng thái offline; không có emulator binary/AVD khả dụng.
- File mã nguồn thay đổi: không có. File nhật ký thay đổi: docs/AI_LOGS/codex.md.
- Điều chỉnh ghi nhận trước đó: blocker “không tìm thấy toolchain” đã được giải quyết sau khi kiểm tra kỹ các thư mục ẩn và user environment; các lần Gradle ban đầu vấp quyền cache, đã dùng Gradle home riêng trong workspace.
- Bước tiếp theo: Hoàng Việt/điều phối viên review VI-010; chạy smoke test trên thiết bị/emulator khi có thiết bị online.
- Đồng bộ: LOCAL ONLY (chờ commit/push nhật ký riêng).

## 2026-12-31 01:29 (GMT+7) — VI-011 (cập nhật blocker runtime)
- AI: Codex
- Trạng thái: BLOCKED (chưa tái hiện lỗi live)
- Nhánh / base SHA: worktree baseline `d43e17e7b87b628ea0b0402690b903fc9ceba59b`.
- Đã thực hiện: hoàn tất baseline build/test; giữ nguyên kết quả triage tĩnh đã ghi ở checkpoint trước.
- Kiểm thử: NOT RUN — không có thiết bị/emulator online hoặc logcat của live lỗi và video thường đối chứng.
- File mã nguồn thay đổi: không có.
- Bước tiếp theo / người nhận: cần thiết bị Android online và logcat đã che định danh (hoặc xác nhận emulator khả dụng); sau đó phân loại extraction/network/manifest/decoder trước khi sửa player.
- Đồng bộ: LOCAL ONLY (chờ commit/push nhật ký riêng).

## 2026-12-31 02:13 (GMT+7) — VI-018 (đồng bộ UI và build kiểm thử)
- AI: Codex
- Trạng thái: REVIEW
- Nhánh / base SHA: ai/codex; base `1553d59d01d298b8790ea99bce342f9ca5f08aea`; đã fast-forward tới `1f547dbcd9850a57c963f659ce4efab1f0bb4c91`.
- Phạm vi: kiểm tra và đồng bộ 8 commit remote VI-018 (7 commit source và 1 commit đăng ký nhiệm vụ); ghi nhật ký Codex. Không sửa thiết kế được duyệt, không đổi pipeline phát livestream, không merge master.
- Đã thực hiện: xác nhận working tree sạch trước đồng bộ; đọc phạm vi VI-018 trong `docs/AI_LOGS/chatgpt.md`; kiểm tra diff và fast-forward nhánh `ai/codex`. Thay đổi `NewPipeMediaServiceRepository.kt` chỉ giới hạn danh mục Xu hướng còn Music/Live; không đổi `getStreams` hoặc logic phát.
- File source nhận từ remote: `NewPipeMediaServiceRepository.kt`, `PreferenceHelper.kt`, `HomeFragment.kt`, `TrendsFragment.kt`, `HomeViewModel.kt`, `TrendsViewModel.kt`, `fragment_home.xml`. Nội dung theo phạm vi đã duyệt trong checkpoint VI-018.
- Kiểm thử: PASS — chạy Gradle 9.4.1/JDK 17 với `:app:testDebugUnitTest :app:assembleDebug`; BUILD SUCCESSFUL, 58 task; unit test 9 tests, 0 failures, 0 errors, 0 skipped. `git diff --check` PASS. Có cảnh báo API AGP deprecated, Room index và Kotlin; không làm fail build. Runtime Android NOT RUN.
- APK: PASS — debug APK từ source `1f547db`, 21,462,407 byte; SHA-256 `AA6615143D36359119DCEA05C091D9F57F25D16A73D3F0FDA016C378B02C9E54`; đã lưu thành `D:\ViTube-master\ViTube-2.0-UI-test.apk`, hash bản sao khớp.
- File local thay đổi sau đồng bộ: chỉ nhật ký này; mã nguồn đang khớp `origin/ai/codex`.
- Quyết định / giới hạn: UI đã được đồng bộ, chưa đánh giá runtime; artifact là APK debug thử nghiệm. Không sửa source để xử lý cảnh báo không liên quan hoặc đổi thiết kế.
- Blocker: không còn blocker build. Kiểm thử giao diện trên thiết bị thật/emulator chưa chạy.
- Bước tiếp theo / người nhận bàn giao: Hoàng Việt review UI và chạy smoke test Android theo checklist; Codex chờ nghiệm thu.
- Đồng bộ: LOCAL ONLY (nhật ký chưa commit/push).

## 2026-12-31 — VI-018/M0 (bàn giao và checkpoint trước triển khai)
- AI: Codex
- Trạng thái: IN_PROGRESS
- Workspace / nhánh / base SHA: D:\ViTube-codex; ai/codex; 1f547dbcd9850a57c963f659ce4efab1f0bb4c91.
- Thay đổi local được tiếp quản: chỉ phần bổ sung VI-018 ngày 2026-12-31 đã có trong file này; đã đọc và giữ nguyên toàn bộ nội dung. Chưa commit ở thời điểm checkpoint.
- Phạm vi M0 dự kiến: đối chiếu nhánh AI; kiểm tra và dựng demo HTML chính thức; đánh giá tích hợp logo/locale/UI có chọn lọc; kiểm tra/build baseline và ghi lỗi hiện trạng. Chỉ sửa file sau khi xác nhận diff và phạm vi.
- Lệnh kiểm tra đã chạy: `git status --short --branch`, `git diff -- docs/AI_LOGS/codex.md`, `git diff --stat`, `git diff --cached --stat`, `git log -8 --oneline --decorate`.
- Kết quả: ai/codex trùng origin/ai/codex tại base SHA nêu trên; chỉ `docs/AI_LOGS/codex.md` modified; diff là phần nối thêm nhật ký VI-018 (15 dòng), không có staged change.
- Tài liệu GitHub đã đọc: `CODEX_START.md` và `TASKS.md` trên `ai/codex`; M0 còn TODO. Mốc M0 yêu cầu baseline và tích hợp chọn lọc, không merge master.
- Kiểm thử/build M0: NOT_RUN tại thời điểm checkpoint.
- Bước tiếp theo: kiểm tra log/ngày giờ, worktree list và branch refs; đọc đặc tả/contract/acceptance; xác minh checksum và mở demo.

## 2026-12-31 16:48 (GMT+7) — VI-018/M0 (baseline và tích hợp chọn lọc)
- AI: Codex
- Trạng thái: REVIEW
- Nhánh / base SHA: ai/codex; checkpoint `89166c94b`; source changes được kiểm tra trên base handoff `036c7f053`.
- Đã bảo toàn: phần log Codex cũ cùng checkpoint tiếp quản đã commit/push ở `89166c94b`; không đụng worktree test `D:\ViTube-v2-test` hoặc worktree Gradle cũ.
- Đã review refs: sau fetch, `ai/codex` handoff `036c7f053`, `ai/chatgpt` `8dabba364`, `ai/antigravity` `ce2ce9b62`. Reviewed VI-008/009/017 và VI-013 theo từng file; không merge toàn nhánh.
- Tích hợp: logo VI-017 từ commit `0196e3cf9`; locale mặc định tiếng Việt và sửa render Cài đặt VI-008; bộ lọc Shorts VI-009 cho Home/Trends/feed/tìm kiếm và kiểm thử. URL video trực tiếp, dữ liệu Shorts không xác định và thư viện/history không bị lọc.
- Quyết định UI Antigravity: không chép `fragment_home.xml` vì còn nút chọn vùng và xung đột vùng tab Home đã được Codex làm; các layout Library/video row được review, để M2 ghép sau đối chiếu toàn màn hình.
- Demo: Node/Python/Playwright không có trong PATH, nên lệnh Node chính thức và `check-vitube-demo.py` NOT_RUN. Dùng .NET built-in xác minh từng phần, gzip và SHA-256, tái dựng chính xác 103193 byte; HTML hash PASS `22293dd2294498ecdcdf0b71dd7ec1fdd0da84a2d3c37cbad177b86a12440d36`. Chrome headless screenshot 390x844 đã mở/xem; chưa chạy tương tác toàn bộ HTML. Ảnh gợi ý tab thứ tư bị cắt ở viewport screenshot cần xác minh bằng browser QA.
- Baseline tại handoff: `:app:testDebugUnitTest :app:assembleDebug` PASS (58 tasks; baseline result 9 unit tests pass). Runtime NOT_RUN.
- Sau tích hợp M0: `:app:testDebugUnitTest :app:assembleDebug` PASS; 58 actionable tasks (21 executed, 37 up-to-date); 11 tests, 0 failures/errors/skipped. `git diff --check` PASS. APK debug 25406047 byte; SHA-256 `496F1465CFCDB906B5F3E90DB6AB6C95FF7647C0D9C89BE6242FA45B0FA07812`.
- Runtime: `adb devices -l` chưa lấy được kết quả (ADB daemon start xong nhưng CLI bị treo); NOT_RUN, chưa có thiết bị xác nhận.
- Giới hạn / bước tiếp: hoàn tất review HTML tương tác nếu Node/Playwright được khôi phục; M1 kiểm tra API Home/Music/Live và triển khai state timeout/error/retry/cancellation. Không đánh dấu runtime đạt.
- Đồng bộ: checkpoint `89166c94b` PUSHED; các thay đổi source M0 đang LOCAL ONLY cho tới commit riêng.

## 2026-12-31 16:50 (GMT+7) — VI-018/M1 (P0 dữ liệu, checkpoint trước sửa)
- AI: Codex
- Trạng thái: IN_PROGRESS
- Nhánh / base SHA: ai/codex / `a3911cdb0` (M0 source+tests đã push; worktree sạch).
- Phạm vi dự kiến: `NewPipeMediaServiceRepository.kt`, `MediaServiceRepository.kt`, `HomeViewModel.kt`, `TrendsViewModel.kt`, `HomeFragment.kt`, `TrendsFragment.kt`, shared request helper if needed, Home/Trends layouts and strings, plus targeted unit tests. Review current player pipeline only for regression; no player edits in M1.
- Đã xác minh: Home hardcodes MUSIC; NewPipeExtractor jar contains general YouTube kiosk factory registered as `Trending` at `/feed/trending`, and Music/Live kiosks separately. `PreferenceHelper.getTrendingRegion()` is currently fixed to `VN`.
- Lỗi hiện trạng: `runSafely` swallows exceptions, empty responses, and cancellation into the same no-op; Home only has a single global loading/empty view; Trends maps timeout to empty via `withTimeoutOrNull` and maps exceptions to empty `VN` streams. Retrying is present, but no state distinction.
- Mục tiêu M1: use the verified general kiosk for Home, preserve Music/Live categories, make Loading/Content/Empty/Error explicit, add bounded retry-capable failures, and keep cancellation from publishing stale data. Never turn timeout/network errors into empty content or fallback country.
- Kiểm thử trước M1: M0 `:app:testDebugUnitTest :app:assembleDebug` PASS (11 tests); unit resources compiled. Runtime NOT_RUN; adb command hung during daemon startup.
- Bước tiếp theo: implement typed request/result states and inspect failure/empty paths in Home/Trends UI, then test timeout, error, empty, and success cases.

## 2026-12-31 17:03 (GMT+7) — VI-018/M1 (P0 source/state implementation)
- AI: Codex
- Trạng thái: REVIEW — code/build đã kiểm tra; nguồn và luồng UI end-to-end cần thiết bị/mạng runtime.
- Nhánh / base SHA: ai/codex; base `3190d7d01`.
- Đã thực hiện: thêm kiosk Home tổng quát `Trending` (khác `trending_music` và `live`); giữ hai tab Music/Live. Source ID được xác minh từ bytecode NewPipeExtractor `894ae97`: `Trending` map tới factory `YoutubeTrendingLinkHandlerFactory`, URL `/feed/trending`. Region vẫn cố định VN qua `PreferenceHelper.getTrendingRegion()`.
- State: Home/Trends phân biệt Idle/Loading/Content/Empty/Error; timeout 20 giây thành Error, lỗi mạng/khác không bị đổi thành danh sách rỗng; có retry rõ ràng; hủy coroutine không phát hành kết quả cũ. `runSafely` không còn nuốt CancellationException.
- UI: thông báo riêng cho không có nội dung, lỗi tải và timeout bằng tiếng Việt; nút thử lại ở Home/Trends.
- Kiểm thử cuối: `:app:testDebugUnitTest :app:assembleDebug` PASS, 58 actionable tasks (5 executed, 53 up-to-date), 14 tests, 0 failures/errors/skipped. `git diff --check` PASS. Một lượt test ban đầu lỗi vì phương thức JUnit trả về giá trị; đã sửa chữ ký và lượt cuối PASS.
- APK debug hiện tại: SHA-256 `0830C52DD38BD46E767C6000CD2705DFC62BD3BE30B3F95DC6BE2EE5DB41B7DC`; runtime NOT_RUN. SDK không có emulator executable hoặc AVD; `adb devices -l` trước đó treo khi khởi động daemon.
- Giới hạn: chưa xác nhận NewPipe trả dữ liệu VN thật hoặc kiểm tra retry/timeouts trên mạng/thiết bị Android. Không khẳng định nguồn hoạt động runtime.
- Bước tiếp theo: tiếp tục M2 theo hợp đồng UI/player; giữ HOME-02/03 và LIVE source runtime NOT_RUN để nghiệm thu M4 khi có thiết bị.

## 2026-12-31 17:05 (GMT+7) — VI-018/M2 (UI và trình phát, checkpoint trước sửa)
- AI: Codex
- Trạng thái: IN_PROGRESS
- Nhánh / base SHA: ai/codex / `32bf151ac`; M1 source+tests đã push, worktree sạch.
- Phạm vi dự kiến: review native header/nav/Home/Library/video layout; `PlayerFragment.kt`, player controls/resources, `PlayerHelper.kt`, `AbstractPlayerService.kt`, `OnlinePlayerService.kt`, audio track support, PiP/live seek. Chỉ sửa các luồng đã duyệt; không đổi engine livestream.
- Kết quả hiện tại: M1 unit/build PASS (14 tests); không có emulator/AVD hoặc thiết bị online nên UI/player runtime NOT_RUN.
- Mục tiêu M2: ghép UI theo demo đã checksum-verify, giữ thứ tự tab, loại hàng/nút bị xóa; dùng metadata/Media3 thật cho audio track, double-tap, hold 2x, PiP và live edge; đánh dấu capability không có là BLOCKED.
- Bước tiếp theo: đọc player code/settings/resource IDs và review VI-013 XML cùng màn hình HTML; tránh chép đè các thay đổi Codex Home/M1.

## 2026-12-31 17:13 (GMT+7) — VI-018/M2 (UI và trình phát)
- AI: Codex
- Trạng thái: REVIEW
- Nhánh / base SHA: ai/codex / `415776acc`.
- Phạm vi file: `fragment_home.xml`, `HomeFragment.kt` (bỏ bộ chọn vùng đã bị ẩn); `CustomExoPlayerView.kt`, `PlayerGestureController.kt`, `PlayerHelper.kt`, `exo_styled_player_control_view.xml`, `values/strings.xml`, `values-vi/strings.xml`.
- Đã làm: tua đôi và nút tua bị khóa khi livestream không seekable; tua live dùng năng lực seekable Media3; thêm nhãn độ trễ từ `currentLiveOffset` và nút Về trực tiếp gọi `seekToDefaultPosition()` khi live edge có dữ liệu; hiển thị “Nguồn này không hỗ trợ tua” khi thiếu offset; giữ hold 2x cho VOD, khôi phục tốc độ khi thả/hủy, mất focus, rời view hoặc đổi media item. Audio track chỉ hiện ngôn ngữ; giữ nhãn Bản gốc khi role metadata đánh dấu main, bỏ nhãn lồng tiếng.
- Kiểm tra: `git diff --check` PASS; `:app:testDebugUnitTest :app:assembleDebug` PASS (58 actionable tasks, 22 executed, 36 up-to-date; 14 tests, 0 failures/errors/skipped). Build có cảnh báo KSP index và deprecated API hiện hữu.
- APK debug: `app/build/outputs/apk/debug/app-debug.apk`, 25,409,703 bytes; SHA-256 `964E7B8C667CA08EC8F21B37099D53CA3128A053A020E0BA8DDD2F764D503AC6`.
- Chưa kiểm chứng runtime: không có AVD/emulator executable hay thiết bị online; UI comparison Android, live DVR, track switching, gesture timing/cancel, PiP và behavior khi install/update vẫn NOT_RUN. `currentLiveOffset`/seekability chỉ dùng khi Media3 cung cấp; nguồn không có metadata được báo không hỗ trợ, không mô phỏng DVR.
- Bước tiếp theo: checkpoint M3, rà soát Music/Search/Subscriptions/Downloads/Library/Settings/Notifications/Live theo acceptance; chia phạm vi theo nhóm và chỉ tích hợp capability có nguồn thật.

## 2026-12-31 17:14 (GMT+7) — VI-018/M3 (checkpoint trước rà soát)
- AI: Codex
- Trạng thái: IN_PROGRESS
- Nhánh / base SHA: ai/codex / `de8076acf`; M2 đã push, worktree sạch.
- Phạm vi dự kiến: đối chiếu 9 nhóm với `ACCEPTANCE.md`; rà code hiện có cho Music, Search, Subscriptions, Downloads, Library, Settings, Notifications, Live; chỉ sửa các mismatch có đủ bằng chứng source/test.
- Giới hạn đã biết: không có thiết bị Android để xác minh runtime, permission, download thật, notification, live hoặc PiP; không thay nguồn/engine ngoài capability có bằng chứng.
- Bước tiếp theo: lập danh sách các tiêu chí đã có, thiếu hoặc BLOCKED từ code/resources/repositories thật trước khi sửa.

## 2026-12-31 17:22 (GMT+7) — VI-018/M3 (triển khai và rà soát nhóm chức năng)
- AI: Codex
- Trạng thái: REVIEW — có thay đổi native; các tiêu chí phụ thuộc nguồn/storage/runtime còn BLOCKED hoặc NOT_RUN.
- Nhánh / base SHA: ai/codex / `b0184240a`.
- Phạm vi file: `LibraryFragment.kt`, `fragment_library.xml`; `DownloadHelper.kt`, `DownloadsAdapter.kt`, `DownloadPlaylistsAdapter.kt`; `PreferenceKeys.kt`, `PlayerHelper.kt`, `OnlinePlayerService.kt`, `player_settings.xml`, chuỗi tiếng Anh/Việt.
- Đã làm: Library có hàng ngang Tiếp tục xem và Xem tất cả tới lịch sử; xóa download chỉ xóa DB sau khi OS xác nhận xóa các tệp, lỗi giữ mục và báo người dùng; thêm tùy chọn ưu tiên track tiếng Việt bằng Media3 khi có metadata ngôn ngữ, yêu cầu role Bản gốc làm fallback, tắt tùy chọn thì bỏ preference ngôn ngữ. Audio track vẫn chỉ hiện tên ngôn ngữ và nhãn Bản gốc khi nguồn gắn role main.
- Đã đối chiếu source: Music dùng kiosk `trending_music`, search category/suggestion/page có thật; đăng ký cục bộ, nhóm kênh, JSON/CSV/YouTube Takeout import-export đã có; notification là polling có global/shorts/time/network preferences; Live dùng kiosk `live`, không có lịch reminder trong UI; lịch sử và playlist cục bộ đã có.
- BLOCKED theo bằng chứng code: SEARCH-02 bộ lọc ngày/thời lượng/chất lượng/sort không được expose bởi repository hiện tại (NewPipe adapter chỉ truyền content filter category, `ContentItem` không có quality); MUSIC-02 lọc 1/7/30 ngày/official chart không có metadata/capability tương ứng; DL-02 file hiện lưu dưới `getExternalFilesDir()` và DB dùng `Path`, chưa phải thư mục Movies/ViTube, Music/ViTube công khai qua MediaStore/SAF. Không tạo control giả hoặc di chuyển dữ liệu/đổi schema không an toàn trong mốc này. Settings main hiện chưa ánh xạ đủ nhóm Music/Downloads/Privacy/Storage/About như spec.
- Kiểm tra: `git diff --check` PASS; `:app:testDebugUnitTest :app:assembleDebug` PASS (58 actionable tasks, 21 executed, 37 up-to-date; 14 tests, 0 failures/errors/skipped). Build có cảnh báo KSP index và deprecated API.
- APK debug hiện tại: `app/build/outputs/apk/debug/app-debug.apk`, 25,412,115 bytes; SHA-256 `31C96B05D53A6F94BCBEB4BAD09A3496A9C67E7B23B4478AEB763AC7CDAC5B1D`.
- Runtime: tất cả kiểm thử chức năng/permission/đường dẫn tệp/hình native và install/update NOT_RUN; không có emulator/AVD hay thiết bị online. Mã nguồn/compile không chứng minh các tiêu chí đó.
- Bước tiếp theo: checkpoint M4; chạy unit/lint/build từ commit cuối, lấy size/SHA APK, thử thiết bị nếu môi trường có sẵn; giữ các blocker và acceptance runtime chưa chạy ở trạng thái rõ ràng.

## 2026-12-31 17:23 (GMT+7) — VI-018/M4 (checkpoint QA)
- AI: Codex
- Trạng thái: IN_PROGRESS
- Nhánh / base SHA: ai/codex / `d4a73064c`; worktree sạch sau khi push M3.
- Phạm vi: `:app:testDebugUnitTest`, `:app:lintDebug`, `:app:assembleDebug`; xác minh APK output/checksum; dò lại AVD/thiết bị mà không thay cài đặt toàn máy.
- Runtime install/update, media thật, permission, screenshot native và thao tác mạng: NOT_RUN nếu thiết bị vẫn vắng mặt; khi kết thúc giữ trạng thái REVIEW/BLOCKED, không gắn DONE cho toàn VI-018.

## 2026-12-31 17:31 (GMT+7) — VI-018/M4 (QA cuối trong môi trường hiện có)
- AI: Codex
- Trạng thái: REVIEW; runtime acceptance BLOCKED do không có AVD/emulator executable hoặc thiết bị Android online.
- Source trước báo cáo: `e04f5290eb03538a7527b8f8ab06a816535c337f` trên ai/codex; thay đổi cuối cùng là lint annotation cho các chuỗi chỉ có tiếng Anh/Việt.
- Lệnh: `:app:testDebugUnitTest :app:lintDebug :app:assembleDebug` PASS, exit 0. Unit: 14 tests, 0 failures/errors/skipped. `lintDebug` task PASS nhưng HTML report vẫn thống kê 580 errors và 331 warnings (đa số MissingTranslation trên nhiều locale và findings cũ như predictive-back/constraints/opt-in); 7 MissingTranslation do chuỗi mới đã được loại khỏi report bằng annotation có chủ đích, còn 580 finding khác chưa xử lý. Không coi lint sạch.
- APK debug: `app/build/outputs/apk/debug/app-debug.apk`, 25,412,115 bytes; SHA-256 `31C96B05D53A6F94BCBEB4BAD09A3496A9C67E7B23B4478AEB763AC7CDAC5B1D`. APK chỉ dành cho thử nghiệm.
- Chưa chạy: install sạch/nâng cấp, giữ dữ liệu, ảnh Android, touch/2x/audio selection, live DVR, PiP, MediaStore/storage permission, notification permission, network/live source thật. `adb devices -l` ở lần trước treo khi khởi động daemon; không có emulator binary/AVD trong SDK/user profile đã kiểm tra.
- Blocker tổng VI-018: cần thiết bị Android online để nghiệm thu runtime; cần thiết kế/migration an toàn sang public MediaStore/SAF; source chưa expose search advanced filters hoặc Music date facets, nên không tạo filter giả; Settings chưa được tổ chức đủ theo các nhóm trong spec.
- Bước tiếp theo: Hoàng Việt/điều phối viên review commits `6cb8e51ec` → `d4a73064c` và môi trường cung cấp thiết bị online; VI-018 vẫn REVIEW, không DONE.
