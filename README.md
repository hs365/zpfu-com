# 盈客AI客服系统

<div align="center">

![Version](https://img.shields.io/badge/Version-v2.0-blue?style=for-the-badge)
![AI Model](https://img.shields.io/badge/AI%20Model-DeepSeek%20V3-green?style=for-the-badge)
![Languages](https://img.shields.io/badge/Languages-100%2B-orange?style=for-the-badge)
![Uptime](https://img.shields.io/badge/Uptime-7%C3%9724%E5%B0%8F%E6%97%B6-brightgreen?style=for-the-badge)

**让每一次咨询，留住每一位客户**

7×24小时AI智能客服 SaaS 平台，基于大模型（DeepSeek），自动捕获客户留资，实时推送至微信/飞书，助力企业获客效率倍增。

[🌐 官网](https://www.zpfu.com) · [🎮 在线演示](https://ai.zpfu.com/demo/) · [📖 文档](docs/) · [💬 立即试用](https://vip.zpfu.com)

</div>

---

## 📌 产品简介

盈客AI客服系统是一款专为企业打造的智能客服 SaaS 平台。

无论客户在深夜咨询、节假日询价，还是来自不同国家的用户用不同语言提问，AI 都能 7×24 小时实时接待，自动识别并留资，推送给销售跟进，让每一个潜在客户都不被错过。

### 我们解决什么问题

| 痛点 | 传统方式 | 用盈客之后 |
|------|---------|-----------|
| 夜间无人值班 | 客户流失 | AI 凌晨3点也能接待 |
| 人工成本高 | 雇客服月薪5000+ | AI 60元/月 |
| 多语言障碍 | 雇外语客服 | AI 支持100+语言 |
| 留资率低 | 客户问完就走 | AI 主动引导留联系方式 |
| 响应慢 | 等10分钟才回复 | 立刻回复，零等待 |

---

## ✨ 核心功能

### 🤖 AI 智能接待
基于 DeepSeek 大模型，精准理解客户意图，用自然语言回答各类咨询。遇到复杂问题自动转人工，不冷落每一个客户。

### 🌐 100+ 语言实时互译
来自任何国家的客户，都能用母语无障碍交流。自动识别语言，自动切换，彻底告别语言障碍。

### 📱 实时推送
客户留下手机/微信/邮箱后，信息秒达销售人员手机。微信、飞书、短信多渠道并行，客户还没离开网页，销售已经收到消息。

### 📊 自动留资捕获
AI 自动识别客户对话中的手机号、微信号、邮箱地址，自动整理成客户线索列表，销售无需手动记录。

### 🔗 多渠道接入
一套 AI 系统，覆盖网页、微信公众号、小程序、APP、WhatsApp 等所有客户接触渠道，一次接入，全渠道生效。

### 💰 超低门槛
60元/月，无隐藏费用，7天免费试用。不满意随时退，不收违约金。

---

## 🚀 快速开始

### 网页接入（最简单，3分钟完成）

**第一步：** 在网页 `</body>` 前加入以下代码：

```html
<script>
var ai_chat_url = "https://ai.zpfu.com/demo"; // 替换成该客户的专属后缀
</script>
<script src="https://www.zpfu.com/embed.js"></script>
```

**第二步：** 完成！网页右下角会自动出现聊天图标，点击即可对话。

> 💡 **提示**：`ai_chat_url` 可替换为您的专属对话页面地址，登录 [vip.zpfu.com](https://vip.zpfu.com) 获取。

---

### 更多接入方式

| 渠道 | 说明 | 文档 |
|------|------|------|
| 🌐 网页嵌入 | 一行代码，接入任何网站 | [查看](docs/web-embed.md) |
| 💬 微信公众号 | 自动回复粉丝消息 | [查看](docs/wechat.md) |
| 📱 Android | 原生 SDK 接入 APP | [示例](examples/android/) |
| 🍎 iOS | 原生 SDK 接入 iOS APP | [示例](examples/ios/) |
| 🔌 API 对接 | REST API 与企业系统对接 | [查看](docs/api.md) |
| 📡 Webhook | 接收留资和消息事件推送 | [示例](examples/webhook/) |

---

## 💡 工作流程

```
客户访问网站 / 公众号 / APP
            │
            ▼
    ┌───────────────────┐
    │   AI 7×24小时在线   │
    │   智能接待并问答     │
    └───────────────────┘
            │
            ▼
    ┌───────────────────┐
    │  自动捕获留资信息   │
    │  手机/微信/邮箱    │
    └───────────────────┘
            │
            ▼
    ┌───────────────────┐
    │  实时推送至微信    │
    │  销售立即跟进      │
    └───────────────────┘
            │
            ▼
       成单转化 ✓
```

---

## 🎯 适用场景

| 行业 | 场景 |
|------|------|
| B2B 企业官网 | 深夜询价自动接待，线索不流失 |
| 跨境电商 | 多语言实时互译，全球客户无障碍 |
| 房产/汽车 | 高价值产品咨询，实时留资跟进 |
| 教育培训 | 课程咨询，预约试听，线索收集 |
| 法律/财税 | 专业问题解答，预约面谈转化 |
| 招商加盟 | 项目咨询，加盟意向留资 |

---

## 🛠 技术规格

| 项目 | 说明 |
|------|------|
| AI 引擎 | DeepSeek V3 大模型 |
| 响应速度 | 平均 < 1秒 |
| 支持语言 | 100+ 语言 |
| 服务可用性 | 99.9% |
| 数据传输 | 全程 HTTPS 加密 |
| 推送渠道 | 微信、飞书、短信、邮件 |
| 部署方式 | 云端 SaaS（支持私有化部署）|

---

## 📖 使用文档

- [快速开始](docs/getting-started.md) — 5分钟快速接入
- [网页嵌入指南](docs/web-embed.md) — 各种网页嵌入方式详解
- [微信公众号配置](docs/wechat.md) — 公众号自动回复设置
- [API 接口文档](docs/api.md) — REST API 完整参考
- [常见问题](docs/faq.md) — FAQ 合集

---

## 🧩 SDK & 示例

### Android（Java/Kotlin）

```java
YingkeAI yingke = new YingkeAI.Builder()
    .apiKey("您的API密钥")
    .botId("您的BotID")
    .context(this)
    .build();

// 监听留资事件
yingke.setLeadListener(lead -> {
    // 客户留资了，销售立即跟进
    sendToSales(lead);
});
```

### iOS（Swift）

```swift
let yingke = YingkeAI(apiKey: "您的API密钥", botId: "您的BotID")

yingke.onLeadCaptured = { lead in
    // 客户留资了
    print("新线索: \(lead.name ?? "")")
}
```

### Webhook（Node.js）

```javascript
app.post('/webhook/lead', (req, res) => {
    const lead = req.body;
    // 收到留资事件，立即推送给销售
    pushToWeChat(lead);
    res.json({ success: true });
});
```

---

## 📞 联系我们

| 方式 | 信息 |
|------|------|
| 🌐 官网 | [www.zpfu.com](https://www.zpfu.com) |
| 💬 微信 | yhadmin |
| 📧 邮箱 | yhadmin@zpfu.com |
| 🎮 演示 | [ai.zpfu.com/demo](https://ai.zpfu.com/demo/) |
| 🚀 免费试用 | [vip.zpfu.com](https://vip.zpfu.com) |

---

<div align="center">

**让AI成为你最好的销售员：24小时上班，从不请假，永不离职。**

Copyright © 2024-2026 zpfu.com. All rights reserved.

</div>
