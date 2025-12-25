package com.example.twitter.mapper;

import com.example.twitter.dto.request.CommentPatchRequestDto;
import com.example.twitter.dto.request.CommentRequestDto;
import com.example.twitter.dto.response.CommentResponseDto;
import com.example.twitter.entity.Comment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CommentMapper {

    public Comment toEntity(CommentRequestDto commentRequestDto){
        Comment comment = new Comment();
        comment.setContent(commentRequestDto.content());

        return comment;
    }

    public CommentResponseDto toResponseDto(Comment comment){
        return new CommentResponseDto(
                comment.getId(),
                comment.getContent(),
                comment.getCreateDate(),
                comment.getUser().getId(),
                comment.getUser().getUsername()
        );
    }

    public void updateEntity(Comment commentToUpdate, CommentPatchRequestDto commentPatchRequestDto){
        if(commentPatchRequestDto.content() != null)
            commentToUpdate.setContent(commentPatchRequestDto.content());
    }
}
