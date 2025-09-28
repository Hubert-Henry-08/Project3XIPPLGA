package com.example.project3xipplga;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class SeccondActivity extends AppCompatActivity {
    public static final String REPLY_MESSAGE="MESSAGE";

    private TextView textView;
    private EditText editText1;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_seccond);
        textView = findViewById(R.id.text_message1);
        editText1 = findViewById(R.id.editText2);

        Intent intent =getIntent();
        String message=intent.getStringExtra(MainActivity.EXTRA_MESSAGE);
        textView.setText(message);
    }

    public void openMainActivity(View view) {
        Intent intent = new Intent(this,MainActivity.class);
        String message=editText1.getText().toString();
        intent.putExtra(REPLY_MESSAGE,message);
        startActivity(intent);

    }
}