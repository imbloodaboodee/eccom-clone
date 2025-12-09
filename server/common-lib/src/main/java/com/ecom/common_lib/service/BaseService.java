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
     * Tao phan hoi thanh cong chi voi du lieu.
     * Mac dinh message se null hoac xu ly ben trong ApiResponse.
     *
     * @param data Du lieu tra ve (Generic T)
     * @param <T>  Kieu du lieu
     * @return ApiResponse object
     */
    protected <T> ApiResponse<T> buildSuccessResponse(T data) {
        return ApiResponse.success(data);
    }

    /**
     * Tao phan hoi thanh cong voi du lieu va thong bao tuy chinh.
     *
     * @param data    Du lieu tra ve
     * @param message Thong bao thanh cong (vi du: "Create product successfully")
     * @param <T>     Kieu du lieu
     * @return ApiResponse object
     */
    protected <T> ApiResponse<T> buildSuccessResponse(T data, String message) {
        return ApiResponse.success(message, data);
    }

    /**
     * Tao phan hoi loi voi thong bao va ma loi.
     * Thuong dung khi validate logic nghiep vu that bai (nhung khong nem Exception).
     *
     * @param message Thong bao loi
     * @param code    Ma loi (vi du: "ERR_001", "400")
     * @param <T>     Kieu du lieu (thuong la null trong truong hop loi)
     * @return ApiResponse object
     */
    protected <T> ApiResponse<T> buildErrorResponse(String message, String code) {
        log.error("Error action: {} - Code: {}", message, code);
        return ApiResponse.error(message, code);
    }

    /**
     * Tao phan hoi loi chi voi thong bao.
     *
     * @param message Thong bao loi
     * @param <T>     Kiểu dữ liệu
     * @return ApiResponse object
     */
    protected <T> ApiResponse<T> buildErrorResponse(String message) {
        log.error("Error action: {}", message);
        return ApiResponse.error(message);
    }

    /**
     * Tao phan hoi loi kem theo du lieu (neu can tra ve du lieu loi chi tiet).
     * Vi du: Tra ve danh sach cac truong bi invalid.
     *
     * @param message Thong bao loi
     * @param data    Du lieu loi chi tiet
     * @param code    Ma loi
     * @param <T>     Kiểu dữ liệu
     * @return ApiResponse object
     */
    protected <T> ApiResponse<T> buildErrorResponse(String message, T data, String code) {
        log.error("Error action with data: {} - Code: {}", message, code);
        return ApiResponse.error(message, data, code);
    }
}