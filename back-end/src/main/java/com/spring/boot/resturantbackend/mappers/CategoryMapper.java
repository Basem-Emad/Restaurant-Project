package com.spring.boot.resturantbackend.mappers;

import com.spring.boot.resturantbackend.dto.CategoryDto;
import com.spring.boot.resturantbackend.models.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {ProductMapper.class})
public interface CategoryMapper {

    CategoryDto toCategoryDto(Category category);

    @Mapping(target = "products", ignore = true)
    Category toCategory(CategoryDto categoryDto);
}
