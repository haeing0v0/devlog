import client from './client';

// 게시글 전체 조회
export const getPosts = () => client.get('/posts');

// 게시글 상세 조회
export const getPost = id => client.get(`/posts/${id}`);

// 게시글 등록
export const createPost = form => client.post('/posts', form);

// 게시글 수정
export const updatePost = (id, form) => client.put(`/posts/${id}`, form);

// 게시글 삭제
export const deletePost = id => client.delete(`/posts/${id}`);
