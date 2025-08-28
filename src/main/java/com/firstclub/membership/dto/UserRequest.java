package com.firstclub.membership.dto;
import jakarta.validation.constraints.NotBlank;
public class UserRequest {
    @NotBlank public String name;
    public String cohort;
}
