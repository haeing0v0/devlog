import client from './client';

// 댓글 목록 조회
export const getComments = postId => client.get(`/posts/${postId}/comments`);

// 댓글 작성
export const createComment = (postId, form) =>
  client.post(`/posts/${postId}/comments`, form);

// 댓글 수정
export const updateComment = (commentId, form) =>
  client.put(`/comments/${commentId}`, form);

// 댓글 삭제
export const deleteComment = commentId =>
  client.delete(`/comments/${commentId}`);
