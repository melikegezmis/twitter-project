package com.example.twitter.service;

import com.example.twitter.entity.Retweet;
import com.example.twitter.entity.Tweet;
import com.example.twitter.entity.User;
import com.example.twitter.exceptions.RetweetNotFoundException;
import com.example.twitter.exceptions.TweetNotFoundException;
import com.example.twitter.exceptions.UserNotFoundException;
import com.example.twitter.repository.RetweetRepository;
import com.example.twitter.repository.TweetRepository;
import com.example.twitter.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RetweetServiceImpl implements RetweetService{

    @Autowired
    private final RetweetRepository retweetRepository;
    @Autowired
    private final UserRepository userRepository;
    @Autowired
    private final TweetRepository tweetRepository;

    @Override
    public void retweet(Long userId, Long tweetId) {
        if (retweetRepository.existsByUserIdAndTweetId(userId, tweetId)) {
            throw new RuntimeException("Bu tweet zaten Retweet edilmiş!");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("Kullanıcı bulunamadı, user id : " + userId));

        Tweet tweet = tweetRepository.findById(tweetId)
                .orElseThrow(() -> new TweetNotFoundException("Tweet bulunamadı, tweet id : " + tweetId));

        Retweet retweet = new Retweet();
        retweet.setUser(user);
        retweet.setTweet(tweet);

        retweetRepository.save(retweet);

        user.addRetweet(retweet);
        tweet.addRetweet(retweet);

    }

    @Override
    public void deleteRetweet(Long userId, Long tweetId) {
        Optional<Retweet> optionalRetweet = retweetRepository.findByUserIdAndTweetId(userId, tweetId);

        if(optionalRetweet.isPresent()){
            Retweet retweet = optionalRetweet.get();
            User user = retweet.getUser();
            Tweet tweet = retweet.getTweet();

            user.removeRetweet(retweet);
            tweet.removeRetweet(retweet);

            retweetRepository.delete(retweet);
        } else {
            throw new RetweetNotFoundException("Retweet bulunamadı, User Id : " + userId
                    + ", Tweet Id : " + tweetId);
        }


    }
}
