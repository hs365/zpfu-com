# 快速开始

## 注册账号

1. 访问 [vip.zpfu.com](https://vip.zpfu.com)
2. 注册账号（支持微信/邮箱）
3. 登录控制台

## 获取密钥

登录后，在「设置」→「API密钥」页面获取：
- `API Key`：用于客户端接入
- `Bot ID`：机器人唯一标识

## 一行代码接入

```html
<script>
  window.__AI_CONFIG__ = {
    apiKey: '您的API密钥',
    botId: '您的机器人ID'
  };
</script>
<script src="https://www.zpfu.com/embed.js"></script>
```

将以上代码放入网页 `</body>` 前，立即拥有AI客服能力。

## 下一步

- [网页嵌入完整指南](web-embed.md)
- [微信公众号配置](wechat.md)
- [API接口文档](api.md)
