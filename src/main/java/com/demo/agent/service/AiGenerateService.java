
package com.demo.agent.service;

import com.demo.agent.model.InterfaceRequest;
import org.springframework.stereotype.Service;

@Service
public class AiGenerateService {

    public String generateSql(InterfaceRequest request) {

        return "CREATE TABLE " + request.getTableName() + " (\n" +
                "    id BIGSERIAL PRIMARY KEY,\n" +
                "    name VARCHAR(50),\n" +
                "    phone VARCHAR(20),\n" +
                "    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP\n" +
                ");";
    }

    public String generateDto() {

        return "@Data\n" +
                "public class UserDTO {\n" +
                "    @NotBlank\n" +
                "    private String name;\n\n" +
                "    @Pattern(regexp = \"^1[3-9]\\\\d{9}$\")\n" +
                "    private String phone;\n" +
                "}";
    }

    public String generateOpenApi() {

        return "openapi: 3.0.0\n" +
                "info:\n" +
                "  title: User API\n" +
                "  version: 1.0.0";
    }
}
