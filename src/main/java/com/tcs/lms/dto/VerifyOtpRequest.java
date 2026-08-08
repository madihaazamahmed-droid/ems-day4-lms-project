package com.tcs.lms.dto;

import lombok.Data;

@Data
public class VerifyOtpRequest {
	private String email;
	private String otp;
}
