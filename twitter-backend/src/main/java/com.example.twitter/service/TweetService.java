package com.example.twitter.service;

import com.example.twitter.dto.request.TweetPatchRequestDto;
import com.example.twitter.dto.request.TweetRequestDto;
import com.example.twitter.dto.response.TweetResponseDto;
import com.example.twitter.entity.User;

import java.util.List;

public interface TweetService {

    List<TweetResponseDto> getAllTweets(User user);

    List<TweetResponseDto> getAllTweetsOfUser(User user);

    TweetResponseDto getTweetById(Long tweetId, User user);

    TweetResponseDto createTweet(Long userId, TweetRequestDto tweetRequestDto);

    TweetResponseDto createOrReplaceTweet(Long userId, Long tweetId, TweetRequestDto tweetRequestDto);

    TweetResponseDto updateTweet(Long userId, Long tweetId, TweetPatchRequestDto tweetPatchRequestDto);

    void deleteTweet(Long tweetId, Long userId);

}
