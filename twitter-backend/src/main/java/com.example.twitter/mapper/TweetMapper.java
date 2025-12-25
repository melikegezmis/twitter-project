package com.example.twitter.mapper;

import com.example.twitter.dto.request.TweetPatchRequestDto;
import com.example.twitter.dto.request.TweetRequestDto;
import com.example.twitter.dto.response.TweetResponseDto;
import com.example.twitter.entity.Tweet;
import com.example.twitter.entity.User;
import com.example.twitter.repository.CommentRepository;
import com.example.twitter.repository.LikeRepository;
import com.example.twitter.repository.RetweetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class TweetMapper {

    private final LikeRepository likeRepository;
    private final RetweetRepository retweetRepository;
    private final CommentRepository commentRepository;

    public Tweet toEntity(TweetRequestDto tweetRequestDto){
        Tweet tweet = new Tweet();

        tweet.setContent(tweetRequestDto.content());

        return tweet;
    }

    public TweetResponseDto toResponseDto(Tweet tweet, User user){
        return new TweetResponseDto(tweet.getId(),
                tweet.getContent(),
                tweet.getCreateDate(),
                tweet.getUser().getId(),
                tweet.getUser().getUsername(),
                likeRepository.countLikes(tweet.getId()),
                retweetRepository.countRetweets(tweet.getId()),
                commentRepository.countComments(tweet.getId()),
                likeRepository.existsByUserIdAndTweetId(user.getId(), tweet.getId()),
                retweetRepository.existsByUserIdAndTweetId(user.getId(), tweet.getId()));

    }

    public void updateEntity(Tweet tweetToUpdate, TweetPatchRequestDto tweetPatchRequestDto){

        if(tweetPatchRequestDto.content() != null)
            tweetToUpdate.setContent(tweetPatchRequestDto.content());

    }
}
