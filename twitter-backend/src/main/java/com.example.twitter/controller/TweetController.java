package com.example.twitter.controller;

import com.example.twitter.dto.request.TweetPatchRequestDto;
import com.example.twitter.dto.request.TweetRequestDto;
import com.example.twitter.dto.response.TweetResponseDto;
import com.example.twitter.entity.User;
import com.example.twitter.service.TweetService;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tweets")
@RequiredArgsConstructor
public class TweetController {

    @Autowired
    private final TweetService tweetService;

    @GetMapping("/all")
    public List<TweetResponseDto> getAllTweets(@AuthenticationPrincipal User user){
        return tweetService.getAllTweets(user);
    }

    @GetMapping
    public List<TweetResponseDto> getAllTweetsOfUser(@AuthenticationPrincipal User user) {
        return tweetService.getAllTweetsOfUser(user);
    }

    @GetMapping("/{id}")
    public TweetResponseDto getTweetById(@Positive @PathVariable("id") Long id,
                                         @AuthenticationPrincipal User user) {
        return tweetService.getTweetById(id, user);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TweetResponseDto createTweet(@AuthenticationPrincipal User user,
                                        @Validated @RequestBody TweetRequestDto tweetRequestDto) {
        return tweetService.createTweet(user.getId(), tweetRequestDto);
    }

    @PutMapping("/{tweetId}")
    public TweetResponseDto createOrReplaceTweet(@AuthenticationPrincipal User user,
                                     @Positive @PathVariable("tweetId") Long tweetId,
                                     @Validated @RequestBody TweetRequestDto tweetRequestDto) {
        return tweetService.createOrReplaceTweet(user.getId(), tweetId, tweetRequestDto);
    }

    @PatchMapping("/{tweetId}")
    public TweetResponseDto updateTweet(@AuthenticationPrincipal User user,
                                       @Positive @PathVariable("tweetId") Long tweetId,
                                       @Validated @RequestBody TweetPatchRequestDto tweetPatchRequestDto) {
        return tweetService.updateTweet(user.getId(), tweetId, tweetPatchRequestDto);
    }

    @DeleteMapping("/{tweetId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTweet(@Positive @PathVariable("tweetId") Long tweetId,
                            @AuthenticationPrincipal User user){
        tweetService.deleteTweet(tweetId, user.getId());
    }
}