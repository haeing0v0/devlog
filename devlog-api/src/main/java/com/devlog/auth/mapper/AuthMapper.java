package com.devlog.auth.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.devlog.auth.dto.SignupRequest;
import com.devlog.auth.dto.User;

@Mapper
public interface AuthMapper {

	int signup(SignupRequest request); //회원가입
	int countByLoginId(String loginId); //아이디 중복 확인
	int countByNickname(String nickname); //닉네임 중복 확인
	User findByLoginId(String loginId); //아이디로 사용자 조회
	User findById(Long userId); //사용자 ID로 조회
}
