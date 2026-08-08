# LMS - Library Management System

A Spring Boot project for member registration with email-based OTP verification, built the same way as the earlier `ems` project.

## Stack
- Spring Boot 4.1.0 (Java 21)
- Spring Data JPA + MySQL
- Spring Validation
- Spring Mail (Gmail SMTP) for sending OTP emails
- Lombok

## Package structure
```
com.tcs.lms
├── controller   -> MemberController (REST endpoints)
├── dto          -> RegisterRequest, VerifyOtpRequest
├── entity       -> Member
├── repository   -> MemberRepository
├── service      -> MemberService (registration), OtpService (verification)
└── util         -> EmailService, OtpGenerator
```

## Endpoints
| Method | Path                    | Body                                   | Description                          |
|--------|--------------------------|-----------------------------------------|---------------------------------------|
| POST   | `/members/register`     | `{ "name", "email", "password" }`      | Registers a member, emails a 6-digit OTP |
| POST   | `/members/verify-otp`   | `{ "email", "otp" }`                   | Verifies the OTP within 5 minutes     |

## Setup
1. Create a MySQL database (or let `createDatabaseIfNotExist=true` create `librarydb` for you).
2. Update `src/main/resources/application.properties`:
   - `spring.datasource.username` / `spring.datasource.password`
   - `spring.mail.username` / `spring.mail.password` (use a Gmail **App Password**, not your normal password)
3. Run:
   ```bash
   mvn spring-boot:run
   ```
4. App starts on `http://localhost:8084`.

## Notes
- Same OTP flow as `ems`: on register, a 6-digit OTP is generated and emailed, valid for 5 minutes; `/verify-otp` checks correctness and expiry, then marks the member as verified.
- Passwords are stored as plain text in this base version (same as the reference project) — for real use, hash them (e.g. with `BCryptPasswordEncoder`) before persisting.
- Rename `librarydb`, the port, or the package again if you want to spin this into yet another domain (e.g. `hms` for Hospital, `sms` for Student).
