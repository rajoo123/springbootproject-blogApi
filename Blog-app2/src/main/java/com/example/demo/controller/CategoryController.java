package com.example.demo.controller;

import com.example.demo.entity.Category;
import com.example.demo.payloads.CategoryDto;
import com.example.demo.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController
{
    @Autowired
    private CategoryService categoryService;

    @PostMapping("/create")
    ResponseEntity<CategoryDto> create(@RequestBody CategoryDto categoryDto)
    {
        CategoryDto saved  = this.categoryService.createcategory(categoryDto);

        return  new ResponseEntity<>(saved, HttpStatus.CREATED);


    }


//  for update

    @PutMapping("update/{id}")
    ResponseEntity<CategoryDto> update(@RequestBody CategoryDto categoryDto, @PathVariable Integer id){
        CategoryDto saved = this.categoryService.updatecategory(categoryDto,id);
        return  new ResponseEntity<>(saved,HttpStatus.OK);
    }

  @GetMapping("get/{id}")
    ResponseEntity<CategoryDto>getcategory( @PathVariable Integer id){
        CategoryDto saved = this.categoryService.getcategoryById(id);
        return  new ResponseEntity<>(saved,HttpStatus.OK);
  }
  @GetMapping("/allcategory")
 ResponseEntity<List<CategoryDto>> getAllUsers(){
        return  ResponseEntity .ok(categoryService.getAllcategory());
 }

 @DeleteMapping("/delete/{id}")
    ResponseEntity<String> delete(@PathVariable Integer id){
        CategoryDto saved = this.categoryService.deletecategory(id);
        return  ResponseEntity.ok("deleted Successfully");
 }

}
