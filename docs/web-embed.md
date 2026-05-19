# 网页嵌入指南

## 方式一：一行代码（推荐）

```html
<script>
  window.__AI_CONFIG__ = {
    apiKey: '您的API密钥',
    botId: '您的机器人ID',
    // 可选：自定义配置
    position: 'right',      // 'left' | 'right'
    theme: 'dark',          // 'dark' | 'light'
    welcomeMessage: '您好，有什么可以帮您？'
  };
</script>
<script src="https://www.zpfu.com/embed.js"></script>
```

## 方式二：iframe 嵌入

```html
<iframe 
  src="https://www.zpfu.com/widget.html?key=您的API密钥&bot=您的BotID"
  width="400"
  height="600"
  style="border:none;border-radius:12px;"
></iframe>
```

## 自定义样式

```css
/* 自定义AI聊天窗口样式 */
.yingke-widget {
  --yk-primary: #3b82f6;
  --yk-radius: 12px;
}
```

## 事件监听

```javascript
// 监听留资事件
window.addEventListener('yingke:lead', function(e) {
  console.log('新留资:', e.detail);
  // e.detail = { name, phone, wechat, email, ... }
});
```
