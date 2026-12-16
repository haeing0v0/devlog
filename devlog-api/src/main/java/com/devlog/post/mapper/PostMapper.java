package com.devlog.post.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.devlog.post.dto.Post;

@Mapper
public interface PostMapper {
	
	List<Post> findAll(); //게시글 전체 조회
	Post findById(Long postId); //게시글 상세 조회
	List<Post> search(@Param("keyword") String keyword); //게시글 검색
	int insert(Post post); //게시글 등록
	int update(Post post); //게시글 수정
	int delete(Long postId); //게시글 삭제
	int increaseViews(Long postId); //조회수 증가
}
