package com.codewithausaf.blog.services.impl;

import com.codewithausaf.blog.entities.Comment;
import com.codewithausaf.blog.entities.Post;
import com.codewithausaf.blog.entities.User;
import com.codewithausaf.blog.exceptions.ResourceNotFoundException;
import com.codewithausaf.blog.payloads.CommentDto;
import com.codewithausaf.blog.repositories.CommentRepo;
import com.codewithausaf.blog.repositories.PostRepo;
import com.codewithausaf.blog.repositories.UserRepo;
import com.codewithausaf.blog.services.CommentService;
import lombok.Setter;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private PostRepo postRepo;
    @Autowired
    private CommentRepo commentRepo;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public CommentDto createComment(CommentDto commentDto, Integer postId, Integer userId) {
        Post post=this.postRepo.findById(postId).orElseThrow(()-> new ResourceNotFoundException("Post","post ID",postId));
        User user=this.userRepo.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User","user ID",userId));
        Comment comment=this.modelMapper.map(commentDto, Comment.class);
        comment.setPost(post);
        comment.setUser(user);
        Comment savedComment=commentRepo.save(comment);
        return this.modelMapper.map(savedComment,CommentDto.class);
    }


    @Override
    public void deleteComment(Integer commentID) {
        Comment com=this.commentRepo.findById(commentID).orElseThrow(()-> new ResourceNotFoundException("Comment","comment id",commentID));
        this.commentRepo.delete(com);

    }
}
