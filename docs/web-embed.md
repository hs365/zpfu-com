# 网页嵌入指南

## 方式一：一行代码（推荐）

在网页 `</body>` 前加入：

```html
<script>
var ai_chat_url = "https://ai.zpfu.com/demo"; // 替换为您的专属链接
</script>
<script src="https://www.zpfu.com/embed.js"></script>
```

**效果：** 网页右下角出现 💬 图标，点击展开 AI 聊天窗口。

---

## 方式二：指定显示页面

如果只想在某些特定页面显示 AI 客服，可以在对应页面单独加入上述代码。

---

## 方式三：直接 iframe 嵌入

如果需要将 AI 客服嵌入到页面指定位置（而非浮动图标），可以使用 iframe：

```html
<iframe 
  src="https://ai.zpfu.com/demo"
  width="400"
  height="600"
  style="border:none;border-radius:12px;"
></iframe>
```

---

## 事件监听（可选）

```javascript
// 监听客户发送消息事件
window.addEventListener('zpfu:message', function(e) {
    console.log('客户发送消息:', e.detail);
});

// 监听留资事件（客户留下联系方式）
window.addEventListener('zpfu:lead', function(e) {
    console.log('新留资:', e.detail);
    // e.detail = { name, phone, wechat, email, ... }
});
```

---

## 常见问题

**Q: embed.js 加载失败怎么办？**

确保 `https://www.zpfu.com` 可访问，或联系我们获取备用接入方式。

**Q: 可以自定义图标样式吗？**

目前支持基础定制，联系客服获取更多配置选项。
