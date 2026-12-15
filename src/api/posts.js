import axios from 'axios';

// 게시글 전체 조회
export const getPosts = async () => {
  const response = await axios.get('/api/posts');
  return response.data;
};

// 게시글 상세 조회
export const getPost = async id => {
  const response = await axios.get(`/api/posts/${id}`);
  return response.data;
};

// 게시글 등록
export const createPost = async form => {
  const response = await axios.post('/api/posts', form);
  return response.data;
};

// 게시글 수정
export const updatePost = async (id, form) => {
  const response = await axios.put(`/api/posts/${id}`, form);
  return response.data;
};

// 게시글 삭제
export const deletePost = async id => {
  const response = await axios.delete(`/api/posts/${id}`);
  return response.data;
};
