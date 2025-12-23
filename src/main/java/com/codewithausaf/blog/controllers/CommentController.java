package com.codewithausaf.blog.controllers;

import com.codewithausaf.blog.entities.Comment;
import com.codewithausaf.blog.payloads.ApiResponse;
import com.codewithausaf.blog.payloads.CommentDto;
import com.codewithausaf.blog.services.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/")
public class CommentController {

    @Autowired
    CommentService commentService;

    @PostMapping("/post/{postId}/user/{userId}/comment")
    public ResponseEntity<CommentDto> createComment(
            @PathVariable Integer postId,
            @PathVariable Integer userId,
            @RequestBody CommentDto commentDto
            ){
        CommentDto createdComment=this.commentService.createComment(commentDto,postId,userId);
        return new ResponseEntity<CommentDto>(createdComment, HttpStatus.CREATED);
    }

    @DeleteMapping("/comment/{commentId}")
    public ApiResponse deleteComment(
            @PathVariable Integer commentId
    ){
        this.commentService.deleteComment(commentId);
        return new ApiResponse("Comment Got deleted",true, LocalDateTime.now());
    }
}
