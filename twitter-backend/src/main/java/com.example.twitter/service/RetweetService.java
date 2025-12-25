package com.example.twitter.service;

public interface RetweetService {
    void retweet(Long userId, Long tweetId);
    void deleteRetweet(Long userId, Long tweetId);
}
