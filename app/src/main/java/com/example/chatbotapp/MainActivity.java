package com.example.chatbotapp;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends Activity {

    private TextView conversationView;
    private EditText inputField;
    private Button sendButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        conversationView = findViewById(R.id.conversationView);
        inputField = findViewById(R.id.inputField);
        sendButton = findViewById(R.id.sendButton);

        sendButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String userText = inputField.getText().toString().trim();
                if (!userText.isEmpty()) {
                    appendConversation("You: " + userText);
                    String reply = respond(userText);
                    appendConversation("Bot: " + reply);
                    inputField.setText("");
                }
            }
        });
    }

    private void appendConversation(String text) {
        String current = conversationView.getText().toString();
        if (current.isEmpty()) {
            conversationView.setText(text);
        } else {
            conversationView.setText(current + "\n" + text);
        }
    }

    private String respond(String message) {
        message = message.toLowerCase();
        if (message.contains("hello") || message.contains("hi")) {
            return "Hello! How are you today?";
        } else if (message.contains("i am")) {
            return "Why do you say you are that?";
        } else if (message.contains("need")) {
            return "Why do you need that?";
        } else if (message.contains("love")) {
            return "Love is a beautiful feeling, tell me more.";
        } else {
            return "Tell me more about that.";
        }
    }
}
