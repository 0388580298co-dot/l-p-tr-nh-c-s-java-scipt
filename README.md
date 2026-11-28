# Tri Thức Phiêu Lưu – Android

Game trắc nghiệm giáo dục offline, thuộc ý tưởng Dự án Hỗ trợ Giáo viên.

- 4 chủ đề: Toán, Công nghệ, Khoa học, Lịch sử.
- 10 câu/lượt, đảo câu hỏi, chấm điểm và giải thích đáp án.
- Lưu điểm cao, số lượt chơi trên máy.
- Không cần Internet khi chơi.

## Cài đặt game trên điện thoại Android

### Cách 1: Tải APK đã được GitHub Actions build sẵn (khuyên dùng)

1. Mở trang [Build Android APK – GitHub Actions](https://github.com/0388580298co-dot/l-p-tr-nh-c-s-java-scipt/actions/workflows/android-apk.yml).
2. Chọn lần chạy có trạng thái **Success** (dấu tích xanh). Nếu chưa thấy lần chạy mới nhất, mở tab **Actions** của repository.
3. Kéo xuống phần **Artifacts**, nhấn tải `Tri-Thuc-Phieu-Luu-Android`.
4. Giải nén file ZIP vừa tải. Tìm file APK bên trong (thường có tên `app-debug.apk`).
5. Chuyển APK sang điện thoại Android nếu bạn tải bằng máy tính.
6. Mở APK trên điện thoại và nhấn **Cài đặt**. Nếu Android chặn, vào phần cài đặt được mở ra và cho phép trình duyệt hoặc ứng dụng quản lý tệp **Cài đặt ứng dụng không rõ nguồn gốc**; sau đó quay lại cài APK.
7. Mở game **Tri Thức Phiêu Lưu** từ màn hình ứng dụng.

> Lưu ý: Đây là APK debug dùng để thử nghiệm, không phải bản phát hành trên Google Play. Chỉ cài APK lấy từ repository này. Tên mục cho phép cài ứng dụng ngoài có thể khác nhau tùy phiên bản Android.

### Cách 2: Tự build APK từ mã nguồn

**Yêu cầu:** Android Studio, JDK 17 và kết nối Internet lần đầu để tải các thành phần Gradle/Android SDK.

1. Clone repository:
   ```bash
   git clone https://github.com/0388580298co-dot/l-p-tr-nh-c-s-java-scipt.git
   ```
2. Mở Android Studio → **Open** → chọn thư mục vừa clone.
3. Cài Android SDK Platform 35 nếu Android Studio yêu cầu, rồi chờ Gradle Sync hoàn tất.
4. Chọn **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
5. Khi build thành công, chọn **locate** trong thông báo của Android Studio để mở thư mục chứa APK. Với cấu hình mặc định, file nằm tại `app/build/outputs/apk/debug/app-debug.apk`.
6. Chép APK sang điện thoại và cài đặt theo hướng dẫn ở Cách 1, bước 5–7.

## Build APK bằng GitHub Actions

1. Vào tab **Actions** của repository.
2. Chọn workflow **Build Android APK**.
3. Mở một lần chạy thành công.
4. Tải artifact **Tri-Thuc-Phieu-Luu-Android** trong phần **Artifacts**.

Workflow tự build APK debug và đóng gói thành artifact để tải về.

## Thông tin kỹ thuật

- Android application ID: `vn.teacher.support.game`
- Minimum Android SDK: 23 (Android 6.0)
- Compile/Target SDK: 35
- Android Gradle Plugin: 8.7.3
- Gradle: 8.9
- Java: 17

## Chơi game

Game hoạt động offline sau khi cài đặt. Chọn một chủ đề, trả lời câu hỏi và xem điểm cùng phần giải thích đáp án.
