# 70-Drop Catch – Android project

## Build APK bằng Android Studio (Windows)
1. Cài Android Studio, dùng JDK 17 (hoặc JDK tương thích của IDE).
2. Giải nén ZIP. Chọn Open và mở thư mục DropCatch70 chứa settings.gradle.
3. Trong SDK Manager, cài Android SDK Platform 35 và Build Tools 35.0.0.
4. Đồng bộ Gradle. Project dùng Android Gradle Plugin 8.7.3 và Gradle 8.9. Nếu IDE yêu cầu Gradle, chọn bản 8.9 hoặc cài Gradle 8.9 và cấu hình IDE dùng bản cài đó. Không kèm Gradle wrapper binary.
5. Build > Generate App Bundles or APKs > Generate APKs (tên menu có thể khác tùy phiên bản). Hoặc chạy `gradle assembleDebug` trong Terminal nếu đã cài Gradle 8.9.
6. APK: app/build/outputs/apk/debug/app-debug.apk. Chép sang điện thoại và cho phép cài từ nguồn này nếu được hỏi.

## Build bằng GitHub Actions
Tạo repository riêng, đưa toàn bộ nội dung thư mục lên (bao gồm .github). Tab Actions > Build Android APK > Run workflow. Tải artifact DropCatch70-APK sau khi build thành công.

## Chơi thử trên PC
Mở app/src/main/assets/index.html bằng Chrome hoặc Edge; dùng chuột hoặc phím trái/phải. Nếu trình duyệt hạn chế file local, chạy `python -m http.server 8000` trong thư mục assets rồi mở http://localhost:8000.

## Mã nguồn
- app/src/main/assets/game.js: gameplay, đồ họa Canvas, config(level), spawn, collision, tutorial, audio.
- app/src/main/assets/index.html: viewport responsive 16:9.
- MainActivity.java: WebView offline, landscape, Android TextToSpeech, pause/resume.
- app/build.gradle: cấu hình SDK và package ID.

Tiến độ lưu level hiện tại, không lưu số đã hứng giữa level. Số đúng phát âm tiếng Anh qua TTS của thiết bị, cần có giọng English US được cài đặt. Không yêu cầu quyền Internet. Đồ họa placeholder vẽ bằng code; chưa có bộ PNG sản xuất chính thức. APK debug dành cho kiểm thử, không phải bản release ký để phát hành. Chưa kiểm thử trên Android thật; môi trường tạo project không có Android SDK/Gradle. JavaScript đã kiểm tra cú pháp Node.
