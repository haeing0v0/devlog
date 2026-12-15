package com.devlog.post.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devlog.common.exception.UnauthorizedException;
import com.devlog.post.dto.Post;
import com.devlog.post.dto.PostRequest;
import com.devlog.post.service.PostService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/posts")
public class PostController {

	private final PostService postService;
	
	public PostController(PostService postService) {
		this.postService = postService;
	}
	
	//게시글 전체 조회
	@GetMapping
	public List<Post> findAll() {
		return postService.findAll();
	}
	
	//게시글 상세 조회
	@GetMapping("/{id}")
	public Post findById(@PathVariable("id") Long id) {
		return postService.findById(id);
	}
	
	//게시글 등록
	@PostMapping
	public int create(
	        @RequestBody PostRequest request,
	        HttpSession session) {

	    //세션에서 로그인 사용자 ID 조회
	    Long userId = (Long) session.getAttribute("userId");

	    //로그인하지 않은 경우
	    if (userId == null) {
	        throw new UnauthorizedException("로그인이 필요합니다.");
	    }

	    return postService.create(request, userId);
	}
	
	//게시글 수정
	@PutMapping("/{id}")
	public int update(
	        @PathVariable("id") Long id,
	        @RequestBody PostRequest request,
	        HttpSession session) {

	    //세션에서 로그인 사용자 ID 조회
	    Long userId = (Long) session.getAttribute("userId");

	    //로그인하지 않은 경우
	    if (userId == null) {
	        throw new UnauthorizedException("로그인이 필요합니다.");
	    }

	    return postService.update(id, request, userId);
	}
	
	//게시글 삭제
	@DeleteMapping("/{id}")
	public int delete(
	        @PathVariable("id") Long id,
	        HttpSession session) {

	    //세션에서 로그인 사용자 ID 조회
	    Long userId = (Long) session.getAttribute("userId");

	    //로그인하지 않은 경우
	    if (userId == null) {
	        throw new UnauthorizedException("로그인이 필요합니다.");
	    }

	    return postService.delete(id, userId);
	}
}
