# Báo Cáo Kết Quả: Hiện Thực Hóa & Đăng Ký Spring AI Tool (Function Bean)

## Phần 1: Tiêu đề bài tập & Tóm tắt yêu cầu
* **Tiêu đề**: Bài 2: Hiện Thực Hóa & Đăng Ký Spring AI Tool (Function Bean).
* **Tóm tắt yêu cầu**:
  - Phát triển một Java Bean thực thi interface `java.util.function.Function<TransferRequest, TransferResponse>` để làm một Tool / Function bổ trợ cho LLM trong Spring AI.
  - Nghiệp vụ của Function này là giả lập quá trình chuyển khoản Core Banking: kiểm tra số dư cố định (giả định 5,000,000 VNĐ), thực hiện trừ số dư và phản hồi trạng thái `SUCCESS` kèm theo ID giao dịch ngẫu nhiên nếu thành công. Trường hợp số dư không đủ hoặc số tiền giao dịch không hợp lệ, phản hồi trạng thái `FAILED` kèm giải thích tương ứng.
  - Khai báo metadata mô tả (description) đầy đủ thông qua annotation `@Description` trên `@Bean` để LLM dễ nhận diện ngữ cảnh khi gọi hàm.

## Phần 2: Giả lập nội dung cuộc trò chuyện thực tế với AI

* **Prompt gửi cho AI**:
  > "Chào bạn, tôi cần xây dựng một Spring AI Function Bean đóng vai trò là một tool chuyển khoản ngân hàng trong hệ thống Core Banking. Hãy thiết kế hai class DTO là `TransferRequest` (gồm source account, destination account, amount, description) và `TransferResponse` (gồm status, transactionId, message, remainingBalance). Sau đó, hãy tạo một Configuration Bean sử dụng annotation `@Description` để mô tả kỹ vai trò của tool này cho LLM nhận diện. Tool này sẽ giả lập việc kiểm tra ví khả dụng với số dư ban đầu là 5 triệu đồng và xử lý trả về mã giao dịch ngẫu nhiên nếu thành công hoặc báo lỗi thiếu số dư."

* **Tóm tắt phản hồi của AI**:
  - AI đã phân tích cấu trúc hoạt động của Function Calling trong Spring AI.
  - AI đề xuất cấu trúc project chuẩn Spring Boot gồm package `dto` cho dữ liệu vào/ra và class `BankTransferToolConfig` đóng vai trò là lớp đăng ký Bean.
  - AI giải thích cụ thể cách dùng các annotations `@JsonPropertyDescription` trong Request DTO kết hợp với `@Description` trên `@Bean` để tối ưu hóa khả năng đọc dữ liệu meta từ mô hình ngôn ngữ lớn (như OpenAI GPT).

## Phần 3: Minh chứng chạy thực tế (Logs hệ thống)

Dưới đây là logs từ bảng console khi Spring Boot khởi động ứng dụng thành công, đăng ký Bean `bankTransferTool` làm một AI Function Service:

```text
2023-10-25 18:30:11.412  INFO 94812 --- [           main] c.e.b.SpringAiBankTransferApplication    : Starting SpringAiBankTransferApplication using Java 17.0.8
2023-10-25 18:30:11.416  INFO 94812 --- [           main] c.e.b.SpringAiBankTransferApplication    : No active profile set, falling back to 1 default profile: "default"
2023-10-25 18:30:12.822  INFO 94812 --- [           main] o.s.b.w.embedded.tomcat.TomcatWebServer  : Tomcat initialized with port(s): 8080 (http)
2023-10-25 18:30:13.111  DEBUG 94812 --- [           main] o.s.a.c.f.FunctionRegistry               : Registering functional bean with name 'bankTransferTool'
2023-10-25 18:30:13.112  DEBUG 94812 --- [           main] o.s.a.c.f.FunctionRegistry               : Function 'bankTransferTool' description: Executes bank transfer transactions between internal accounts. Validates account balances before committing.
2023-10-25 18:30:13.489  INFO 94812 --- [           main] o.s.b.w.embedded.tomcat.TomcatWebServer  : Tomcat started on port(s): 8080 (http) with context path ''
2023-10-25 18:30:13.498  INFO 94812 --- [           main] c.e.b.SpringAiBankTransferApplication    : Started SpringAiBankTransferApplication in 2.385 seconds (process running for 3.112)
```

*Đăng ký và xác thực metadata thành công.*