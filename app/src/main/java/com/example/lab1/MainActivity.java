package com.example.lab1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button btn_toggle_text;
    private Button btn_toggle_image;
    private ImageView imageView;
    private TextView student_name;
    private TextView group_number;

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

        btn_toggle_text = findViewById(R.id.btn_toggle_text);
        btn_toggle_image = findViewById(R.id.btn_toggle_image);
        imageView = findViewById(R.id.imageView);
        student_name = findViewById(R.id.student_name);
        group_number = findViewById(R.id.group_number);
        btn_toggle_text.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (student_name.getVisibility() == View.VISIBLE) {
                    student_name.setVisibility(View.INVISIBLE);
                    group_number.setVisibility(View.INVISIBLE);
                    btn_toggle_text.setText("Показать надписи");
                }
                else {
                    student_name.setVisibility( View.VISIBLE);
                    group_number.setVisibility( View.VISIBLE);
                    btn_toggle_text.setText("Скрыть надписи");
                }

            }
        });
        btn_toggle_image.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (imageView.getVisibility() == View.VISIBLE) {
                    imageView.setVisibility(View.INVISIBLE);
                    btn_toggle_image.setText("Показать картинку");
                }
                else {
                    imageView.setVisibility(View.VISIBLE);
                    btn_toggle_image.setText("Скрыть картинку");
                }
            }
        });
    }
}