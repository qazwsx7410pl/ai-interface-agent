
package com.demo.agent.controller;

import com.demo.agent.model.InterfaceRequest;
import com.demo.agent.service.AiGenerateService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/agent")
@RequiredArgsConstructor
public class AgentController {

    private final AiGenerateService aiGenerateService;

    @PostMapping("/generate")
    public Map<String, Object> generate(@RequestBody InterfaceRequest request) {

        System.out.println("[AI-AGENT] receive interface request");
        System.out.println("[AI-AGENT] generate sql success");
        System.out.println("[AI-AGENT] generate dto success");
        System.out.println("[AI-AGENT] generate openapi success");

        Map<String, Object> result = new HashMap<>();

        result.put("sql", aiGenerateService.generateSql(request));
        result.put("dto", aiGenerateService.generateDto());
        result.put("openapi", aiGenerateService.generateOpenApi());

        return result;
    }
}
