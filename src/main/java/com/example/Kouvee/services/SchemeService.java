package com.example.Kouvee.services;

import com.example.Kouvee.models.utils.Scheme;

public interface SchemeService {
    Scheme get();
    Scheme save(Scheme scheme);
}
