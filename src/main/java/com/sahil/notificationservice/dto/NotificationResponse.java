package com.sahil.notificationservice.dto;

import com.sahil.notificationservice.entity.Notification;
import com.sahil.notificationservice.enums.NotificationType;
import com.sahil.notificationservice.enums.NotificationChannel;
import com.sahil.notificationservice.enums.NotificationStatus;

import java.time.Instant;
import java.util.UUID;

public record NotificationResponse(
        UUID id,
        String userId,
        String title,
        String message,
        NotificationType type,
        NotificationChannel channel,
        NotificationStatus status,
        boolean read,
        Instant createdAt,
        Instant updatedAt,
        Instant sentAt
) {

    public static NotificationResponse from(Notification notification) {
        return new NotificationResponse(
                notification.getId(),
                notification.getUserId(),
                notification.getTitle(),
                notification.getMessage(),
                notification.getType(),
                notification.getChannel(),
                notification.getStatus(),
                notification.isRead(),
                notification.getCreatedAt(),
                notification.getUpdatedAt(),
                notification.getSentAt()
        );
    }
}