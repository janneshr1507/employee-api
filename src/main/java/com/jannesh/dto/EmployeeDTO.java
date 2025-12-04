package com.jannesh.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class EmployeeDTO {
    private Long id;
    private String name;
    private String designation;
    private String email;
    private String contact;
    private long salary;
}
