package com.pft.transaction.mapper;

import com.pft.transaction.dto.TransactionDto;
import com.pft.transaction.model.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface TransactionMapper {

    TransactionMapper INSTANCE = Mappers.getMapper(TransactionMapper.class);

    TransactionDto toDto(Transaction entity);

    @Mapping(target = "createdAt", expression = "java(dto.createdAt() != null ? dto.createdAt() : java.time.LocalDateTime.now())")
    Transaction toEntity(TransactionDto dto);
}
