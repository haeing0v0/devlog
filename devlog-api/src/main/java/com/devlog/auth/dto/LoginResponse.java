package com.devlog.auth.dto;

public class LoginResponse {

    private Long userId;
    private String loginId;
    private String nickname;
    private String role;

    public LoginResponse(
            Long userId,
            String loginId,
            String nickname,
            String role) {

        this.userId = userId;
        this.loginId = loginId;
        this.nickname = nickname;
        this.role= role;
    }

    public Long getUserId() {
        return userId;
    }

    public String getLoginId() {
        return loginId;
    }

    public String getNickname() {
        return nickname;
    }
    
    public String getRole() {
    	return role;
    }
}