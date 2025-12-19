# 📱 Bài tập 11 – Ứng dụng ToDoList Android (Kotlin + SQLite)

## 👤 Thông tin sinh viên
- **Họ tên**: Huynh Tấn Đạt  
- **Môn học**: Lập trình Android  
- **Bài tập**: BT11 – ToDoList App  
- **Ngôn ngữ**: Kotlin  
- **IDE**: Android Studio  

---

## 📌 Mô tả đề tài
Ứng dụng **ToDoList** cho phép người dùng:
- Đăng ký tài khoản
- Đăng nhập hệ thống
- Quản lý các công việc cá nhân:
  - Thêm công việc
  - Sửa công việc
  - Xóa công việc
  - Xem danh sách công việc

Dữ liệu được **lưu trữ cục bộ bằng SQLite** trên thiết bị Android.

---

## ⚙️ Chức năng chính
### 🔐 Xác thực người dùng
- Đăng ký tài khoản mới
- Đăng nhập bằng tài khoản đã đăng ký
- Thông tin tài khoản được lưu trong SQLite

### 📝 Quản lý công việc
- Thêm công việc mới
- Sửa nội dung công việc
- Xóa công việc
- Hiển thị danh sách công việc theo từng người dùng

---

## 🗄️ Công nghệ sử dụng
- **Ngôn ngữ**: Kotlin
- **Kiến trúc**: MVC / MVVM (tùy cách cài đặt)
- **Cơ sở dữ liệu**: SQLite
- **RecyclerView**: Hiển thị danh sách công việc

---

## 🧩 Cấu trúc thư mục chính
app/
├── data/
│ ├── DatabaseHelper.kt
│ ├── User.kt
│ └── Todo.kt
├── ui/
│ ├── LoginActivity.kt
│ ├── RegisterActivity.kt
│ └── MainActivity.kt
└── adapter/
└── TodoAdapter.kt

yaml
Sao chép mã

---

## ▶️ Hướng dẫn chạy ứng dụng
1. Clone project:
```bash
git clone https://github.com/Datk5/bt11.git
Mở project bằng Android Studio

Chờ Gradle sync hoàn tất

Chạy app trên:

Emulator

Hoặc thiết bị Android thật

🧪 Cách sử dụng
Mở app

Đăng ký tài khoản

Đăng nhập

Thêm / sửa / xóa công việc hằng ngày
