package com.sare.service;

import com.sare.repository.UrunRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UrunService {
    private final UrunRepository urunRepository;
}
