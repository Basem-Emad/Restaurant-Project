package com.spring.boot.resturantbackend.services;

import com.spring.boot.resturantbackend.dto.ContactInfoDto;

import java.util.List;

public interface ContactInfoService {
    ContactInfoDto getContactInfo();
    boolean exists();
    ContactInfoDto saveOrUpdate(ContactInfoDto contactInfoDto);
    ContactInfoDto createContactInfo(ContactInfoDto contactInfoDto);
    ContactInfoDto replyToMessage(Long id, String reply);
    List<ContactInfoDto> getAllMessages();
}
