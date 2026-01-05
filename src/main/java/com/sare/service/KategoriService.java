package com.sare.service;

import com.sare.repository.KategoriRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KategoriService {
    private final KategoriRepository kategoriRepository;
}
