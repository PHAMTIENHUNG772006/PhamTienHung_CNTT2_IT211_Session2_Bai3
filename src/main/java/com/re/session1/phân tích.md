Phần 1 phân tích
1. Vai trò của HTTP Status Codes trong Robust API
   HTTP Status Codes là ngôn ngữ chung giữa Server và Client. Một API "vững chắc" (robust) cần sử dụng mã lỗi chuẩn để:

Giao tiếp tường minh: Client không cần đọc nội dung (Body) cũng biết kết quả sơ bộ (Thành công, Lỗi người dùng, hay Lỗi hệ thống).

Tự động hóa xử lý lỗi: Các thư viện phía Client (như Axios, Fetch, hay Retrofit) có thể dựa vào mã số (ví dụ: 401 để yêu cầu đăng nhập lại, 404 để hiển thị trang "Không tìm thấy").

2. Tại sao trả về null lại có hại?
   Về phía Client: Nếu Server trả về null với HTTP 200 OK, Client sẽ tưởng là thành công. Khi Client truy cập vào các thuộc tính của đối tượng "null" đó, ứng dụng sẽ bị văng lỗi NullPointerException hoặc hiển thị dữ liệu trống rỗng, gây trải nghiệm người dùng tệ.

Về phía Server: Trả về ResponseEntity với HttpStatus.NOT_FOUND (404) giúp ngắt luồng xử lý ngay lập tức và thông báo rõ ràng cho Client: "ID này không có trong hệ thống, đừng thử lại nữa"