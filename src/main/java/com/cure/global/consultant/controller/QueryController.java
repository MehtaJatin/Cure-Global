package com.cure.global.consultant.controller;

import com.cure.global.consultant.dto.QueryRequest;
import com.cure.global.consultant.dto.QueryResponse;
import com.cure.global.consultant.service.QueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/queries")
@RequiredArgsConstructor
public class QueryController {
    
    private final QueryService queryService;
    
    @PostMapping
    public ResponseEntity<QueryResponse> submitQuery(@Valid @RequestBody QueryRequest queryRequest) {
        QueryResponse response = queryService.processQuery(queryRequest);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
