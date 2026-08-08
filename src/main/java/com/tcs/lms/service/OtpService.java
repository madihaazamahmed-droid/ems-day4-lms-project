package com.tcs.lms.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.tcs.lms.dto.VerifyOtpRequest;
import com.tcs.lms.entity.Member;
import com.tcs.lms.repository.MemberRepository;

@Service
public class OtpService {

	private MemberRepository memberRepository;

	public OtpService(MemberRepository memberRepository) {
		this.memberRepository = memberRepository;
	}

	public String verifyOtp(VerifyOtpRequest verifyOtpRequest) {
		Optional<Member> optionalMember = memberRepository.findByEmail(verifyOtpRequest.getEmail());
		if (optionalMember.isPresent()) {
			Member member = optionalMember.get();
			if (!member.getOtp().equals(verifyOtpRequest.getOtp())) {
				return "Invalid Otp";
			}

			if (LocalDateTime.now().isAfter(member.getOtpexpirytime())) {
				return "Otp Expired";
			}

			else {
				member.setVerified(true);
				member.setOtp(null);
				member.setOtpexpirytime(null);
				memberRepository.save(member); // updating existing object
				return "Otp verified Sucessfully";
			}

		} else {
			return "Member Not Found";
		}
	}

}
