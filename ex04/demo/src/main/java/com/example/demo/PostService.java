package com.example.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@RequiredArgsConstructor
@Service
public class PostService {

    private final RestClient restClient;

    public Post getPost() {
        return restClient.get() // 1. HTTP GET 메서드 지정
                .uri("/posts/2") // 2. URI 지정
                .retrieve() // 3. 요청 실행 → 응답 수신
                .body(Post.class); // 4. 응답 body를 Post로 변환
    }
}