package com.cure.global.consultant.mapper;

import com.cure.global.consultant.dto.QueryRequest;
import com.cure.global.consultant.dto.QueryResponse;
import com.cure.global.consultant.entity.Query;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface QueryMapper {
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "status", ignore = true)
    Query toEntity(QueryRequest request);
    
    QueryResponse toResponse(Query query);
}
