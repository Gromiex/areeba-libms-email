package com.example.libms_email.mapper;

import com.example.libms_email.dto.EmailRequestDto;
import com.example.libms_email.model.EmailLog;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-08T17:15:01+0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 25.0.3 (Oracle Corporation)"
)
@Component
public class EmailLogMapperImpl implements EmailLogMapper {

    @Override
    public EmailLog toEntity(EmailRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        EmailLog emailLog = new EmailLog();

        emailLog.setText( dto.getMessage() );
        emailLog.setToEmail( dto.getToEmail() );
        emailLog.setBorrowingId( dto.getBorrowingId() );
        emailLog.setBookId( dto.getBookId() );
        emailLog.setBorrowerId( dto.getBorrowerId() );

        return emailLog;
    }
}
