package com.wooloong.mcp.server.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/mcp")
public class MCPController {

    @GetMapping("/test")
    public String test() {
        return "MCP Api is okk...";
    }
}
