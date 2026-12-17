import client from './client';

// 회원가입
export const signup = form => client.post('/auth/signup', form);

// 로그인
export const login = form => client.post('/auth/login', form);

// 현재 로그인 사용자 조회
export const getMe = () => client.get('/auth/me');

// 로그아웃
export const logout = () => client.post('/auth/logout');
