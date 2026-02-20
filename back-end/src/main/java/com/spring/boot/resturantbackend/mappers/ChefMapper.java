package com.spring.boot.resturantbackend.mappers;

import com.spring.boot.resturantbackend.dto.ChefDto;
import com.spring.boot.resturantbackend.models.Chef;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ChefMapper {
    ChefDto toChefDto(Chef chef);
}
