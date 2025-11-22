### Quản Lý Lớp Học Với Spring Boot

**Mô tả tổng quát:**  
Bạn sẽ xây dựng một ứng dụng web đơn giản để quản lý sinh viên trong lớp học sử dụng Spring Boot 3.5.7 và Java 17. Ứng dụng sử dụng cơ sở dữ liệu MySQL để lưu trữ dữ liệu, JPA/Hibernate cho ORM, và Thymeleaf cho giao diện.
Thời gian ước tính để hoàn thành: 2 giờ.

**Yêu cầu công nghệ:**
- Spring Boot phiên bản 3.5.7 (sử dụng Spring Initializr để khởi tạo dự án với các dependencies: Spring Web, Spring Data JPA, Spring Boot DevTools, Thymeleaf, MySQL Driver, Validation).
- Java 17.
- Sử dụng Lombok để giảm boilerplate code (nếu quen thuộc).
- Không cần authentication, chỉ tập trung vào CRUD cơ bản và các tính năng yêu cầu.
- Cấu hình MySQL: Giả sử bạn có MySQL server chạy local (ví dụ: port 3306, username "root", password "password"). Trong `application.properties`, thêm:
  ```
  spring.datasource.url=jdbc:mysql://localhost:3306/student_db?createDatabaseIfNotExist=true
  spring.datasource.username=root
  spring.datasource.password=password
  spring.jpa.hibernate.ddl-auto=update
  spring.jpa.show-sql=true
  ```  
  (Tạo database "student_db" nếu chưa có).

**Entity và Model:**
1. Entity `Class` (Lớp học):
    - `id`: Long, auto-generated.
    - `name`: String, không được rỗng, độ dài tối đa 50 ký tự (ví dụ: "Lớp A1", "Lớp B2").  
      Sử dụng annotations như `@Entity`, `@Id`, `@GeneratedValue`, và validation với `@NotBlank`.

2. Entity `Student`:
    - `id`: Long, auto-generated.
    - `name`: String, không được rỗng, độ dài tối đa 100 ký tự.
    - `code`: String, unique, không được rỗng, định dạng ví dụ "SV001" (validate để đảm bảo unique).
    - `status`: Enum hoặc String, ví dụ "ACTIVE" hoặc "INACTIVE".
    - `email`: String, validate định dạng email (optional, nhưng phải valid nếu nhập).
    - `clazz`: @ManyToOne relationship với entity Class (mỗi sinh viên thuộc một lớp).  
      Sử dụng annotations như `@Entity`, `@Id`, `@GeneratedValue`, `@ManyToOne`, và validation với `@NotBlank`, `@Email`, custom unique cho code.

**Yêu cầu chức năng chính (phải hoàn thiện trong 2 giờ):**
1. **Form tạo mới sinh viên:**
    - Tạo một trang form (ví dụ: `/students/new`) để nhập thông tin sinh viên mới.
    - Sử dụng `@Valid` trong controller để validate dữ liệu (ví dụ: name không rỗng, code unique, email valid).
    - Thêm dropdown (select) để chọn lớp: Lấy danh sách tất cả các lớp từ DB (sử dụng ClassRepository để fetch all classes và pass vào model).
    - Nếu validate fail hoặc lớp không được chọn, hiển thị lỗi trên form (sử dụng Thymeleaf để bind errors và options cho dropdown).
    - Sau khi submit thành công, redirect về trang danh sách và lưu vào DB (MySQL).

2. **Trang danh sách sinh viên:**
    - Tạo trang hiển thị danh sách tất cả sinh viên (ví dụ: `/students`).
    - Hiển thị trong bảng với các cột: ID, Name, Code, Class Name, Status, và checkbox để chọn.
    - Thêm bộ lọc:
        - Filter theo tên (partial match, ví dụ tìm "John" sẽ match "John Doe").
        - Filter theo mã (exact hoặc partial match).
    - Sử dụng `@RequestParam` trong controller để xử lý filter (query với JPA repository, ví dụ `findByNameContaining` hoặc custom query).

3. **Chuyển trạng thái đồng thời nhiều sinh viên:**
    - Trên trang danh sách, thêm form với checkbox để chọn nhiều sinh viên (sử dụng array IDs).
    - Thêm button "Change Status" với dropdown chọn trạng thái mới ("ACTIVE" hoặc "INACTIVE").
    - Khi submit, update trạng thái cho các sinh viên được chọn (sử dụng JPA để batch update).
    - Redirect về trang danh sách sau khi update.

**Cấu trúc dự án gợi ý:**
- Repository: `ClassRepository` extends `JpaRepository<Class, Long>`.
- Repository: `StudentRepository` extends `JpaRepository<Student, Long>`. Thêm custom methods cho filter.
- Service: `ClassService` và `StudentService` để xử lý logic (create, list, update batch).
- Controller: `StudentController` với các mapping cho các trang (thêm logic fetch classes cho form).
- Views: Thymeleaf templates trong `src/main/resources/templates` (student-list.html, student-form.html – sử dụng th:each cho dropdown classes).
- Khởi tạo dữ liệu mẫu: Sử dụng `CommandLineRunner` để insert 2-3 lớp học và 5-10 sinh viên mẫu (gán sinh viên vào lớp) khi app start.

**Hướng dẫn thực hiện:**
- Khởi tạo dự án tại https://start.spring.io/.
- Cấu hình MySQL như trên, chạy app với `mvn spring-boot:run` hoặc IDE.
- Test: Sử dụng browser để truy cập localhost:8080/students. Đảm bảo dữ liệu lưu vào MySQL (kiểm tra qua MySQL Workbench hoặc console).
- Thời gian phân bổ: 30 phút setup + entities + MySQL config, 45 phút form create + validate + dropdown, 30 phút list + filter, 15 phút batch update.

**Câu hỏi nâng cao (advance):**
Implement tính năng import sinh viên từ file Excel (.xlsx).
- Sử dụng thư viện nào (ví dụ: Apache POI hoặc OpenCSV)?
- Trong controller, xử lý upload file như thế nào (multipart file)?
- Validate dữ liệu từ Excel (kiểm tra duplicate code, invalid email)?
- Nếu có lỗi, xử lý ra sao (ví dụ: rollback hoặc report errors)?
- Làm thế nào để batch insert vào DB để tối ưu performance?