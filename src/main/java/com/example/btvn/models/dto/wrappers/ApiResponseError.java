package com.example.btvn.models.dto.wrappers;

import java.time.LocalDateTime;

public record ApiResponseError<T>(
        LocalDateTime timestamp,
        int status,
        String error,
        T message,
        String path
) {
}
