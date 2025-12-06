package com.example.demo.services;

import com.example.demo.repositories.BibliotecaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class BibliotecaService {

    @Autowired
    private BibliotecaRepository bibliotecaRepository;
}
