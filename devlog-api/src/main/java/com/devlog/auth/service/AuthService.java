package com.devlog.auth.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.devlog.auth.dto.LoginRequest;
import com.devlog.auth.dto.SignupRequest;
import com.devlog.auth.dto.User;
import com.devlog.auth.mapper.AuthMapper;

@Service
public class AuthService {

	private final AuthMapper authMapper;
	private final BCryptPasswordEncoder passwordEncoder;
	
	public AuthService(AuthMapper authMapper, BCryptPasswordEncoder passwordEncoder) {
		this.authMapper = authMapper;
		this.passwordEncoder = passwordEncoder;
	}
	
	//회원가입
	public int signup(SignupRequest request) {
		//아이디 중복 확인
		if (authMapper.countByLoginId(request.getLoginId()) > 0) {
			throw new IllegalArgumentException("이미 사용 중인 아이디입니다.");
		}
		
		//닉네임 중복 확인
		if (authMapper.countByNickname(request.getNickname()) > 0) {
			throw new IllegalArgumentException("이미 사용 중인 닉네임입니다.");
		}
		
		//비밀번호 암호화
		String encodedPassword = passwordEncoder.encode(request.getPassword());
		request.setPassword(encodedPassword);
		
		return authMapper.signup(request);
	}
	
	//로그인
	public User login(LoginRequest request) {
		//아이디로 사용자 조회
		User user = authMapper.findByLoginId(request.getLoginId());
		
		//존재하지 않는 아이디
		if (user == null) {
			throw new IllegalArgumentException("아이디 또는 비밀번호가 올바르지 않습니다.");
		}
		
		//비밀번호 확인
		boolean matches = passwordEncoder.matches(
				request.getPassword(),
				user.getPassword()
		);
		
		//비밀번호 불일치
		if (!matches) {
			throw new IllegalArgumentException("아이디 또는 비밀번호가 올바르지 않습니다.");
		}
		
		return user;
	}
	
	//현재 로그인 사용자 조회
	public User findById(Long userId) {
	    return authMapper.findById(userId);
	}
}
