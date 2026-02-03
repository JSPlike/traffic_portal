package com.portal.common;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 포털 API 공통 응답 래퍼 (JSON 등에서 사용)
 */
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PortalResponse<T> {

    private boolean success;
    private String message;
    private T data;

    public static <T> PortalResponse<T> ok(T data) {
        return PortalResponse.<T>builder()
                .success(true)
                .data(data)
                .build();
    }

    public static <T> PortalResponse<T> fail(String message) {
        return PortalResponse.<T>builder()
                .success(false)
                .message(message)
                .build();
    }
}
