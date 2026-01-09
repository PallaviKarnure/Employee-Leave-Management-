package com.example.ELMS.exception;

public class CustomException extends RuntimeException {

    private final String errorCode;
    private final int httpStatus;

    // 🔹 Base constructor
    public CustomException(String message, String errorCode, int httpStatus) {
        super(message);
        this.errorCode = errorCode;
        this.httpStatus = httpStatus;
    }

    // 🔹 Constructor chaining (default 500)
    public CustomException(String message) {
        this(message, "ELMS_500", 500);
    }

    public String getErrorCode() {
        return errorCode;
    }

    public int getHttpStatus() {
        return httpStatus;
    }

    @Override
    public String toString() {
        return "CustomException{" +
                "errorCode='" + errorCode + '\'' +
                ", httpStatus=" + httpStatus +
                ", message='" + getMessage() + '\'' +
                '}';
    }

    /* ================= Factory methods ================= */

    public static CustomException badRequest(String message) {
        return new CustomException(message, "ELMS_400", 400);
    }

    public static CustomException unauthorized(String message) {
        return new CustomException(message, "ELMS_401", 401);
    }

    public static CustomException forbidden(String message) {
        return new CustomException(message, "ELMS_403", 403);
    }

    public static CustomException notFound(String message) {
        return new CustomException(message, "ELMS_404", 404);
    }

    public static CustomException conflict(String message) {
        return new CustomException(message, "ELMS_409", 409);
    }

    public static CustomException internalError(String message) {
        return new CustomException(message, "ELMS_500", 500);
    }
}
