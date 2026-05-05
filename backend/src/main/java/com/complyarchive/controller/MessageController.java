package com.complyarchive.controller;

import com.complyarchive.dto.CreateMessageRequest;
import com.complyarchive.dto.MessageResponse;
import com.complyarchive.dto.ReviewMessageRequest;
import com.complyarchive.model.ChannelType;
import com.complyarchive.model.RiskLevel;
import com.complyarchive.service.MessageService;
import com.complyarchive.service.ReviewWorkflowService;
import com.complyarchive.service.SearchService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/messages")
@CrossOrigin(origins = "*")
public class MessageController {
    private final MessageService messageService;
    private final SearchService searchService;
    private final ReviewWorkflowService reviewWorkflowService;

    public MessageController(MessageService messageService, SearchService searchService, ReviewWorkflowService reviewWorkflowService) {
        this.messageService = messageService;
        this.searchService = searchService;
        this.reviewWorkflowService = reviewWorkflowService;
    }

    @PostMapping
    public MessageResponse create(@Valid @RequestBody CreateMessageRequest request) {
        return MessageResponse.from(messageService.create(request));
    }

    @GetMapping
    public List<MessageResponse> getAll() {
        return messageService.getAll().stream().map(MessageResponse::from).toList();
    }

    @GetMapping("/{id}")
    public MessageResponse getById(@PathVariable String id) {
        return MessageResponse.from(messageService.getById(id));
    }

    @GetMapping("/search")
    public List<MessageResponse> search(
            @RequestParam(required = false) String query,
            @RequestParam(required = false) ChannelType channel,
            @RequestParam(required = false) RiskLevel riskLevel,
            @RequestParam(required = false) String sender,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant endDate
    ) {
        return searchService.search(query, channel, riskLevel, sender, startDate, endDate)
                .stream().map(MessageResponse::from).toList();
    }

    @GetMapping("/flagged")
    public List<MessageResponse> getFlagged() {
        return messageService.getFlagged().stream().map(MessageResponse::from).toList();
    }

    @PutMapping("/{id}/review")
    public MessageResponse review(@PathVariable String id, @Valid @RequestBody ReviewMessageRequest request) {
        return MessageResponse.from(reviewWorkflowService.review(messageService.getById(id), request));
    }
}
