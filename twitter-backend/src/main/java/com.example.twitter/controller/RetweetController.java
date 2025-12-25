package com.example.twitter.controller;

import com.example.twitter.entity.User;
import com.example.twitter.service.RetweetService;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/retweets")
@RequiredArgsConstructor
public class RetweetController {

    @Autowired
    private RetweetService retweetService;

    @PostMapping("/tweets/{tweetId}")
    @ResponseStatus(HttpStatus.CREATED)
    public void retweet(@AuthenticationPrincipal User user,
                        @Positive @PathVariable("tweetId") Long tweetId){
        retweetService.retweet(user.getId(), tweetId);
    }


    @DeleteMapping("/tweets/{tweetId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRetweet(@AuthenticationPrincipal User user,
                              @Positive @PathVariable("tweetId") Long tweetId){
        retweetService.deleteRetweet(user.getId(), tweetId);
    }
}
