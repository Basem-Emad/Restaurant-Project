package com.spring.boot.resturantbackend.mappers;

import com.spring.boot.resturantbackend.dto.ContactInfoDto;
import com.spring.boot.resturantbackend.models.ContactInfo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ContactInfoMapper {

    ContactInfoDto toContactInfoDto(ContactInfo contactInfo);

    ContactInfo toContactInfo(ContactInfoDto contactInfoDto);

    @Mapping(target = "account", ignore = true)
    void updateContactInfoFromDto(ContactInfoDto dto, @MappingTarget ContactInfo entity);
}
