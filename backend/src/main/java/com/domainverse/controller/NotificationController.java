package com.domainverse.controller;

import com.domainverse.dto.ApiResponse;
import com.domainverse.dto.NotificationDto;
import com.domainverse.dto.PageResponse;
import com.domainverse.service.NotificationService;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<PageResponse<NotificationDto>>> list(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(ApiResponse.success(service.getUserNotifications(userId, PageRequest.of(page, size))));
    }

    @GetMapping("/user/{userId}/unread")
    public ResponseEntity<ApiResponse<PageResponse<NotificationDto>>> unread(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(ApiResponse.success(service.getUnread(userId, PageRequest.of(page, size))));
    }

    @GetMapping("/user/{userId}/count")
    public ResponseEntity<ApiResponse<Long>> count(@PathVariable Long userId) {
        return ResponseEntity.ok(ApiResponse.success(service.countUnread(userId)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<NotificationDto>> create(@RequestBody NotificationDto dto) {
        return ResponseEntity.ok(ApiResponse.success(service.create(dto)));
    }

    @PatchMapping("/{id}/read")
    public ResponseEntity<ApiResponse<Void>> markRead(@PathVariable Long id) {
        service.markAsRead(id);
        return ResponseEntity.ok(ApiResponse.success("Marked as read"));
    }

    @PatchMapping("/user/{userId}/read-all")
    public ResponseEntity<ApiResponse<Void>> markAll(@PathVariable Long userId) {
        service.markAllAsRead(userId);
        return ResponseEntity.ok(ApiResponse.success("All marked as read"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Deleted"));
    }
}
