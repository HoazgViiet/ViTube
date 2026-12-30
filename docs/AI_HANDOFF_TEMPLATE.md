# Mẫu nhật ký / bàn giao

Sao chép khối dưới vào nhật ký của AI phụ trách; thêm mục mới cho mỗi mốc quan trọng, không xóa lịch sử cũ. Không ghi thông tin bí mật hoặc thông tin cá nhân không cần thiết vào repo công khai.

```markdown
## YYYY-MM-DD HH:mm (GMT+7) — VI-xxx
- AI:
- Trạng thái: TODO | IN_PROGRESS | BLOCKED | REVIEW | DONE | CANCELLED
- Nhánh / base SHA:
- Phạm vi file dự kiến (hoặc chỉ đọc):
- Mục tiêu / tiêu chí nghiệm thu:
- Đã thực hiện (chỉ nêu việc thực đã làm):
- File thay đổi:
- Kiểm thử: <lệnh, kết quả PASS/FAIL/NOT RUN, lý do>
- Bằng chứng: <commit SHA, PR, Actions run, hoặc mô tả chưa đồng bộ>
- Quyết định / giới hạn:
- Blocker:
- Bước tiếp theo / người nhận bàn giao:
- Đồng bộ: LOCAL ONLY | COMMITTED | PUSHED | MERGED
```

Nếu không biết, ghi "chưa xác minh". Không dùng trạng thái sync PUSHED/MERGED nếu chưa kiểm tra. Chủ dự án hoặc điều phối viên xác minh trước khi cập nhật bảng trung tâm.
