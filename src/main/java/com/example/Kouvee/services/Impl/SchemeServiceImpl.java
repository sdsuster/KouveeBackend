package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.utils.Scheme;
import com.example.Kouvee.repositories.SchemeRepository;
import com.example.Kouvee.services.SchemeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SchemeServiceImpl implements SchemeService {

    @Autowired
    SchemeRepository schemeRepository;

    @Override
    public Scheme get() {
        Scheme scheme = schemeRepository.findById(1L).orElse(null);
        if(scheme == null){
            return schemeRepository.save(Scheme.builder().id(1L).build());
        }
        return scheme;
    }

    @Override
    public Scheme save(Scheme scheme) {
        return null;
    }
}
