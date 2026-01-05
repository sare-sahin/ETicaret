package com.sare.service;

import com.sare.repository.SepetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SepetService {
    private final SepetRepository sepetRepository;
}
