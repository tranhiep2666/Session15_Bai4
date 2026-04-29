Input (từ Controller → Service)

* categoryName (String): tên danh mục
* discountPercentage (double/int): % giảm giá

Output

* Thành công:
  "Đã cập nhật giá cho X sản phẩm"
* Thất bại:
    * % giảm giá không hợp lệ
    * Không tìm thấy sản phẩm nào để cập nhật

Giải pháp 1: Load Entity + Update bằng Java
Ý tưởng:
* Lấy toàn bộ sản phẩm:
* Loop → tính giá → set lại
* Gọi saveAll() hoặc dùng Dirty Checking

Giải pháp 2: Update trực tiếp bằng JPQL
Ý tưởng:
* Không load entity
* Update trực tiếp DB bằng query

-> Chọn giải pháp 2 vì hiệu năng tốt hơn, tránh load toàn bộ entity vào memory

