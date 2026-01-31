package com.example.employee.logo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Map;


@Data
@NoArgsConstructor
@AllArgsConstructor


public class FilterStateDto {
    private long id;
    private Map<String, Object> filterState;

}
