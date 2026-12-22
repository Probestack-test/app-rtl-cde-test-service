package com.probestack.forgestudio.design.config;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/** Download the original YAML separately from the live OpenAPI reference. */
@Hidden
@RestController
public class OpenApiDocumentController {
    static final String DOCUMENT_PATH = "/openapi/test-service.yaml";

    @GetMapping(value = DOCUMENT_PATH, produces = "application/yaml")
    public Resource document() {
        return new ClassPathResource("openapi.yaml");
    }
}
