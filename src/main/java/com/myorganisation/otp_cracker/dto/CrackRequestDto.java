package com.myorganisation.otp_cracker.dto;

import lombok.Data;

@Data
public class CrackRequestDto {
    private String hash;
    private int digits;
}
