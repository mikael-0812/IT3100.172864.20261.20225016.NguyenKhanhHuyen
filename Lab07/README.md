# Lab07 – JavaFX và xử lý ngoại lệ

Dùng JDK 22 và JavaFX SDK 21. Đặt biến môi trường JAVAFX_LIB trỏ tới thư mục lib chứa javafx.controls.jar và javafx.fxml.jar trên máy đang chạy.

## PowerShell

Từ Lab07, chọn AimsProject hoặc GUIProject và chạy lệnh biên dịch trong thư mục đã chọn.

```powershell
cd AimsProject
javac -encoding UTF-8 --module-path "$env:JAVAFX_LIB" --add-modules 'javafx.controls,javafx.fxml' -d bin (Get-ChildItem src -Recurse -Filter *.java).FullName
```

Chọn một lớp chính trong đúng project. Giữ src trên classpath để FXMLLoader tìm thấy các tệp FXML. Dùng -ea khi chạy kiểm thử.

```powershell
java -ea --module-path "$env:JAVAFX_LIB" --add-modules 'javafx.controls,javafx.fxml' -cp 'bin;src' hust.soict.computerscience.aims.screen.customer.CustomerApplication
```

| Project | Lớp chính |
| --- | --- |
| AimsProject | hust.soict.computerscience.aims.screen.customer.CustomerApplication |
| AimsProject | hust.soict.computerscience.test.screen.customer.store.TestViewStoreScreen |
| AimsProject | hust.soict.computerscience.aims.screen.manager.StoreManagerScreen |
| GUIProject | hust.soict.computerscience.javafx.Painter |

## IDE

- VS Code trên Windows cần Extension Pack for Java. Khởi động lại VS Code sau khi đặt biến môi trường, mở Customer.code-workspace hoặc Painter.code-workspace và nhấn F5. Tác vụ Build Lab07 biên dịch các lớp trước khi chạy.
- Eclipse cần khai báo riêng JAVAFX_LIB tại Window → Preferences → Java → Build Path → Classpath Variables. Chọn thư mục lib của SDK. Trong Run Configurations, dùng hai VM arguments --module-path "<đường dẫn tới lib>" và --add-modules javafx.controls,javafx.fxml.
