package com.myorganisation.otp_cracker.dto;

import lombok.Data;

@Data
public class CrackResponseDto {
    private String otp;
    private long timeMs;
    private boolean found;

    public CrackResponseDto(String otp, long timeMs, boolean found) {
        this.otp = otp;
        this.timeMs = timeMs;
        this.found = found;
    }
}
