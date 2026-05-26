# Phân tích log dạng JSON so với Text log

2 lý do JSON log vượt trội hơn Text log khi đẩy lên các hệ thống monitor (ELK/Datadog):

1. **Dễ dàng tự động phân tích (Parsing & Indexing):** Định dạng JSON biểu diễn log dưới dạng key-value. Các hệ thống monitor như ELK (Elasticsearch) hay Datadog có thể dễ dàng hiểu và trích xuất trực tiếp các trường cụ thể (ví dụ: `level`, `requestId`, `errorCode`) mà không cần phải viết các quy tắc (regex) phức tạp để cắt chuỗi như đối với Text log.
2. **Khả năng Filter/Search và vẽ biểu đồ chính xác:** Do các trường trong cấu trúc JSON đã được định nghĩa rõ ràng, ta có thể xây dựng các truy vấn (query) tìm kiếm chính xác (chẳng hạn như lặp qua tất cả request có `errorCode=500` hoặc gom nhóm theo `requestId`), từ đó dễ dàng vẽ biểu đồ thống kê lỗi hoặc theo dõi (monitor) xu hướng dữ liệu theo thời gian thực dễ dàng hơn.
