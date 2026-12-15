package com.devlog.comment.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.devlog.comment.dto.Comment;

@Mapper
public interface CommentMapper {

    List<Comment> findByPostId(Long postId); //게시글의 댓글 목록 조회
    Comment findById(Long commentId); //댓글 단건 조회
    int insert(Comment comment); //댓글 작성
    int update(Comment comment); //댓글 수정
    int delete(Long commentId); //댓글 삭제
}