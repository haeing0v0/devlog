package com.devlog.comment.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.devlog.comment.dto.Comment;
import com.devlog.comment.dto.CommentRequest;
import com.devlog.comment.mapper.CommentMapper;
import com.devlog.common.exception.ForbiddenException;
import com.devlog.common.exception.NotFoundException;

@Service
public class CommentService {

    private final CommentMapper commentMapper;

    public CommentService(CommentMapper commentMapper) {
        this.commentMapper = commentMapper;
    }

    //댓글 목록 조회
    public List<Comment> findByPostId(Long postId) {
        return commentMapper.findByPostId(postId);
    }

    //댓글 작성
    public int create(
            Long postId,
            CommentRequest request,
            Long userId) {

        Comment comment = new Comment();

        comment.setPostId(postId);
        comment.setUserId(userId);
        comment.setContent(request.getContent());

        return commentMapper.insert(comment);
    }

    //댓글 수정
    public int update(
            Long commentId,
            CommentRequest request,
            Long userId) {

        Comment existingComment =
                commentMapper.findById(commentId);

        //댓글 존재 여부 확인
        if (existingComment == null) {
            throw new NotFoundException(
                    "존재하지 않는 댓글입니다."
            );
        }

        //작성자 확인
        if (!existingComment.getUserId().equals(userId)) {
            throw new ForbiddenException(
                    "댓글 수정 권한이 없습니다."
            );
        }

        Comment comment = new Comment();

        comment.setCommentId(commentId);
        comment.setContent(request.getContent());

        return commentMapper.update(comment);
    }

    //댓글 삭제
    public int delete(
            Long commentId,
            Long userId) {

        Comment comment =
                commentMapper.findById(commentId);

        //댓글 존재 여부 확인
        if (comment == null) {
            throw new NotFoundException(
                    "존재하지 않는 댓글입니다."
            );
        }

        //작성자 확인
        if (!comment.getUserId().equals(userId)) {
            throw new ForbiddenException(
                    "댓글 삭제 권한이 없습니다."
            );
        }

        return commentMapper.delete(commentId);
    }
}