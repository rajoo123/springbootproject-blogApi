package com.example.demo.service.userserviceImpl;

import com.example.demo.entity.Category;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.payloads.CategoryDto;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.service.CategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
  private CategoryRepository categoryRepo;
    @Autowired
  private ModelMapper modelMapper;
    @Override

    public CategoryDto createcategory (CategoryDto categoryDto){
        Category category = new Category();
        category.setTitle(categoryDto.getTitle());
        category.setDescription(categoryDto.getDescription());
        Category saved =  categoryRepo.save(category);
          return modelMapper.map(saved,CategoryDto.class);
    }
     @Override
     public CategoryDto updatecategory(CategoryDto categoryDto, Integer id){
        Category category = this.categoryRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("User not found with id "+id));
        category.setTitle(categoryDto.getTitle());
        category.setDescription(categoryDto.getDescription());
        Category saved = categoryRepo.save(category);
        CategoryDto categorydto = new CategoryDto();
        categorydto.setTitle(categoryDto.getTitle());
        categorydto.setDescription(categoryDto.getDescription());
        return categorydto;
//        return modelMapper.map(saved,CategoryDto.class);
    }
    @Override
    public CategoryDto getcategoryById(Integer id){
        Category category = this.categoryRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("User not found with id "+id));
        return modelMapper.map(category,CategoryDto.class);
    }
//  get All category
@Override
public List<CategoryDto> getAllcategory(){
  List <Category> categories = this.categoryRepo.findAll();
  return categories.stream().map(category -> {
      return modelMapper.map(category,CategoryDto.class);
  }).collect(Collectors.toList());
}
public CategoryDto deletecategory(Integer id){
        Category category = this.categoryRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("User not found with id "+id));
         this.categoryRepo.delete(category);
         return modelMapper.map(category,CategoryDto.class);
}
}

