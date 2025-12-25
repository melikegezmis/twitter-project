package com.example.twitter.service;

import com.example.twitter.dto.request.CommentRequestDto;
import com.example.twitter.dto.response.CommentResponseDto;
import com.example.twitter.entity.Comment;
import com.example.twitter.entity.Tweet;
import com.example.twitter.entity.User;
import com.example.twitter.exceptions.CommentNotFoundException;
import com.example.twitter.exceptions.TweetNotFoundException;
import com.example.twitter.exceptions.TwitterException;
import com.example.twitter.exceptions.UserNotFoundException;
import com.example.twitter.mapper.CommentMapper;
import com.example.twitter.repository.CommentRepository;
import com.example.twitter.repository.TweetRepository;
import com.example.twitter.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService{

    @Autowired
    private final CommentRepository commentRepository;
    @Autowired
    private final UserRepository userRepository;
    @Autowired
    private final TweetRepository tweetRepository;
    @Autowired
    private final CommentMapper commentMapper;


    @Override
    public List<CommentResponseDto> getAllCommentsOfTweet(Long tweetId) {
        return commentRepository
                .findByTweetId(tweetId)
                .stream()
                .map(commentMapper::toResponseDto
                ).toList();
    }

    @Override
    public CommentResponseDto addComment(Long userId, Long tweetId, CommentRequestDto commentRequestDto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("Kullanıcı bulunamadı, user id : "+ userId));

        Tweet tweet = tweetRepository.findById(tweetId)
                .orElseThrow(() -> new TweetNotFoundException("Tweet bulunamadı, tweet id : "+ tweetId));

        Comment comment = commentMapper.toEntity(commentRequestDto);
        comment.setCreateDate(LocalDateTime.now());

        comment.setUser(user);
        comment.setTweet(tweet);

        user.addComment(comment);
        tweet.addComment(comment);

        comment = commentRepository.save(comment);

        return commentMapper.toResponseDto(comment);
    }



    @Override
    public void deleteComment(Long commentId, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("Kullanıcı bulunamadı, user id : "+ userId));

        Comment comment= commentRepository.findById(commentId)
                .orElseThrow(() -> new CommentNotFoundException("Yorum bulunamadı, comment id : "+ commentId));

        if(user.getId().equals(comment.getUser().getId())
                || user.getTweets().contains(comment.getTweet())){

            Tweet tweet = comment.getTweet();

            user.removeComment(comment);
            tweet.removeComment(comment);
            commentRepository.delete(comment);
        }else {
            throw new TwitterException("Bu yorum bu kullanıcı tarafından silinemez!", HttpStatus.BAD_REQUEST);
        }
    }




    @Override
    public CommentResponseDto createOrReplaceComment(Long userId, Long commentId, CommentRequestDto commentRequestDto) {

        Comment comment= commentRepository.findById(commentId)
                .orElseThrow(() -> new CommentNotFoundException("Yorum bulunamadı, comment id : "+ commentId));

        if (!comment.getUser().getId().equals(userId)) {
            throw new TwitterException("Bu yorum bu kullanıcıya ait değil", HttpStatus.BAD_REQUEST);
        }

        comment.setContent(commentRequestDto.content());

        commentRepository.save(comment);

        return commentMapper.toResponseDto(comment);
    }
}
