package com.example.demo.service;

import com.example.demo.payloads.CategoryDto;

import java.util.List;

public interface CategoryService {
//     for create Interface

    CategoryDto createcategory(CategoryDto categoryDto);

//    for update interface
    CategoryDto updatecategory(CategoryDto categoryDto , Integer id);

//    get single user by  id

   CategoryDto getcategoryById(Integer id);

//    get All Category

    List<CategoryDto> getAllcategory();

    CategoryDto deletecategory(Integer id);
}
