Phần 1 - Phân tích logic
1. Sự khác nhau giữa HTTP POST và HTTP PUT
   Tiêu chí	POST	PUT
   Mục đích	Tạo mới tài nguyên	Cập nhật tài nguyên đã tồn tại
   URL	Thường không cần ID	Thường chứa ID
   Idempotent	Không	Có
   Gửi lặp lại nhiều lần	Có thể tạo nhiều bản ghi mới	Kết quả vẫn như nhau
2. Idempotent là gì?

Một request được gọi là idempotent nếu:

Gửi cùng một request nhiều lần vẫn cho ra cùng một kết quả.

Gửi 1 lần hay 10 lần:

vẫn chỉ cập nhật customer id = 1 không tạo bản ghi mới
=> dữ liệu ổn định.

POST không idempotent

Mỗi lần gửi lại:

có thể tạo thêm customer mới
sinh ID mới

=> dễ bị trùng dữ liệu.

3. Vì sao dùng POST cho cả tạo và cập nhật gây lỗi?

Trong đoạn code:

if (existingCustomer.isPresent()) {
// cập nhật
} else {
customers.add(customer);
}

Nếu client gửi:

{
"id": 5,
"name": "An",
"email": "an@gmail.com"
}

nhưng ID = 5 chưa tồn tại:

Code lại:

customers.add(customer);

=> tạo mới dữ liệu.

Hậu quả
1. Trùng lặp dữ liệu

Người dùng bấm cập nhật nhiều lần:

có thể tạo nhiều customer giống nhau
dữ liệu sai lệch
2. Không đúng RESTful API
   POST phải dùng cho create
   PUT phải dùng cho update
3. Client khó xử lý

Frontend không biết:

request sẽ update
hay tạo mới

=> hành vi API không rõ ràng.