package com.spring.boot.resturantbackend.services.impl;

import com.spring.boot.resturantbackend.dto.CategoryDto;
import com.spring.boot.resturantbackend.mappers.CategoryMapper;
import com.spring.boot.resturantbackend.models.Category;
import com.spring.boot.resturantbackend.repositories.CategoryRepo;
import com.spring.boot.resturantbackend.services.CategoryService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepo categoryRepo;
    private final CategoryMapper categoryMapper;

    @Override
    public List<CategoryDto> getAllCategories() {
        List<Category> categories = categoryRepo.findAllByOrderByNameAsc();
        if (categories.isEmpty()) {
            throw new EntityNotFoundException("error.empty.list.category");
        }
        return categories.stream()
                .map(categoryMapper::toCategoryDto)
                .collect(Collectors.toList());
    }

    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) {
        if (Objects.nonNull(categoryDto.getId())) {
            throw new IllegalArgumentException("id.must_be.null");
        }
        Category category = categoryMapper.toCategory(categoryDto);
        category = categoryRepo.save(category);
        return categoryMapper.toCategoryDto(category);
    }

    @Override
    public List<CategoryDto> createListOfCategory(List<CategoryDto> categoriesDto) {
        return saveCategoriesDto(categoriesDto);
    }

    private List<CategoryDto> saveCategoriesDto(List<CategoryDto> categoriesDto) {
        if (CollectionUtils.isEmpty(categoriesDto)) {
            throw new IllegalArgumentException("error.empty.list.category");
        }
        List<Category> categories = categoriesDto.stream()
                .map(categoryMapper::toCategory)
                .collect(Collectors.toList());
        categories = categoryRepo.saveAll(categories);
        return categories.stream()
                .map(categoryMapper::toCategoryDto)
                .collect(Collectors.toList());
    }

    @Override
    public CategoryDto updateCategory(CategoryDto categoryDto) {
        if (Objects.isNull(categoryDto.getId())) {
            throw new IllegalArgumentException("id.must_be.not_null");
        }
        Category category = categoryMapper.toCategory(categoryDto);
        category = categoryRepo.save(category);
        return categoryMapper.toCategoryDto(category);
    }

    @Override
    public List<CategoryDto> updateListOfCategory(List<CategoryDto> categoriesDto) {
        return saveCategoriesDto(categoriesDto);
    }

    @Override
    public void deleteCategoryById(Long id) {
        if (Objects.isNull(id)) {
            throw new IllegalArgumentException("id.must_be.not_null");
        }
        // will throw EntityNotFoundException if not present
        getCategoryById(id);
        categoryRepo.deleteById(id);
    }

    @Override
    public void deleteListOfCategory(List<Long> categoryIds) {
        if (CollectionUtils.isEmpty(categoryIds)) {
            throw new IllegalArgumentException("error.empty.list.category");
        }
        categoryRepo.deleteAllById(categoryIds);
    }

    @Override
    public CategoryDto getCategoryById(Long id) {
        if (Objects.isNull(id)) {
            throw new IllegalArgumentException("id.must_be.not_null");
        }
        return categoryRepo.findById(id)
                .map(categoryMapper::toCategoryDto)
                .orElseThrow(() -> new EntityNotFoundException("category.not.found"));
    }
}
