package com.example.twitter.dto.request;

import jakarta.validation.constraints.Size;

public record TweetPatchRequestDto(
        @Size(max = 300)
        String content
) {
}
