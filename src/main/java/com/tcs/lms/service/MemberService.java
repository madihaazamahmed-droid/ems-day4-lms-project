	package com.tcs.lms.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.tcs.lms.dto.RegisterRequest;
import com.tcs.lms.entity.Member;
import com.tcs.lms.repository.MemberRepository;
import com.tcs.lms.util.EmailService;
import com.tcs.lms.util.OtpGenerator;

@Service
public class MemberService {

    private final MemberRepository memberRepository;
    private final EmailService emailService;

    public MemberService(MemberRepository memberRepository, EmailService emailService) {
        super();
        this.memberRepository = memberRepository;
        this.emailService = emailService;
    }

    public String register(RegisterRequest registerRequest) {
        Optional<Member> om = memberRepository.findByEmail(registerRequest.getEmail());
        if (om.isPresent()) {
            return "email_id already exists";
        } else {
            Member member = new Member();
            member.setName(registerRequest.getName());
            member.setEmail(registerRequest.getEmail());
            member.setPassword(registerRequest.getPassword());
            member.setRole("MEMBER_ROLE");
            member.setVerified(false);

            String otp = OtpGenerator.generateOtp();
            member.setOtp(otp);
            member.setOtpexpirytime(LocalDateTime.now().plusMinutes(5));

            memberRepository.save(member);

            emailService.sendOtp(registerRequest.getEmail(), otp);

            return "please check your email for OTP";
        }
    }
}
