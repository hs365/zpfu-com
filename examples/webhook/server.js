const express = require('express');
const crypto = require('crypto');

const app = express();
app.use(express.json());

const BOT_SECRET = '您的Bot密钥';

// 接收留资通知
app.post('/webhook/lead', (req, res) => {
    const signature = req.headers['x-yingke-signature'];
    
    // 验证签名
    const expectedSig = crypto
        .createHmac('sha256', BOT_SECRET)
        .update(JSON.stringify(req.body))
        .digest('hex');
    
    if (signature !== expectedSig) {
        return res.status(401).json({ error: 'Invalid signature' });
    }
    
    const lead = req.body;
    console.log('新留资:', lead);
    
    // TODO: 发送邮件、推送通知、写入CRM等
    // sendEmail(lead);
    // pushToFeishu(lead);
    
    res.json({ success: true });
});

// 接收消息回调
app.post('/webhook/message', (req, res) => {
    const message = req.body;
    console.log('新消息:', message);
    res.json({ success: true });
});

app.listen(3000, () => {
    console.log('盈客Webhook服务已启动，监听端口 3000');
});
