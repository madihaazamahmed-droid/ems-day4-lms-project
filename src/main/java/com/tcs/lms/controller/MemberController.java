package com.tcs.lms.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.lms.dto.RegisterRequest;
import com.tcs.lms.dto.VerifyOtpRequest;
import com.tcs.lms.service.MemberService;
import com.tcs.lms.service.OtpService;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberService memberService;
    private final OtpService otpService;

    // Constructor injection for both services
    public MemberController(MemberService memberService, OtpService otpService) {
        this.memberService = memberService;
        this.otpService = otpService;
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest registerRequest) {
        return memberService.register(registerRequest);
    }

    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestBody VerifyOtpRequest verifyOtpRequest) {
        return otpService.verifyOtp(verifyOtpRequest);
    }
}
