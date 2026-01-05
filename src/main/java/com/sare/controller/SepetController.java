package com.sare.controller;

import com.sare.service.SepetService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import static com.sare.config.RestApis.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(SEPET)
@CrossOrigin("*")
@SecurityRequirement(name = "bearerAuth")
public class SepetController {
    private final SepetService sepetService;
}
