package com.ecom.common_lib.service;

import com.ecom.common_lib.dto.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Các Service cụ thể (ProductService, OrderService...) sẽ kế thừa class này.
 */
public abstract class BaseService {

    // Logger chung cho tất cả các service con.
    protected final Logger log = LoggerFactory.getLogger(getClass());

    /**
     * Tạo phản hồi thành công chỉ với dữ liệu.
     * Mặc định message sẽ null hoặc xử lý bên trong ApiResponse.
     *
     * @param data Dữ liệu trả về (Generic T)
     * @param <T>  Kiểu dữ liệu
     * @return ApiResponse object
     */
    protected <T> ApiResponse<T> buildSuccessResponse(T data) {
        return ApiResponse.success(data);
    }

    /**
     * Tạo phản hồi thành công với dữ liệu và thông báo tùy chỉnh.
     *
     * @param data    Dữ liệu trả về
     * @param message Thông báo thành công (ví dụ: "Create product successfully")
     * @param <T>     Kiểu dữ liệu
     * @return ApiResponse object
     */
    protected <T> ApiResponse<T> buildSuccessResponse(T data, String message) {
        return ApiResponse.success(message, data);
    }

    /**
     * Tạo phản hồi lỗi với thông báo và mã lỗi.
     * Thường dùng khi validate logic nghiệp vụ thất bại (nhưng không ném Exception).
     *
     * @param message Thông báo lỗi
     * @param code    Mã lỗi (ví dụ: "ERR_001", "400")
     * @param <T>     Kiểu dữ liệu (thường là null trong trường hợp lỗi)
     * @return ApiResponse object
     */
    protected <T> ApiResponse<T> buildErrorResponse(String message, String code) {
        log.error("Error action: {} - Code: {}", message, code);
        return ApiResponse.error(message, code);
    }

    /**
     * Tạo phản hồi lỗi chỉ với thông báo.
     *
     * @param message Thông báo lỗi
     * @param <T>     Kiểu dữ liệu
     * @return ApiResponse object
     */
    protected <T> ApiResponse<T> buildErrorResponse(String message) {
        log.error("Error action: {}", message);
        return ApiResponse.error(message);
    }

    /**
     * Tạo phản hồi lỗi kèm theo dữ liệu (nếu cần trả về dữ liệu lỗi chi tiết).
     * Ví dụ: Trả về danh sách các trường bị invalid.
     *
     * @param message Thông báo lỗi
     * @param data    Dữ liệu lỗi chi tiết
     * @param code    Mã lỗi
     * @param <T>     Kiểu dữ liệu
     * @return ApiResponse object
     */
    protected <T> ApiResponse<T> buildErrorResponse(String message, T data, String code) {
        log.error("Error action with data: {} - Code: {}", message, code);
        return ApiResponse.error(message, data, code);
    }
}