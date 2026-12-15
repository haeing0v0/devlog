package com.devlog.post.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.devlog.common.exception.ForbiddenException;
import com.devlog.common.exception.NotFoundException;
import com.devlog.post.dto.Post;
import com.devlog.post.dto.PostRequest;
import com.devlog.post.mapper.PostMapper;

@Service
public class PostService {
	
	private final PostMapper postMapper;
	
	public PostService(PostMapper postMapper) {
		this.postMapper = postMapper;
	}
	
	//게시글 전체 조회
	public List<Post> findAll() {
		return postMapper.findAll();
	}
	
	//게시글 상세 조회
	public Post findById(Long postId) {

	    //게시글 존재 여부 확인
	    Post post = postMapper.findById(postId);

	    if (post == null) {
	        throw new NotFoundException(
	                "존재하지 않는 게시글입니다."
	        );
	    }

	    //조회수 증가
	    postMapper.increaseViews(postId);

	    //조회수 증가 후 다시 조회
	    return postMapper.findById(postId);
	}
	
	//게시글 등록
	public int create(PostRequest request, Long userId) {
	    Post post = new Post();

	    //로그인 사용자 ID
	    post.setUserId(userId);

	    post.setCategory(request.getCategory());
	    post.setTitle(request.getTitle());
	    post.setContent(request.getContent());

	    return postMapper.insert(post);
	}
	
	//게시글 수정
	public int update(
	        Long postId,
	        PostRequest request,
	        Long userId) {

	    //게시글 조회
	    Post existingPost = postMapper.findById(postId);

	    //존재하지 않는 게시글
	    if (existingPost == null) {
	        throw new NotFoundException("존재하지 않는 게시글입니다.");
	    }

	    //작성자 확인
	    if (!existingPost.getUserId().equals(userId)) {
	        throw new ForbiddenException("게시글 수정 권한이 없습니다.");
	    }

	    Post post = new Post();

	    post.setPostId(postId);
	    post.setCategory(request.getCategory());
	    post.setTitle(request.getTitle());
	    post.setContent(request.getContent());

	    return postMapper.update(post);
	}
	
	//게시글 삭제
	public int delete(Long postId, Long userId) {

	    //게시글 조회
	    Post post = postMapper.findById(postId);

	    //존재하지 않는 게시글
	    if (post == null) {
	        throw new NotFoundException("존재하지 않는 게시글입니다.");
	    }

	    //작성자 확인
	    if (!post.getUserId().equals(userId)) {
	        throw new ForbiddenException("게시글 삭제 권한이 없습니다.");
	    }

	    return postMapper.delete(postId);
	}
}
