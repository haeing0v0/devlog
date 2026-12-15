package com.devlog.auth.dto;

public class LoginResponse {

    private Long userId;
    private String loginId;
    private String nickname;

    public LoginResponse(
            Long userId,
            String loginId,
            String nickname) {

        this.userId = userId;
        this.loginId = loginId;
        this.nickname = nickname;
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
}