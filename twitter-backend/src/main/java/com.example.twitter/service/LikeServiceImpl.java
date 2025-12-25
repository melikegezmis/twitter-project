package com.example.twitter.service;

import com.example.twitter.entity.Like;
import com.example.twitter.entity.Tweet;
import com.example.twitter.entity.User;
import com.example.twitter.exceptions.LikeNotFoundException;
import com.example.twitter.exceptions.TweetNotFoundException;
import com.example.twitter.exceptions.TwitterException;
import com.example.twitter.exceptions.UserNotFoundException;
import com.example.twitter.repository.LikeRepository;
import com.example.twitter.repository.TweetRepository;
import com.example.twitter.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LikeServiceImpl implements LikeService{

    @Autowired
    private final LikeRepository likeRepository;
    @Autowired
    private final UserRepository userRepository;
    @Autowired
    private final TweetRepository tweetRepository;

    @Override
    public void likeTweet(Long userId, Long tweetId) {
        if (likeRepository.existsByUserIdAndTweetId(userId, tweetId)) {
            throw new TwitterException("Bu tweet zaten beğenilmiş!", HttpStatus.BAD_REQUEST);
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("Kullanıcı bulunamadı, user id : "+ userId));

        Tweet tweet = tweetRepository.findById(tweetId)
                .orElseThrow(() -> new TweetNotFoundException("Tweet bulunamadı, tweet id : "+ tweetId));

                Like like = new Like();
                like.setUser(user);
                like.setTweet(tweet);

                likeRepository.save(like);

                user.addLike(like);
                tweet.addLike(like);

    }

    @Override
    public void dislikeTweet(Long userId, Long tweetId) {
        Optional<Like> optionalLike = likeRepository.findByUserIdAndTweetId(userId, tweetId);

        if(optionalLike.isPresent()){
            Like like = optionalLike.get();

            User user = like.getUser();
            Tweet tweet = like.getTweet();

            user.removeLike(like);
            tweet.removeLike(like);

            likeRepository.delete(like);
        } else {
            throw new LikeNotFoundException("Like bulunamadı, User Id : " + userId
                    + ", Tweet Id : " + tweetId);
        }
    }
}
