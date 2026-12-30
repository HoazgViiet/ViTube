# AI Collaboration Framework — Hướng dẫn sử dụng

## 1. Mô hình
Một repo GitHub (fork HoazgViiet/ViTube) là nguồn chung; chủ dự án giao việc. Các client khác nhau không tự chia sẻ cửa sổ chat, bộ nhớ riêng, terminal hay tiến trình. Chỉ nội dung đã lưu và đồng bộ là chung. Đừng để hai AI tự sửa cùng bộ file.

| AI | Vai trò | Nhánh mặc định | Nhật ký riêng |
|---|---|---|---|
| ChatGPT | kế hoạch, kiến trúc, review | ai/chatgpt | docs/AI_LOGS/chatgpt.md |
| Codex | Kotlin, build và debug | ai/codex | docs/AI_LOGS/codex.md |
| Antigravity | UI/UX, kiểm thử | ai/antigravity | docs/AI_LOGS/antigravity.md |

Master tích hợp; các nhánh AI không tự đồng bộ hoặc tự merge. Nếu chuyển từ nhánh cũ, kiểm tra git status trước. Trong trường hợp cần chạy nhiều nhiệm vụ cùng AI, dùng nhánh/worktree riêng ai/<agent>/<task-slug> và báo rõ link nhánh.

## 2. Cài đặt an toàn trên Windows
Người dùng đang có D:\ViTube-master, có thể là ZIP và đang build. Không xóa, không ghi đè, không mở Antigravity để sửa song song trong thư mục đang build. Sau khi Codex hoàn tất phiên hiện tại, sao lưu kết quả và các file người dùng thay đổi. Không chép APK hay signing key lên GitHub.

Nếu chưa có clone Git thực sự và ba thư mục dưới đây chưa tồn tại, mở PowerShell:

```powershell
git clone https://github.com/HoazgViiet/ViTube.git D:\ViTube-workspace
Set-Location D:\ViTube-workspace
git fetch origin
git worktree add -b ai/codex D:\ViTube-codex origin/ai/codex
git worktree add -b ai/antigravity D:\ViTube-antigravity origin/ai/antigravity
git worktree add -b ai/chatgpt D:\ViTube-chatgpt origin/ai/chatgpt
git worktree list
```

Nếu thư mục/nhánh local đã tồn tại, không chạy lại lệnh tạo; kiểm tra `git worktree list`, `git branch -avv`, `git status` và nhờ AI hỗ trợ mà không xóa dữ liệu. Nhánh ChatGPT local là tùy chọn; ChatGPT web làm việc qua GitHub, không tự truy cập ổ D. Nếu có thay đổi từ bản ZIP cũ, kiểm tra diff và chuyển chọn lọc sang worktree Codex sau khi sao lưu, không sao chép nguyên cả thư mục lên repo. Đặc biệt giữ local.properties và keystore local, không commit.

Mở D:\ViTube-codex bằng VS Code / Codex; mở D:\ViTube-antigravity bằng Antigravity. Tại mỗi worktree, AGENTS.md ở thư mục gốc là hướng dẫn chung, hỗ trợ bởi tài liệu chính thức [Codex](https://learn.chatgpt.com/docs/agent-configuration/agents-md) và [Antigravity](https://antigravity.google/docs/rules/). Khởi động phiên chat mới nếu quy tắc vừa được đồng bộ. Để dùng ChatGPT web, giữ kết nối GitHub repo riêng và chỉ định nhánh.

## 3. Prompt khởi động cho mỗi AI
Dán prompt, thay tên AI và nhiệm vụ tương ứng:
> Bạn là [ChatGPT/Codex/Antigravity] trong dự án ViTube (HoazgViiet/ViTube). Đọc AGENTS.md, TASKS.md, PROJECT_STATUS.md và nhật ký riêng. Xác nhận nhánh, commit cơ sở, phiên bản quy tắc và phạm vi đang được giao. Với nhiệm vụ VI-xxx, lập kế hoạch ngắn, ghi trạng thái và file dự định sửa vào nhật ký riêng trước khi bắt đầu; không sửa file của nhiệm vụ khác. Kiểm tra Git và hỏi khi có xung đột. Khi hoàn thành, ghi kết quả kiểm thử thực tế, danh sách file, giới hạn, commit/PR và bước tiếp theo. Chỉ push lên nhánh riêng khi tôi cho phép; không merge master hoặc đẩy upstream.

Prompt kiểm tra kết nối (không sửa):
> Hãy xác nhận bạn đọc được AGENTS.md, tên repo, nhánh hiện tại, task IDs và nhật ký riêng; nói rõ dữ liệu nào chỉ có trên máy, dữ liệu nào đã đồng bộ GitHub. Không sửa gì.

Prompt bàn giao:
> Cập nhật nhật ký riêng theo docs/AI_HANDOFF_TEMPLATE.md; phân biệt đã thực hiện/chưa kiểm thử, chỉ đưa REVIEW nếu có bằng chứng. Chuẩn bị commit nhỏ với ID, hiển thị git diff --stat và git status. Chờ tôi duyệt push.

## 4. Luồng công việc
1. Hoàng Việt giao một ID và tiêu chí cụ thể; điều phối viên ghi owner/status/phạm vi vào TASKS.md. Ghi nhận lỗi/ý tưởng mới trước khi đổi phạm vi.
2. AI đọc hướng dẫn và nhật ký, thông báo base SHA, file dự định sửa, giờ bắt đầu và kiểm tra xung đột. Nếu không thể đọc nhật ký remote, nói rõ và hỏi chủ dự án.
3. Thực hiện trong nhánh/worktree riêng. Ghi checkpoint vào nhật ký (bắt đầu, gặp blocker, review, hoàn tất). Không dùng Nhật ký chung làm khóa tự động — chủ dự án điều phối; nếu cần làm cùng file, bàn giao tuần tự.
4. Chạy test phù hợp, báo log tóm tắt, không giả kết quả. Chỉ ghi DONE khi đạt tiêu chí nghiệm thu.
5. Hiện git status, diff, commit ID và hướng dẫn review cho người dùng. Khi được phép, push nhánh riêng bằng git push thông thường. Đừng push bí mật, keystore hay log thô; không dùng force.
6. Nếu cần PR, chỉ mở PR vào HoazgViiet/ViTube:master với phê duyệt của chủ dự án. Người review kiểm tra xung đột, diff, test, license và phạm vi. Chủ dự án duyệt merge hoặc yêu cầu sửa. Không mở PR sang libre-tube/LibreTube.
7. Sau merge, điều phối viên cập nhật TASKS/PROJECT_STATUS và các AI fetch origin, cập nhật nhánh bằng cách an toàn khi worktree sạch. Nếu phát hiện nhánh phân kỳ, không tự rebase/merge khi có xung đột; yêu cầu hướng dẫn. Không reset --hard.

## 5. Xem ai đang làm gì
Mở PROJECT_STATUS.md trên GitHub và dùng các link nhật ký theo nhánh. Xem commit, PR và Actions để xác minh. Nếu muốn tự động hóa sâu hơn (GitHub Projects/issue tracker, dashboard lấy dữ liệu API), hãy cấu hình riêng với quyền tối thiểu; framework hiện tại không bật theo dõi phiên chat hoặc lấy dữ liệu máy cá nhân tự động.

## 6. Build
SDK 36, Gradle wrapper có sẵn, JDK 17 như CI gốc. Không cần cài thêm Gradle riêng. Khi môi trường sẵn sàng:
```powershell
.\gradlew.bat :app:assembleDebug
```
APK dự kiến: app/build/outputs/apk/debug/app-debug.apk. Chỉ copy file sau khi build thành công, kiểm tra file và checksum. Khi build khác máy, chữ ký debug có thể không khớp; không gỡ app làm mất dữ liệu nếu chưa sao lưu và được người dùng đồng ý. Workflow [Build ViTube APK](https://github.com/HoazgViiet/ViTube/actions/workflows/vitube-apk.yml) tạo artifact ViTube-APK khi thành công. Đây là debug, không phải phát hành ổn định.
