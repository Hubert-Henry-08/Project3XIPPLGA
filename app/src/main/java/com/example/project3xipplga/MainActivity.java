package com.example.project3xipplga;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    public static final String EXTRA_MESSAGE="MESSAGE";
    private EditText editText;
    private TextView textView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        editText =findViewById(R.id.editText1);
        textView =findViewById(R.id.text_reply);

        Intent intent =getIntent();
        String message=intent.getStringExtra(SeccondActivity.REPLY_MESSAGE);
        textView.setText(message);

    }

    public void openSeccondActivity(View view) {
        Intent intent = new Intent(this,SeccondActivity.class);
        String message=editText.getText().toString();
        intent.putExtra(EXTRA_MESSAGE,message);
        startActivity(intent);

    }
}