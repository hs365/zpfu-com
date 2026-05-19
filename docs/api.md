# API 接口文档

## 概述

盈客AI客服系统提供 RESTful API，支持与企业现有系统对接。

**基础URL**：`https://www.zpfu.com/api/v1`

**认证方式**：API Key 认证

```
Authorization: Bearer 您的API密钥
```

## 核心接口

### 创建会话

```
POST /sessions
```

**请求体**：
```json
{
  "botId": "您的BotID",
  "userId": "用户唯一标识",
  "channel": "web"
}
```

### 发送消息

```
POST /sessions/{sessionId}/messages
```

**请求体**：
```json
{
  "content": "你好，我想咨询一下价格",
  "type": "text"
}
```

### 获取留资列表

```
GET /leads
```

**响应**：
```json
{
  "leads": [
    {
      "id": "lead_xxx",
      "name": "张三",
      "phone": "138xxxx8888",
      "wechat": "zhangsan",
      "createdAt": "2024-01-15T10:30:00Z"
    }
  ]
}
```

### 完整API文档

请联系客服获取完整API文档：yhadmin@zpfu.com
