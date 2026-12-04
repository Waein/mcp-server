package com.wooloong.mcp.server.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController()
public class ApiRedirectController {

    @GetMapping("/")
    public ResponseEntity<Void> redirectPreserveMethod() {
        URI location = URI.create("/mcp/test");
        // 307 Temporary Redirect: 告诉客户端重定向时保持原始请求方法（POST 仍为 POST）
        return ResponseEntity.status(HttpStatus.TEMPORARY_REDIRECT)
                .location(location)
                .build();
    }
}
