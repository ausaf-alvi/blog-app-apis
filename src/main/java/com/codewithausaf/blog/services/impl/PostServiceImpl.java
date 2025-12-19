package com.codewithausaf.blog.services.impl;

import com.codewithausaf.blog.entities.Category;
import com.codewithausaf.blog.entities.Post;
import com.codewithausaf.blog.entities.User;
import com.codewithausaf.blog.exceptions.ResourceNotFoundException;
import com.codewithausaf.blog.payloads.PostDto;
import com.codewithausaf.blog.payloads.PostResponse;
import com.codewithausaf.blog.repositories.CategoryRepo;
import com.codewithausaf.blog.repositories.PostRepo;
import com.codewithausaf.blog.repositories.UserRepo;
import com.codewithausaf.blog.services.PostService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostRepo postRepo;

    @Autowired
    ModelMapper modelMapper;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private CategoryRepo categoryRepo;

    @Override
    public PostDto createPost(PostDto postDto, Integer userId, Integer categoryId) {
        User user=this.userRepo.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User","User Resource not found with user ID",userId));
        Category category=this.categoryRepo.findById(categoryId).orElseThrow(()-> new ResourceNotFoundException("Category", "category id", categoryId));
        Post post=modelMapper.map(postDto, Post.class);
        post.setImageName("default.png");
        post.setCreationDate(new Date());
        post.setCategory(category);
        post.setUser(user);
        Post newPost=this.postRepo.save(post);
        return this.modelMapper.map(newPost,PostDto.class);
    }

    @Override
    public PostDto updatePost(PostDto postDto, Integer postId) {
        Post fetchedPost=this.postRepo.findById(postId).orElseThrow(() -> new ResourceNotFoundException("Post","Post ID", postId));
        fetchedPost.setTitle(postDto.getTitle());
        fetchedPost.setContent(postDto.getContent());
        fetchedPost.setImageName(postDto.getImageName());
//        fetchedPost.setCategory(this.modelMapper.map(postDto.getCategory(),Category.class));
//        fetchedPost.setUser(this.modelMapper.map(postDto.getUser(),User.class));
        Post updatedPost=this.postRepo.save(fetchedPost);
        return this.modelMapper.map(updatedPost,PostDto.class);
    }

    @Override
    public void deletePost(Integer postId) {
        Post fetchedPost=this.postRepo.findById(postId).orElseThrow(() -> new ResourceNotFoundException("Post","Post ID", postId));
        this.postRepo.delete(fetchedPost);

    }

    @Override
    public PostResponse getAllPost(Integer pageNumber, Integer pageSize, String sortBy, String sortDir) {
        Sort sort = (("asc".equalsIgnoreCase(sortDir)))?Sort.by(sortBy).ascending():Sort.by(sortBy).descending();
        Pageable p = PageRequest.of(pageNumber,pageSize,sort);
        Page<Post> pagePosts = this.postRepo.findAll(p);
        List<PostDto> postDtos = pagePosts.stream().map((post)->this.modelMapper.map(post,PostDto.class)).collect(Collectors.toList());
        PostResponse postResponse = new PostResponse();
        postResponse.setContent(postDtos);
        postResponse.setPageNumber(pagePosts.getNumber());
        postResponse.setPageSize(pagePosts.getSize());
        postResponse.setTotalElements(pagePosts.getTotalElements());
        postResponse.setLastPage(pagePosts.isLast());
        postResponse.setTotalPages(pagePosts.getTotalPages());
        return postResponse;
    }

    @Override
    public PostDto getPostById(Integer postId) {
        Post fetchedPost = this.postRepo.findById(postId).orElseThrow(()-> new ResourceNotFoundException("Post","Post ID",postId));
        PostDto postDto = this.modelMapper.map(fetchedPost,PostDto.class);
        return postDto;
    }

    @Override
    public List<PostDto> getPostsByCategory(Integer categoryId) {
        Category cat = this.categoryRepo.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException("Category","Category ID",categoryId));
        List<Post> posts = this.postRepo.findByCategory(cat);
        List<PostDto> postDtos=posts.stream().map((post) -> this.modelMapper.map(post,PostDto.class)).collect(Collectors.toList());
        return postDtos;
    }

    @Override
    public List<PostDto> getPostsByUser(Integer userId) {
        User user = this.userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User","User ID",userId));
        List<Post> posts = this.postRepo.findByUser(user);
        List<PostDto> postDtos=posts.stream().map((post) -> this.modelMapper.map(post,PostDto.class)).collect(Collectors.toList());
        return postDtos;
    }

    @Override
    public List<PostDto> searchPosts(String keywords) {
        List<Post> posts = this.postRepo.findByTitleContaining(keywords.toLowerCase());
        List<PostDto> postDtos = posts.stream().map((post) -> this.modelMapper.map(post,PostDto.class)).collect(Collectors.toList());
        return postDtos;
    }
}
