package com.example.Kouvee.services;

import com.example.Kouvee.models.animal.Animal;
import com.example.Kouvee.models.animal.AnimalRequest;
import com.example.Kouvee.models.notification.Notification;

import java.util.List;
import java.util.stream.Stream;

public interface NotificationService {
    Stream<Notification> all();
    Notification store(Notification notification);
}
