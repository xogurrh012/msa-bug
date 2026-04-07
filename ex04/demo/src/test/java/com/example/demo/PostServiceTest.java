package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import tools.jackson.databind.ObjectMapper;

@SpringBootTest
public class PostServiceTest {

	@Autowired
	private PostService postService;

	@Test
	public void getPost_test() {
		Post post = postService.getPost();
		System.out.println(post);
	}
}