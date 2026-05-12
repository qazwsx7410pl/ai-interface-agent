
# AI Interface Agent

## 启动项目

```bash
mvn spring-boot:run
```

## 测试接口

```bash
curl http://localhost:8080/agent/generate \
-H "Content-Type: application/json" \
-d '{
  "interfaceName":"用户注册接口",
  "tableName":"t_user",
  "description":"用户注册"
}'
```

## 返回示例

```json
{
  "sql":"CREATE TABLE t_user ...",
  "dto":"UserDTO ...",
  "openapi":"openapi: 3.0.0"
}
```
# ai-interface-agent
