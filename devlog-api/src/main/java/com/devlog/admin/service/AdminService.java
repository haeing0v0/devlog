package com.devlog.admin.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.devlog.admin.dto.AdminCommentResponse;
import com.devlog.admin.dto.AdminDashboardResponse;
import com.devlog.admin.dto.AdminPostResponse;
import com.devlog.admin.dto.AdminUserResponse;
import com.devlog.admin.mapper.AdminMapper;
import com.devlog.auth.dto.User;
import com.devlog.auth.mapper.AuthMapper;
import com.devlog.common.exception.ForbiddenException;
import com.devlog.common.exception.UnauthorizedException;

@Service
public class AdminService {

    private final AuthMapper authMapper;
    private final AdminMapper adminMapper;

    public AdminService(
            AuthMapper authMapper,
            AdminMapper adminMapper) {

        this.authMapper = authMapper;
        this.adminMapper = adminMapper;
    }

    // 관리자 권한 확인
    public User checkAdmin(Long userId) {

        // 로그인하지 않은 경우
        if (userId == null) {
            throw new UnauthorizedException(
                    "로그인이 필요합니다."
            );
        }

        // 로그인 사용자 조회
        User user = authMapper.findById(userId);

        // 사용자를 찾을 수 없는 경우
        if (user == null) {
            throw new UnauthorizedException(
                    "로그인 정보를 확인할 수 없습니다."
            );
        }

        // 관리자가 아닌 경우
        if (!"ADMIN".equals(user.getRole())) {
            throw new ForbiddenException(
                    "관리자 권한이 필요합니다."
            );
        }

        return user;
    }

    //관리자 대시보드
    public AdminDashboardResponse getDashboard(
            Long userId) {

        checkAdmin(userId); //관리자 권한 확인

        //통계 조회
        long userCount = adminMapper.countUsers();

        long postCount = adminMapper.countPosts();

        long commentCount = adminMapper.countComments();

        //최근 가입 회원
        List<AdminUserResponse> recentUsers = adminMapper.findRecentUsers();

        //최근 게시글
        List<AdminPostResponse> recentPosts = adminMapper.findRecentPosts();

        return new AdminDashboardResponse(
                userCount,
                postCount,
                commentCount,
                recentUsers,
                recentPosts
        );
    }

    //회원 목록 조회
    public List<AdminUserResponse> getUsers(
            Long userId,
            String keyword) {

        checkAdmin(userId); //관리자 권한 확인

        return adminMapper.findUsers(keyword);
    }

    //회원 권한 변경
    public void updateUserRole(
            Long adminUserId,
            Long targetUserId,
            String role) {

        checkAdmin(adminUserId); //관리자 권한 확인

        //본인 권한 변경 방지
        if (adminUserId.equals(targetUserId)) {
            throw new IllegalArgumentException(
                    "본인의 관리자 권한은 변경할 수 없습니다."
            );
        }

        //허용된 권한인지 확인
        if (!"USER".equals(role)
                && !"ADMIN".equals(role)) {

            throw new IllegalArgumentException(
                    "올바르지 않은 권한입니다."
            );
        }

        int updatedCount =
                adminMapper.updateUserRole(
                        targetUserId,
                        role
                );

        if (updatedCount == 0) {
            throw new IllegalArgumentException(
                    "존재하지 않는 회원입니다."
            );
        }
    }

    //게시글 목록 조회
    public List<AdminPostResponse> getPosts(
            Long userId,
            String keyword) {

        checkAdmin(userId); //관리자 권한 확인

        return adminMapper.findPosts(keyword);
    }

    //관리자 게시글 삭제
    public void deletePost(
            Long userId,
            Long postId) {

        checkAdmin(userId); //관리자 권한 확인

        int deletedCount =
                adminMapper.deletePost(postId);

        if (deletedCount == 0) {
            throw new IllegalArgumentException(
                    "존재하지 않는 게시글입니다."
            );
        }
    }

    //댓글 목록 조회
    public List<AdminCommentResponse> getComments(
            Long userId,
            String keyword) {

        checkAdmin(userId); //관리자 권한 확인

        return adminMapper.findComments(keyword);
    }

    //관리자 댓글 삭제
    public void deleteComment(
            Long userId,
            Long commentId) {

        checkAdmin(userId); //관리자 권한 확인

        int deletedCount =
                adminMapper.deleteComment(commentId);

        if (deletedCount == 0) {
            throw new IllegalArgumentException(
                    "존재하지 않는 댓글입니다."
            );
        }
    }
}