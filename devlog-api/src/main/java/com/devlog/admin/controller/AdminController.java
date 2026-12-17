package com.devlog.admin.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.devlog.admin.dto.AdminCommentResponse;
import com.devlog.admin.dto.AdminDashboardResponse;
import com.devlog.admin.dto.AdminPostResponse;
import com.devlog.admin.dto.AdminUserResponse;
import com.devlog.admin.dto.AdminUserRoleRequest;
import com.devlog.admin.service.AdminService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(
            AdminService adminService) {

        this.adminService = adminService;
    }

    // 관리자 대시보드
    @GetMapping("/dashboard")
    public AdminDashboardResponse dashboard(
            HttpSession session) {

        Long userId =
                (Long) session.getAttribute("userId");

        return adminService.getDashboard(userId);
    }

    // 회원 목록
    @GetMapping("/users")
    public List<AdminUserResponse> users(
            @RequestParam(
                    name = "keyword",
                    required = false,
                    defaultValue = ""
            ) String keyword,
            HttpSession session) {

        Long userId =
                (Long) session.getAttribute("userId");

        return adminService.getUsers(
                userId,
                keyword
        );
    }

    // 회원 권한 변경
    @PatchMapping("/users/{userId}/role")
    public void updateUserRole(
            @PathVariable("userId") Long userId,
            @RequestBody AdminUserRoleRequest request,
            HttpSession session) {

        Long adminUserId =
                (Long) session.getAttribute("userId");

        adminService.updateUserRole(
                adminUserId,
                userId,
                request.getRole()
        );
    }

    // 게시글 목록
    @GetMapping("/posts")
    public List<AdminPostResponse> posts(
            @RequestParam(
                    name = "keyword",
                    required = false,
                    defaultValue = ""
            ) String keyword,
            HttpSession session) {

        Long userId =
                (Long) session.getAttribute("userId");

        return adminService.getPosts(
                userId,
                keyword
        );
    }

    // 관리자 게시글 삭제
    @DeleteMapping("/posts/{postId}")
    public void deletePost(
            @PathVariable("postId") Long postId,
            HttpSession session) {

        Long userId =
                (Long) session.getAttribute("userId");

        adminService.deletePost(
                userId,
                postId
        );
    }

    // 댓글 목록
    @GetMapping("/comments")
    public List<AdminCommentResponse> comments(
            @RequestParam(
                    name = "keyword",
                    required = false,
                    defaultValue = ""
            ) String keyword,
            HttpSession session) {

        Long userId =
                (Long) session.getAttribute("userId");

        return adminService.getComments(
                userId,
                keyword
        );
    }

    // 관리자 댓글 삭제
    @DeleteMapping("/comments/{commentId}")
    public void deleteComment(
            @PathVariable("commentId") Long commentId,
            HttpSession session) {

        Long userId =
                (Long) session.getAttribute("userId");

        adminService.deleteComment(
                userId,
                commentId
        );
    }
}