package com.codewithausaf.blog.payloads;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@Getter
@Setter
public class PostResponse {
    List<PostDto> content;
    int pageSize;
    int pageNumber;
    int totalPages;
    long totalElements;
    boolean isLastPage;
}
