package com.sare.controller;

import com.sare.service.KategoriService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import static com.sare.config.RestApis.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(KATEGORI)
@CrossOrigin("*")
@SecurityRequirement(name = "bearerAuth")
public class KategoriController {
    private final KategoriService kategoriService;
}
