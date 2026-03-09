package com.example.myapplication; // Thay bằng tên package của bạn

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Dòng này cực kỳ quan trọng: Nó kết nối file Java với file XML (activity_main)
        setContentView(R.layout.activity_main);

        // Nếu bạn muốn ẩn thanh ActionBar phía trên cho giống bản Web:
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
    }
}
