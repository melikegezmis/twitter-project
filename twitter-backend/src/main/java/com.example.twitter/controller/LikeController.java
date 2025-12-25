package com.example.twitter.controller;

import com.example.twitter.entity.User;
import com.example.twitter.service.LikeService;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/likes")
@RequiredArgsConstructor
public class LikeController {

    @Autowired
    private LikeService likeService;

    @PostMapping("/tweets/{tweetId}")
    @ResponseStatus(HttpStatus.CREATED)
    public void like(@AuthenticationPrincipal User user,
                     @Positive @PathVariable("tweetId") Long tweetId){
        likeService.likeTweet(user.getId(), tweetId);
    }

    @DeleteMapping("/tweets/{tweetId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void dislike(@AuthenticationPrincipal User user,
                        @Positive @PathVariable("tweetId") Long tweetId){
        likeService.dislikeTweet(user.getId(), tweetId);
    }
}
