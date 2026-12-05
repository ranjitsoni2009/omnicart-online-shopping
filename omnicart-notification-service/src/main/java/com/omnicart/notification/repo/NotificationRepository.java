package com.omnicart.notification.repo;

import com.omnicart.notification.constant.NotificationStatus;
import com.omnicart.notification.entity.Notification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Created by Ranjit Soni on 05-12-2026.
 * Author: ranjitsoni2009@gmail.com
 */
@Repository
public interface NotificationRepository
        extends JpaRepository<Notification, Long> {

    Optional<Notification> findByIdempotencyKey(
            String idempotencyKey);

    List<Notification> findByReferenceId(
            String referenceId);

    List<Notification> findByRecipient(
            String recipient);

    Page<Notification> findByStatus(
            NotificationStatus status,
            Pageable pageable);

    List<Notification> findByEventId(
            String eventId);

    boolean existsByIdempotencyKey(
            String idempotencyKey);

    @Query("""
        SELECT n FROM Notification n
        WHERE n.status = :status
        AND n.retryCount < :maxRetries
        ORDER BY n.createdAt ASC
    """)
    List<Notification> findRetryableNotifications(
            @Param("status") NotificationStatus status,
            @Param("maxRetries") Integer maxRetries,
            Pageable pageable);
}
