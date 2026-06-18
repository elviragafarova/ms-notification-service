package com.example.msnotificationservice.controller;

import com.example.msnotificationservice.dto.NotificationRequestDto;
import com.example.msnotificationservice.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.ACCEPTED;

@RestController
@RequiredArgsConstructor
@RequestMapping("/notifications")
public class NotificationController {
    private final NotificationService notificationService;

    @PostMapping
    @ResponseStatus(ACCEPTED)
    public void sendNotification(@RequestBody NotificationRequestDto notificationRequestDto) {
        notificationService.sendNotification(notificationRequestDto);
    }
}