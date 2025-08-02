package com.codewithabhi.blog.services;

import java.util.List;

import com.codewithabhi.blog.payloads.PostDto;
import com.codewithabhi.blog.payloads.PostResponse;

public interface PostService {
	
	
	
	// create
	
	PostDto createPost(PostDto postDto, Integer userId, Integer categoryId);
	
	// update
	
	PostDto updatePost(PostDto postDto, Integer postId);
	
	// delete
	
	void deletePost(Integer postId);
	
	// get all posts
	
	PostResponse getAllPost(Integer pageNumber, Integer pageSize, String sortBy, String sortDir);
	
	
	// get post by id
	
	PostDto getPostById(Integer postId);
	
	
	// get all posts by category
	
	List<PostDto> getPostsByCategory(Integer categoryId);
	
	
	// get all posts by user
	
	List<PostDto> getPostsByUser(Integer userId);
	
	
	// search
	List<PostDto> searchPosts(String keyword);
	
}
