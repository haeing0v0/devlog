import axios from 'axios';

// 댓글 목록 조회
export const getComments = async postId => {
  const response = await axios.get(`/api/posts/${postId}/comments`);

  return response.data;
};

// 댓글 작성
export const createComment = async (postId, form) => {
  const response = await axios.post(`/api/posts/${postId}/comments`, form);

  return response.data;
};

// 댓글 수정
export const updateComment = async (commentId, form) => {
  const response = await axios.put(`/api/comments/${commentId}`, form);

  return response.data;
};

// 댓글 삭제
export const deleteComment = async commentId => {
  const response = await axios.delete(`/api/comments/${commentId}`);

  return response.data;
};
