package com.janseva.janseva.dto;

import lombok.Data;

@Data
public class ComplaintRequest {
    private String title;
    private String description;
    private String location;
    private Long categoryId;
}
