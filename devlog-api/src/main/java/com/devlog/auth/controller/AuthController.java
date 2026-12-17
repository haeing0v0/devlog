package com.devlog.auth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devlog.auth.dto.LoginRequest;
import com.devlog.auth.dto.LoginResponse;
import com.devlog.auth.dto.SignupRequest;
import com.devlog.auth.dto.User;
import com.devlog.auth.service.AuthService;
import com.devlog.common.exception.UnauthorizedException;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final AuthService authService;
	
	public AuthController(AuthService authService) {
		this.authService = authService;
	}
	
	//회원가입
	@PostMapping("/signup")
	public int signup(@RequestBody SignupRequest request) {
		return authService.signup(request);
	}
	
	//로그인
	@PostMapping("/login")
	public LoginResponse login(
	        @RequestBody LoginRequest request,
	        HttpSession session) {

	    User user = authService.login(request);

	    //로그인 사용자 ID를 세션에 저장
	    session.setAttribute("userId", user.getUserId());

	    return new LoginResponse(
	            user.getUserId(),
	            user.getLoginId(),
	            user.getNickname(),
	            user.getRole()
	    );
	}
	
	//현재 로그인 사용자 조회
	@GetMapping("/me")
	public LoginResponse me(HttpSession session) {

	    Long userId = (Long) session.getAttribute("userId");

	    //로그인하지 않은 경우
	    if (userId == null) {
	        throw new UnauthorizedException("로그인이 필요합니다.");
	    }

	    User user = authService.findById(userId);

	    return new LoginResponse(
	            user.getUserId(),
	            user.getLoginId(),
	            user.getNickname(),
	            user.getRole()
	    );
	}
	
	//로그아웃
	@PostMapping("/logout")
	public void logout(HttpSession session) {
	    session.invalidate();
	}
}
