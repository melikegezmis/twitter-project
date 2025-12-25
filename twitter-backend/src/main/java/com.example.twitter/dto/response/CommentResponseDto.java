package com.example.twitter.dto.response;

import java.time.LocalDateTime;

public record CommentResponseDto(
        Long id,
        String content,
        LocalDateTime createDate,

        Long userId,
        String username
){
}
