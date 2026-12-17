package com.devlog.admin.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.devlog.admin.dto.AdminCommentResponse;
import com.devlog.admin.dto.AdminPostResponse;
import com.devlog.admin.dto.AdminUserResponse;

@Mapper
public interface AdminMapper {

    long countUsers(); //전체 회원 수
    long countPosts(); //전체 게시글 수
    long countComments(); //전체 댓글 수
    List<AdminUserResponse> findUsers(@Param("keyword") String keyword); //회원 목록
    int updateUserRole(@Param("userId") Long userId, @Param("role") String role); //회원 권한 변경
    List<AdminPostResponse> findPosts(@Param("keyword") String keyword); //게시글 목록
    int deletePost(@Param("postId") Long postId); //관리자 게시물 삭제 
    List<AdminCommentResponse> findComments(@Param("keyword") String keyword); //댓글 목록
    int deleteComment(@Param("commentId") Long commentId); //관리자 댓글 삭제
    List<AdminUserResponse> findRecentUsers(); //최근 가입 회원
    List<AdminPostResponse> findRecentPosts(); //최근 게시물
    
}