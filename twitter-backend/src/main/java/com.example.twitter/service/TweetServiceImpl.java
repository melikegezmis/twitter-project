package com.example.twitter.service;

import com.example.twitter.dto.request.TweetPatchRequestDto;
import com.example.twitter.dto.request.TweetRequestDto;
import com.example.twitter.dto.response.TweetResponseDto;
import com.example.twitter.entity.Tweet;
import com.example.twitter.entity.User;
import com.example.twitter.exceptions.TweetNotFoundException;
import com.example.twitter.exceptions.TwitterException;
import com.example.twitter.exceptions.UserNotFoundException;
import com.example.twitter.mapper.TweetMapper;
import com.example.twitter.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TweetServiceImpl implements TweetService{

    @Autowired
    private final TweetRepository tweetRepository;
    @Autowired
    private final UserRepository userRepository;
    @Autowired
    private final TweetMapper tweetMapper;


    @Override
    public List<TweetResponseDto> getAllTweets(User user) {
        return tweetRepository
                .findAll()
                .stream()
                .map(tweet -> tweetMapper.toResponseDto(tweet, user))
                .toList();
    }


    @Override
    public List<TweetResponseDto> getAllTweetsOfUser(User user) {

            return tweetRepository
                    .findByUserId(user.getId())
                    .stream()
                    .map(tweet -> tweetMapper.toResponseDto(tweet, user))
                    .toList();
    }




    @Override
    public TweetResponseDto getTweetById(Long tweetId, User user) {
        Optional<Tweet> optionalTweet = tweetRepository.findById(tweetId);

        if(optionalTweet.isPresent()){
            Tweet tweet = optionalTweet.get();

            return tweetMapper.toResponseDto(tweet, user);
        }

        throw new TweetNotFoundException("Tweet bulunamadı, id : " + tweetId);
    }





    @Override
    public TweetResponseDto createTweet(Long userId, TweetRequestDto tweetRequestDto) {

        Optional<User> optionalUser = userRepository.findById(userId);

        if(optionalUser.isPresent()){
            Tweet tweet = tweetMapper.toEntity(tweetRequestDto);
            tweet.setCreateDate(LocalDateTime.now());
            tweet.setUser(optionalUser.get());

            tweet = tweetRepository.save(tweet);

            return tweetMapper.toResponseDto(tweet, optionalUser.get());
        }

        throw new UserNotFoundException("Kullanıcı bulunamadı, id : " + userId);

    }





    @Override
    public TweetResponseDto createOrReplaceTweet(Long userId, Long tweetId, TweetRequestDto tweetRequestDto) {

        Optional<User> optionalUser = userRepository.findById(userId);

        Tweet tweet = tweetRepository.findById(tweetId)
                .orElseThrow(() ->
                        new TweetNotFoundException("Tweet bulunamadı, id : " + tweetId));

        if (!tweet.getUser().getId().equals(userId)) {
            throw new TwitterException("Bu tweet bu kullanıcıya ait değil", HttpStatus.BAD_REQUEST);
        }

        tweet.setContent(tweetRequestDto.content());

        tweetRepository.save(tweet);

        return tweetMapper.toResponseDto(tweet, optionalUser.get());
    }





    @Override
    public TweetResponseDto updateTweet(Long userId, Long tweetId, TweetPatchRequestDto tweetPatchRequestDto) {

        Optional<User> optionalUser = userRepository.findById(userId);

        Tweet tweetToUpdate = tweetRepository
                .findById(tweetId)
                .orElseThrow(() -> new TweetNotFoundException("Tweet bulunamadı, id : " + tweetId));

        if (!tweetToUpdate.getUser().getId().equals(userId)) {
            throw new TwitterException("Bu tweet bu kullanıcıya ait değil", HttpStatus.BAD_REQUEST);
        }

        tweetMapper.updateEntity(tweetToUpdate, tweetPatchRequestDto);

        tweetRepository.save(tweetToUpdate);

        return tweetMapper.toResponseDto(tweetToUpdate, optionalUser.get());
    }




    @Override
    public void deleteTweet(Long tweetId, Long userId) {
        Optional<User> optionalUser = userRepository.findById(userId);
        Optional<Tweet> optionalTweet = tweetRepository.findById(tweetId);

        if(optionalUser.isPresent()){
            if( optionalTweet.isPresent()){
                User user = optionalUser.get();
                Tweet tweet = optionalTweet.get();

                if (tweet.getUser().getId().equals(user.getId())) {
                    user.removeTweet(tweet);
                    tweetRepository.deleteById(tweetId);
                } else{
                    throw new TwitterException("Bu tweet bu kullanıcıya ait değil", HttpStatus.BAD_REQUEST);
                }
            } else {
                throw new TweetNotFoundException("Tweet bulunamadı, tweet id : " + tweetId);
            }
        } else {
            throw new UserNotFoundException("Kullanıcı bulunamadı, user id : " + userId);
        }
    }
}
