package com.axs.readycash.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserRequestDTO {
    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "NRIC is required")
    @Size(min = 9, max = 9, message = "NRIC must be 9 characters")
    @Pattern(regexp = "^[STFG]\\d{7}[A-Z]$", message = "NRIC format invalid")
    private String nric;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNric() {
        return nric;
    }

    public void setNric(String nric) {
        this.nric = nric;
    }
}
