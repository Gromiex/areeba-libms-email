package com.example.libms_email.mapper;

import com.example.libms_email.dto.EmailRequestDto;
import com.example.libms_email.model.EmailLog;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EmailLogMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fromEmail", ignore = true)
    @Mapping(target = "sentAt", ignore = true)
    @Mapping(target = "subject", ignore = true)
    @Mapping(source = "message", target = "text")
    EmailLog toEntity(EmailRequestDto dto);
}
