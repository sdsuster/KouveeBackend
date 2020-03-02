package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.notification.Notification;
import com.example.Kouvee.models.notification.NotificationResponse;
import com.example.Kouvee.services.NotificationService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public class NotificationServiceImpl implements NotificationService {
    @Override
    public NotificationResponse find(Long id) {
        return null;
    }

    @Override
    public NotificationResponse delete(Long id) {
        return null;
    }

    @Override
    public NotificationResponse store(Notification obj) {
        return null;
    }

    @Override
    public NotificationResponse update(Long id, Notification obj) {
        return null;
    }

    @Override
    public List<NotificationResponse> all() {
        return null;
    }

    @Override
    public List<NotificationResponse> searchByKeyword(String keyword) {
        return null;
    }

    @Override
    public Page<NotificationResponse> pagination(Pageable pageable, String keyword) {
        return null;
    }
}
