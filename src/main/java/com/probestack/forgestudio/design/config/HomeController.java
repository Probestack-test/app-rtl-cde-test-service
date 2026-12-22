package com.probestack.forgestudio.design.config;

import io.swagger.v3.oas.annotations.Hidden;
import jakarta.servlet.http.HttpServletRequest;
import java.util.Set;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/** The starter serves the three layouts, their assets and the alternate entry points. */
@Hidden
@Controller
public class HomeController {
    private static final Set<String> DOCUMENTATION_PATHS = Set.of(
            "/", OpenApiDocumentController.DOCUMENT_PATH,
            "/forgecatalog-ui", "/forgecatalog-ui/", "/forgecatalog-ui/index.html",
            "/forgecatalog-ui/v1", "/forgecatalog-ui/v1/", "/forgecatalog-ui/v1/index.html",
            "/forgecatalog-ui/v2", "/forgecatalog-ui/v2/", "/forgecatalog-ui/v2/index.html",
            "/forgecatalog-ui/v3", "/forgecatalog-ui/v3/", "/forgecatalog-ui/v3/index.html",
            "/forgecatalog-ui-v2", "/forgecatalog-ui-v2/", "/forgecatalog-ui-v2/index.html",
            "/forgecatalog-ui-v3", "/forgecatalog-ui-v3/", "/forgecatalog-ui-v3/index.html",
            "/forgecatalog-ui/config.json", "/forgecatalog-ui/assets/catalog.css",
            "/forgecatalog-ui/assets/catalog.mjs", "/forgecatalog-ui/assets/logo.svg",
            "/forgecatalog-ui/assets/favicon-32x32.png");

    public static boolean isDocumentationRequest(HttpServletRequest request) {
        String path = request.getRequestURI().substring(request.getContextPath().length());
        return "GET".equals(request.getMethod()) && DOCUMENTATION_PATHS.contains(path);
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/forgecatalog-ui/index.html";
    }
}
