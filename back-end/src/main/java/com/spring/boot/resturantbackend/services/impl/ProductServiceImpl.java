package com.spring.boot.resturantbackend.services.impl;

import com.spring.boot.resturantbackend.controllers.vm.ProductResponseVm;
import com.spring.boot.resturantbackend.dto.ProductDto;
import com.spring.boot.resturantbackend.exception.BadRequestException;
import com.spring.boot.resturantbackend.exception.NotFoundException;
import com.spring.boot.resturantbackend.mappers.ProductMapper;
import com.spring.boot.resturantbackend.models.Product;
import com.spring.boot.resturantbackend.repositories.ProductRepo;
import com.spring.boot.resturantbackend.services.CategoryService;
import com.spring.boot.resturantbackend.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepo productRepo;
    private final CategoryService categoryService;
    private final ProductMapper productMapper;

    private Pageable toPageable(int page, int size) {
        if (page < 1) {
            throw new BadRequestException("page.must_be_one_or_greater");
        }
        if (size <= 0) {
            throw new BadRequestException("size.must_be_positive");
        }
        return PageRequest.of(page - 1, size);
    }

    @Override
    public ProductResponseVm getAllProducts(int page, int size) {
        Pageable pageable = toPageable(page, size);
        Page<Product> result = productRepo.findAllByOrderByIdAsc(pageable);

        return new ProductResponseVm(
                result.getContent().stream().map(productMapper::toProductDto).collect(Collectors.toList()),
                result.getTotalElements()
        );
    }

    @Override
    public ProductResponseVm getAllProductsByCategoryId(Long id, int page, int size) {
        if (Objects.isNull(id)) {
            throw new BadRequestException("id.must_be_not_null");
        }
        categoryService.getCategoryById(id);
        Pageable pageable = toPageable(page, size);
        Page<Product> result = productRepo.findAllByCategoryIdOrderByIdAsc(id, pageable);

        return new ProductResponseVm(
                result.getContent().stream().map(productMapper::toProductDto).collect(Collectors.toList()),
                result.getTotalElements()
        );
    }

    @Override
    @Transactional
    public ProductDto createProduct(ProductDto productDto) {
        if (Objects.nonNull(productDto.getId())) {
            throw new BadRequestException("id.must_be.null");
        }
        Product product = productMapper.toProduct(productDto);
        Product saved = productRepo.save(product);
        return productMapper.toProductDto(saved);
    }

    @Override
    @Transactional
    public List<ProductDto> createListOfProduct(List<ProductDto> productDto) {
        if (CollectionUtils.isEmpty(productDto)) {
            throw new BadRequestException("error.empty.list.product");
        }
        List<Product> products = productDto.stream().map(productMapper::toProduct).collect(Collectors.toList());
        List<Product> saved = productRepo.saveAll(products);
        return saved.stream().map(productMapper::toProductDto).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ProductDto updateProduct(ProductDto productDto) {
        if (Objects.isNull(productDto.getId())) {
            throw new BadRequestException("id.must_be.not_null");
        }
        productRepo.findById(productDto.getId()).orElseThrow(() -> new NotFoundException("product.not.found"));
        Product product = productMapper.toProduct(productDto);
        Product saved = productRepo.save(product);
        return productMapper.toProductDto(saved);
    }

    @Override
    @Transactional
    public List<ProductDto> updateListOfProduct(List<ProductDto> productDto) {
        if (CollectionUtils.isEmpty(productDto)) {
            throw new BadRequestException("error.empty.list.product");
        }
        List<Product> products = productDto.stream().map(productMapper::toProduct).collect(Collectors.toList());
        List<Product> saved = productRepo.saveAll(products);
        return saved.stream().map(productMapper::toProductDto).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteProductById(Long id) {
        if (Objects.isNull(id)) {
            throw new BadRequestException("id.must_be.not_null");
        }
        productRepo.findById(id).orElseThrow(() -> new NotFoundException("product.not.found"));
        productRepo.deleteById(id);
    }

    @Override
    @Transactional
    public void deleteListOfProduct(List<Long> productIds) {
        if (CollectionUtils.isEmpty(productIds)) {
            throw new BadRequestException("error.empty.list.product");
        }
        productRepo.deleteAllById(productIds);
    }

    @Override
    public ProductDto getProductById(Long id) {
        if (Objects.isNull(id)) {
            throw new BadRequestException("id.must_be.not_null");
        }
        Product product = productRepo.findById(id).orElseThrow(() -> new NotFoundException("product.not.found"));
        return productMapper.toProductDto(product);
    }

    @Override
    public ProductResponseVm getAllProductsByKey(String key, int page, int size) {
        if (Objects.isNull(key) || key.isBlank()) {
            throw new BadRequestException("key.null_or_blank");
        }
        Pageable pageable = toPageable(page, size);
        Page<Product> result = productRepo.searchByKeyOrderByIdAsc(key, pageable);
        if (result.isEmpty()) {
            throw new NotFoundException("products.not.found");
        }
        return new ProductResponseVm(
                result.getContent().stream().map(productMapper::toProductDto).collect(Collectors.toList()),
                result.getTotalElements()
        );
    }

    @Override
    public ProductResponseVm getAllProductsByCategoryIdAndKey(Long categoryId, String key, int page, int size) {
        if (Objects.isNull(key) || key.isBlank()) {
            throw new BadRequestException("key.null_or_blank");
        }
        categoryService.getCategoryById(categoryId);
        Pageable pageable = toPageable(page, size);
        Page<Product> result = productRepo.searchByKeyAndCategoryOrderByIdAsc(categoryId, key, pageable);
        if (result.isEmpty()) {
            throw new NotFoundException("products.not.found");
        }
        return new ProductResponseVm(
                result.getContent().stream().map(productMapper::toProductDto).collect(Collectors.toList()),
                result.getTotalElements()
        );
    }

    @Override
    public List<ProductDto> getProductsByIds(List<Long> ids) {
        if (CollectionUtils.isEmpty(ids)) {
            return List.of();
        }
        return productMapper.toDtoList(productRepo.findAllById(ids));
    }

    @Override
    public ProductResponseVm getProducts(Long categoryId, String key, int page, int size) {
        Pageable pageable = toPageable(page, size);

        Page<Product> result;
        if (categoryId != null && key != null && !key.isBlank()) {
            categoryService.getCategoryById(categoryId);
            result = productRepo.searchByKeyAndCategoryOrderByIdAsc(categoryId, key, pageable);
        } else if (categoryId != null) {
            categoryService.getCategoryById(categoryId);
            result = productRepo.findAllByCategoryIdOrderByIdAsc(categoryId, pageable);
        } else if (key != null && !key.isBlank()) {
            result = productRepo.searchByKeyOrderByIdAsc(key, pageable);
        } else {
            result = productRepo.findAllByOrderByIdAsc(pageable);
        }

        return new ProductResponseVm(
                result.getContent().stream().map(productMapper::toProductDto).collect(Collectors.toList()),
                result.getTotalElements()
        );
    }
}
