package com.domainverse.dto;

import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SelectOptionDto {
    private String value;
    private String label;
    private String group;
    private boolean disabled;

    public static SelectOptionDto of(String value, String label) {
        return SelectOptionDto.builder().value(value).label(label).disabled(false).build();
    }

    public static List<SelectOptionDto> fromEnum(Class<? extends Enum<?>> enumClass) {
        List<SelectOptionDto> options = new ArrayList<>();
        for (Enum<?> e : enumClass.getEnumConstants()) {
            options.add(of(e.name(), e.name().replace('_', ' ')));
        }
        return options;
    }
}
