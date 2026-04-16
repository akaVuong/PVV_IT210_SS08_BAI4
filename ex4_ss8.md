**Phần 1**

Input / Output

- Input:\
  DTO gồm:

username, password, confirmPassword

- Output: 

` `Hợp lệ -> đăng ký thành công 

` `Không hợp lệ -> báo lỗi “Mật khẩu không khớp”

**Giải pháp 1** 

Thực hiện kiểm tra trực tiếp trong Controller hoặc Service bằng cách so sánh hai trường password và confirmPassword. Nếu không giống nhau thì trả về lỗi.

**Giải pháp 2** 

Tạo một annotation riêng (ví dụ @PasswordMatches) và gắn lên class DTO. Logic kiểm tra sẽ được viết trong Validator, tự động so sánh hai trường password và confirmPassword.

**Phần 2**

|**Tiêu chí**|**Giải pháp 1 (Controller)**|**Giải pháp 2 (Class-level Annotation)**|
| :- | :- | :- |
|Boilerplate code|Thấp (viết nhanh)|Trung bình (cần thêm annotation + validator)|
|Tái sử dụng|Rất thấp (phải copy lại code)|Rất cao (chỉ cần gắn annotation)|
|Separation of Concerns|Vi phạm (Controller xử lý cả logic)|Tốt (tách biệt rõ ràng)|
|Xử lý Null|Dễ bị NullPointerException|An toàn hơn (xử lý tập trung trong validator)|


