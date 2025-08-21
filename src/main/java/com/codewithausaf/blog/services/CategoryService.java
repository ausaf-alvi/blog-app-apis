package com.codewithausaf.blog.services;

import com.codewithausaf.blog.payloads.CategoryDto;

import java.util.List;

public interface CategoryService {

    //Create
    public CategoryDto createCategory(CategoryDto categoryDto);

    //Update
    public CategoryDto updateCategory(CategoryDto newCategoryDto, Integer CategoryId);

    //delete
    public void deleteCategory(Integer CategoryId);

    //GET
    public CategoryDto getCategory(Integer CategoryId);

    //getAll
    public List<CategoryDto> getCategories();



}
