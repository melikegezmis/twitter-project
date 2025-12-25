package com.example.twitter.service;

import com.example.twitter.dto.request.CommentRequestDto;
import com.example.twitter.dto.response.CommentResponseDto;

import java.util.List;

public interface CommentService {

    List<CommentResponseDto> getAllCommentsOfTweet(Long tweetId);

    CommentResponseDto addComment(Long userId, Long tweetId, CommentRequestDto commentRequestDto);

    void deleteComment(Long commentId, Long userId);

    CommentResponseDto createOrReplaceComment(Long userId, Long commentId, CommentRequestDto commentRequestDto);
}
