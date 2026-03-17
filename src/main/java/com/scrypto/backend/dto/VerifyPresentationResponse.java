package com.scrypto.backend.dto;

public class VerifyPresentationResponse {

    private boolean success;
    private String token;
    private String membershipRole;
    private String message;

    public VerifyPresentationResponse() {}

    public VerifyPresentationResponse(boolean success, String token, String membershipRole, String message) {
        this.success = success;
        this.token = token;
        this.membershipRole = membershipRole;
        this.message = message;
    }

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getMembershipRole() { return membershipRole; }
    public void setMembershipRole(String membershipRole) { this.membershipRole = membershipRole; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; } // ✅ 추가
}