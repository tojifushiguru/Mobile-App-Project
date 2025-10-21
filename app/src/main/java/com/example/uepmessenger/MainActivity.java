package com.example.uepmessenger;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    Button btn;
    ImageView logo;
    EditText studentNum, bDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btn = (Button) findViewById(R.id.btn1);
        logo = (ImageView) findViewById(R.id.logo);
        studentNum = (EditText) findViewById(R.id.studNumInput);
        bDate = (EditText) findViewById(R.id.bdateInput);

        btn.setOnClickListener(this);
        logo.setOnClickListener(this);
    }
    @Override
    public void onClick(View v) {
        Intent intent = new Intent(this, MainActivity2.class);
        intent.putExtra("studentNum", studentNum.getText().toString());
        intent.putExtra("bDate", bDate.getText().toString());
        if(v.getId() == R.id.btn1) {
            startActivity(intent);
        }
        else if(v.getId() == R.id.logo) {
            startActivity(intent);
        }
    }
}