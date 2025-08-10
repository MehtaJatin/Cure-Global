package com.cure.global.consultant.service;

import com.cure.global.consultant.dto.QueryRequest;
import com.cure.global.consultant.dto.QueryResponse;
import com.cure.global.consultant.entity.Query;
import com.cure.global.consultant.exception.QueryProcessingException;
import com.cure.global.consultant.mapper.QueryMapper;
import com.cure.global.consultant.repository.QueryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class QueryService {

    private final QueryRepository queryRepository;
    private final WhatsAppService whatsAppService;
    private final QueryMapper queryMapper;

    @Transactional
    public QueryResponse processQuery(QueryRequest queryRequest) {
        log.info("Processing new query from: {}", queryRequest.getEmail());
        try {
            Query query = queryMapper.toEntity(queryRequest);
            query.setCreatedAt(LocalDateTime.now());
            query.setStatus("RECEIVED");
            Query savedQuery = queryRepository.save(query);
            log.info("Query saved to database with ID: {}", savedQuery.getId());

            try {
                whatsAppService.sendQueryNotification(savedQuery);
                log.info("WhatsApp notification sent for query ID: {}", savedQuery.getId());

                savedQuery.setStatus("NOTIFICATION_SENT");
                queryRepository.save(savedQuery);
            } catch (Exception e) {
                log.error("Failed to send WhatsApp notification for query ID: {}", savedQuery.getId(), e);
                savedQuery.setStatus("NOTIFICATION_FAILED");
                queryRepository.save(savedQuery);
            }

            return queryMapper.toResponse(savedQuery);
        } catch (Exception e) {
            log.error("Error processing query from: {}", queryRequest.getEmail(), e);
            throw new QueryProcessingException("Failed to process query: " + e.getMessage(), e);
        }
    }
}
