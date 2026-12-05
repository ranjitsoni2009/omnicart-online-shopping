package com.omnicart.notification.repo;

import com.omnicart.notification.constant.NotificationChannel;
import com.omnicart.notification.constant.TemplateCode;
import com.omnicart.notification.entity.NotificationTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Created by Ranjit Soni on 05-12-2026.
 * Author: ranjitsoni2009@gmail.com
 */
@Repository
public interface NotificationTemplateRepository
        extends JpaRepository<NotificationTemplate, Long> {

    Optional<NotificationTemplate>
    findByTemplateCodeAndChannelAndActiveTrue(TemplateCode templateCode, NotificationChannel channel
    );

    List<NotificationTemplate> findByActiveTrue();

    boolean existsByTemplateCodeAndChannel(TemplateCode templateCode, NotificationChannel channel
    );
}
