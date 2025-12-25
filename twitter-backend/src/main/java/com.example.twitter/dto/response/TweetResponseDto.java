package com.example.twitter.dto.response;

import java.time.LocalDateTime;

public record TweetResponseDto(
        Long id,
        String content,
        LocalDateTime createDate,

        Long userId,
        String username,

        long likeCount,
        long retweetCount,
        long commentCount,

        boolean liked,
        boolean retweeted
) {
}
