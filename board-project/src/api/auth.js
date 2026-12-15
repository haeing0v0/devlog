import axios from 'axios';

// 회원가입
export const signup = async form => {
  const response = await axios.post('/api/auth/signup', form);
  return response.data;
};

// 로그인
export const login = async form => {
  const response = await axios.post('/api/auth/login', form);
  return response.data;
};

// 현재 로그인 사용자 조회
export const getMe = async () => {
  const response = await axios.get('/api/auth/me');
  return response.data;
};

// 로그아웃
export const logout = async () => {
  const response = await axios.post('/api/auth/logout');
  return response.data;
};
