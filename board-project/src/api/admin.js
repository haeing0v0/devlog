import client from './client';

// 관리자 대시보드 조회
export const getAdminDashboard = () => client.get('/admin/dashboard');

// 회원 목록 조회
export const getAdminUsers = keyword =>
  client.get('/admin/users', {
    params: {
      keyword,
    },
  });

// 회원 권한 변경
export const updateAdminUserRole = (userId, role) =>
  client.patch(`/admin/users/${userId}/role`, {
    role,
  });

// 게시글 목록 조회
export const getAdminPosts = keyword =>
  client.get('/admin/posts', {
    params: {
      keyword,
    },
  });

// 관리자 게시글 삭제
export const deleteAdminPost = postId =>
  client.delete(`/admin/posts/${postId}`);

// 댓글 목록 조회
export const getAdminComments = keyword =>
  client.get('/admin/comments', {
    params: {
      keyword,
    },
  });

// 관리자 댓글 삭제
export const deleteAdminComment = commentId =>
  client.delete(`/admin/comments/${commentId}`);
