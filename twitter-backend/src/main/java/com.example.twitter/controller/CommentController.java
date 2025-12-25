package com.example.twitter.controller;

import com.example.twitter.dto.request.CommentRequestDto;
import com.example.twitter.dto.response.CommentResponseDto;
import com.example.twitter.entity.User;
import com.example.twitter.service.CommentService;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comments")
@RequiredArgsConstructor
public class CommentController {

    @Autowired
    private final CommentService commentService;


    @GetMapping("/tweets/{tweetId}")
    public List<CommentResponseDto> getAllCommentsOfTweet(@Positive @PathVariable("tweetId") Long tweetId){
        return commentService.getAllCommentsOfTweet(tweetId);
    }



    @PostMapping("/tweets/{tweetId}")
    @ResponseStatus(HttpStatus.CREATED)
    public CommentResponseDto addComment(@AuthenticationPrincipal User user,
                                         @Positive @PathVariable("tweetId") Long tweetId,
                                         @Validated @RequestBody CommentRequestDto commentRequestDto){
        return commentService.addComment(user.getId(), tweetId, commentRequestDto);
    }



    @DeleteMapping("/{commentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteComment(@Positive @PathVariable("commentId") Long commentId,
                              @AuthenticationPrincipal User user){
        commentService.deleteComment(commentId, user.getId());
    }



    @PutMapping("/{commentId}")
    public CommentResponseDto createOrReplaceComment(@AuthenticationPrincipal User user,
                                            @Positive @PathVariable("commentId") Long commentId,
                                            @Validated @RequestBody CommentRequestDto commentRequestDto){
        return commentService.createOrReplaceComment(user.getId(), commentId, commentRequestDto);
    }

}
