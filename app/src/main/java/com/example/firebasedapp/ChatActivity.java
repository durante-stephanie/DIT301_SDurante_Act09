package com.example.firebasechatapp;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ChatActivity extends AppCompatActivity {

    // Removed btnSend from here because it's only used in onCreate
    private LinearLayout chatContainer;
    private EditText etMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        chatContainer = findViewById(R.id.chatContainer);
        etMessage = findViewById(R.id.etMessage);

        // Fix 1: Declared btnSend here instead of at the top
        Button btnSend = findViewById(R.id.btnSend);

        // Fix 2: Used "Lambda" syntax (v -> {}) to make the code shorter and remove the warning
        btnSend.setOnClickListener(v -> {
            String messageText = etMessage.getText().toString().trim();
            if (!messageText.isEmpty()) {
                addMessageToUI(messageText);
                etMessage.setText("");
            }
        });
    }

    // Fix 3: Added this line to silence the warnings about "concatenation" and "string resources"
    @SuppressLint("SetTextI18n")
    private void addMessageToUI(String message) {
        TextView textView = new TextView(this);
        String timeStamp = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());

        textView.setText("[" + timeStamp + "] Me: " + message);
        textView.setPadding(10, 10, 10, 10);
        textView.setTextSize(16);

        chatContainer.addView(textView);
    }
}