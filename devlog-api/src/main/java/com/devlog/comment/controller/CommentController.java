package com.devlog.comment.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devlog.comment.dto.Comment;
import com.devlog.comment.dto.CommentRequest;
import com.devlog.comment.service.CommentService;
import com.devlog.common.exception.UnauthorizedException;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    //댓글 목록 조회
    @GetMapping("/posts/{postId}/comments")
    public List<Comment> findByPostId(
            @PathVariable("postId") Long postId) {

        return commentService.findByPostId(postId);
    }

    //댓글 작성
    @PostMapping("/posts/{postId}/comments")
    public int create(
            @PathVariable("postId") Long postId,
            @RequestBody CommentRequest request,
            HttpSession session) {

        Long userId =
                (Long) session.getAttribute("userId");

        if (userId == null) {
            throw new UnauthorizedException(
                    "로그인이 필요합니다."
            );
        }

        return commentService.create(
                postId,
                request,
                userId
        );
    }

    //댓글 수정
    @PutMapping("/comments/{commentId}")
    public int update(
            @PathVariable("commentId") Long commentId,
            @RequestBody CommentRequest request,
            HttpSession session) {

        Long userId =
                (Long) session.getAttribute("userId");

        if (userId == null) {
            throw new UnauthorizedException(
                    "로그인이 필요합니다."
            );
        }

        return commentService.update(
                commentId,
                request,
                userId
        );
    }

    //댓글 삭제
    @DeleteMapping("/comments/{commentId}")
    public int delete(
            @PathVariable("commentId") Long commentId,
            HttpSession session) {

        Long userId =
                (Long) session.getAttribute("userId");

        if (userId == null) {
            throw new UnauthorizedException(
                    "로그인이 필요합니다."
            );
        }

        return commentService.delete(
                commentId,
                userId
        );
    }
}