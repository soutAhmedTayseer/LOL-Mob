package com.example.recyclerviewapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        ImageView imgBig = findViewById(R.id.imgBigChampion);
        TextView tvName = findViewById(R.id.tvDetailName);
        TextView tvBlurb = findViewById(R.id.tvDetailBlurb);
        TextView tvTags = findViewById(R.id.tvDetailTags);
        Button btnBack = findViewById(R.id.btnBack);

        String name = getIntent().getStringExtra("name");
        String blurb = getIntent().getStringExtra("blurb");
        String tags = getIntent().getStringExtra("tags");
        String id = getIntent().getStringExtra("id");

        tvName.setText(name);
        tvBlurb.setText(blurb);
        tvTags.setText(tags);


        String splashUrl = "https://ddragon.leagueoflegends.com/cdn/img/champion/splash/" + id + "_0.jpg";
        Glide.with(this).load(splashUrl).into(imgBig);

        btnBack.setOnClickListener(v -> finish());
    }
}