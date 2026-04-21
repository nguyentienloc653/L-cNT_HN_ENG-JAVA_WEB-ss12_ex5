# Scenario Analysis - Medical Management System

## 1. Sai port gây xung đột ứng dụng

Nếu không cấu hình:
server.port=8081

→ Ứng dụng sẽ chạy mặc định port 8080  
→ Nếu đã có app khác chạy → lỗi:
"Port 8080 was already in use"

---

## 2. Sai context-path dẫn đến truy cập lỗi

Nếu cấu hình:
server.servlet.context-path=/med-manager

Nhưng truy cập:
http://localhost:8081/

→ sẽ bị 404 vì thiếu /med-manager

---

## 3. Sai vị trí ảnh (static)

Nếu ảnh không đặt đúng:
src/main/resources/static/images

→ HTML không load được ảnh (broken image)

---

## 4. Thiếu dependency trong build.gradle

Nếu thiếu:
spring-boot-starter-web

→ Controller không hoạt động

Nếu thiếu:
thymeleaf

→ Không render HTML

---

## 5. Sai đường dẫn template

Nếu file HTML không đặt trong:
src/main/resources/templates

→ return "home" sẽ bị lỗi 404

---

## Kết luận

=> Việc cấu hình đúng giúp ứng dụng chạy ổn định và tránh lỗi runtime.