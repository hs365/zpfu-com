package com.example.yingke;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.zpfu.ai.sdk.YingkeAI;
import com.zpfu.ai.sdk.YingkeCallback;
import com.zpfu.ai.sdk.Message;
import com.zpfu.ai.sdk.Lead;

public class MainActivity extends AppCompatActivity {
    
    private YingkeAI yingke;
    private TextView tvMessages;
    private EditText etInput;
    private Button btnSend;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 初始化盈客AI SDK
        yingke = new YingkeAI.Builder()
            .apiKey("您的API密钥")
            .botId("您的BotID")
            .context(this)
            .build();

        // 设置消息回调
        yingke.setMessageListener(new YingkeCallback.MessageCallback() {
            @Override
            public void onMessage(Message message) {
                runOnUiThread(() -> {
                    // 显示AI回复
                    appendMessage("AI: " + message.getContent());
                });
            }
        });

        // 设置留资回调
        yingke.setLeadListener(new YingkeCallback.LeadCallback() {
            @Override
            public void onLead(Lead lead) {
                runOnUiThread(() -> {
                    Toast.makeText(MainActivity.this,
                        "新留资: " + lead.getName(), Toast.LENGTH_SHORT).show();
                });
            }
        });
    }

    private void sendMessage(String text) {
        yingke.sendMessage(text);
        appendMessage("我: " + text);
    }

    private void appendMessage(String text) {
        tvMessages.append(text + "\\n");
    }
}
