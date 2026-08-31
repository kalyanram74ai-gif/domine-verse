package com.domainverse.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IdNameDto {
    private Long id;
    private String name;
    private String code;
    private String status;

    public static IdNameDto of(Long id, String name) {
        return IdNameDto.builder().id(id).name(name).build();
    }

    public static IdNameDto of(Long id, String name, String code) {
        return IdNameDto.builder().id(id).name(name).code(code).build();
    }
}
