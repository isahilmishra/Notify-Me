package com.sahil.notificationservice.repository;

import com.sahil.notificationservice.enums.NotificationStatus;
import com.sahil.notificationservice.entity.Notification;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, UUID>{
        List<Notification> findByUserIdOrderByCreatedAtDesc(
            String userId
        );

         List<Notification> findByUserIdAndReadFalse(
            String userId
       );

        List<Notification> findByStatus(
            NotificationStatus status
       );

        long countByUserIdAndReadFalse(
            String userId
       );
}