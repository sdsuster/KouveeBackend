package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.notification.Notification;
import com.example.Kouvee.repositories.NotificationRepository;
import com.example.Kouvee.services.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Stream;

@Service
public class NotificationServiceImpl implements NotificationService {

    @Autowired
    NotificationRepository notificationRepository;

    @Override
    public Stream<Notification> all() {
        return notificationRepository.findTop100ByOrderByIdDesc().stream();
    }

    @Override
    public Notification store(Notification notification) {
        return notificationRepository.save(notification);
    }
}
