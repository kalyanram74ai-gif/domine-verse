package com.domainverse.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorDetailDto {
    private String code;
    private String message;
    private String field;
    private String path;
    private LocalDateTime timestamp;
    private Map<String, String> validationErrors;

    public static ErrorDetailDto of(String code, String message) {
        return ErrorDetailDto.builder()
                .code(code)
                .message(message)
                .timestamp(LocalDateTime.now())
                .build();
    }
}
