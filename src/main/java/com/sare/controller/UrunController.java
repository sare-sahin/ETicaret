package com.sare.controller;

import com.sare.service.UrunService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import static com.sare.config.RestApis.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(URUN)
@CrossOrigin("*")
@SecurityRequirement(name = "bearerAuth")
public class UrunController {
    private final UrunService urunService;
}
