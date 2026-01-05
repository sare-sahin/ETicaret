package com.sare.controller;

import com.sare.service.KullaniciService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import static com.sare.config.RestApis.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(KULLANICI)
@CrossOrigin("*")
public class KullaniciController {
    private final KullaniciService kullaniciService;
}
