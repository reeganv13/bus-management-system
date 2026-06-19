package com.busmanagement.common;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(
        boolean success,
        String message,
        T data,
        Object errors,
        Instant timestamp
) {

    /**
     * Creates a successful API response with payload data.
     *
     * @param message response message
     * @param data response payload
     * @param <T> payload type
     * @return successful API response
     */
    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(true, message, data, null, Instant.now());
    }

    /**
     * Creates a successful API response without payload data.
     *
     * @param message response message
     * @return successful API response
     */
    public static ApiResponse<Void> success(String message) {
        return new ApiResponse<>(true, message, null, null, Instant.now());
    }

    /**
     * Creates a failed API response.
     *
     * @param message response message
     * @param errors validation or processing errors
     * @return failed API response
     */
    public static ApiResponse<Void> failure(String message, Object errors) {
        return new ApiResponse<>(false, message, null, errors, Instant.now());
    }
}
