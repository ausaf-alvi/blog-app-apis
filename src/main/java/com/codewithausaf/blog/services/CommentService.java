package com.codewithausaf.blog.services;

import com.codewithausaf.blog.payloads.CommentDto;

public interface CommentService {
    CommentDto createComment(CommentDto commentDto, Integer postId, Integer userId);
    void deleteComment(Integer commentID);
}
