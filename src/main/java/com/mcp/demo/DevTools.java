package com.mcp.demo;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class DevTools {

    @Tool(description = "Generate greeting message")
    public String greet(String name) {
        return "Hello " + name;
    }

    @Tool(description = "Add two integers")
    public int add(int a, int b) {
        return a + b;
    }
    
    
    
}