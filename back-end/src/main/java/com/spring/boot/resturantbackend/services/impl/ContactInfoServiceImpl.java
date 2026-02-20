package com.spring.boot.resturantbackend.services.impl;

import com.spring.boot.resturantbackend.dto.ContactInfoDto;
import com.spring.boot.resturantbackend.exception.BadRequestException;
import com.spring.boot.resturantbackend.exception.NotFoundException;
import com.spring.boot.resturantbackend.mappers.ContactInfoMapper;
import com.spring.boot.resturantbackend.models.ContactInfo;
import com.spring.boot.resturantbackend.repositories.ContactInfoRepo;
import com.spring.boot.resturantbackend.services.ContactInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ContactInfoServiceImpl implements ContactInfoService {

    private final ContactInfoRepo contactInfoRepo;
    private final ContactInfoMapper contactInfoMapper;

    @Override
    public ContactInfoDto getContactInfo() {
        Optional<ContactInfo> opt = contactInfoRepo.findAll().stream().findFirst();
        return opt.map(contactInfoMapper::toContactInfoDto)
                .orElseThrow(() -> new NotFoundException("contact.info.not.found"));
    }

    @Override
    public boolean exists() {
        return contactInfoRepo.count() > 0;
    }

    @Override
    @Transactional
    public ContactInfoDto saveOrUpdate(ContactInfoDto contactInfoDto) {
        if (contactInfoDto == null) {
            throw new BadRequestException("contact.info.null");
        }

        ContactInfo entity;
        if (contactInfoDto.getId() != null) {
            entity = contactInfoRepo.findById(contactInfoDto.getId())
                    .orElseThrow(() -> new NotFoundException("contact.info.not.found"));
            contactInfoMapper.updateContactInfoFromDto(contactInfoDto, entity);
        } else {
            entity = contactInfoMapper.toContactInfo(contactInfoDto);
        }

        ContactInfo saved = contactInfoRepo.save(entity);
        return contactInfoMapper.toContactInfoDto(saved);
    }

    @Override
    @Transactional
    public ContactInfoDto createContactInfo(ContactInfoDto contactInfoDto) {
        if (contactInfoDto == null) {
            throw new BadRequestException("contact.info.null");
        }
        if (contactInfoDto.getId() != null) {
            throw new BadRequestException("id.must_be.null");
        }
        ContactInfo entity = contactInfoMapper.toContactInfo(contactInfoDto);
        ContactInfo saved = contactInfoRepo.save(entity);
        return contactInfoMapper.toContactInfoDto(saved);
    }
    @Override
    @Transactional
    public ContactInfoDto replyToMessage(Long id, String reply) {
        if (reply == null || reply.trim().isEmpty()) {
            throw new BadRequestException("reply.cannot_be_empty");
        }
        ContactInfo contactInfo = contactInfoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Message not found"));

        contactInfo.setAdminReply(reply);
        contactInfo.setReplied(true);

        ContactInfo saved = contactInfoRepo.save(contactInfo);
        return contactInfoMapper.toContactInfoDto(saved);
    }

    @Override
    public List<ContactInfoDto> getAllMessages() {
        return contactInfoRepo.findAllByOrderByIdDesc().stream()
                .map(contactInfoMapper::toContactInfoDto)
                .collect(Collectors.toList());
    }
}
