package com.reqres.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ColorUpdateRequest {
    private String name;
    private String year;
    private String color;
    private String pantoneValue;
}