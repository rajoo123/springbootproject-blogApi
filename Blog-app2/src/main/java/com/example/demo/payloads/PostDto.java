package com.example.demo.payloads;

import com.example.demo.entity.Category;
import com.example.demo.entity.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class PostDto {
  private String title;
  private String description;
  private Integer userId;
  private Integer categoryId;

}
