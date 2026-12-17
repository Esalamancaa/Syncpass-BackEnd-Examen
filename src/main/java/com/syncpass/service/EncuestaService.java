package com.syncpass.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.syncpass.repository.EncuestaRepository;

@Service
public class EncuestaService {

    @Autowired 
    private EncuestaRepository repository;
}
