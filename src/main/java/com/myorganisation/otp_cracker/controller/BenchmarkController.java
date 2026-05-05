package com.myorganisation.otp_cracker.controller;

import com.myorganisation.otp_cracker.dto.CrackRequestDto;
import com.myorganisation.otp_cracker.dto.CrackResponseDto;
import com.myorganisation.otp_cracker.service.BruteForceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/benchmark")
public class BenchmarkController {

    @Autowired
    private BruteForceService service;

    @PostMapping("/crack")
    public CrackResponseDto crack(@RequestBody CrackRequestDto request) throws InterruptedException {
        return service.crackOtp(
                request.getHash(),
                request.getDigits()
        );
    }
}
