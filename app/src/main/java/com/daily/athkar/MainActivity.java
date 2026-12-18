package com.daily.athkar;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        renderFeatures();
    }

    private void renderFeatures() {
        LinearLayout container = findViewById(R.id.features_container);
        String[] features = getResources().getStringArray(R.array.features);
        LayoutInflater inflater = LayoutInflater.from(this);
        container.removeAllViews();
        for (int i = 0; i < features.length; i++) {
            View card = inflater.inflate(R.layout.item_feature, container, false);
            TextView index = card.findViewById(R.id.feature_index);
            TextView title = card.findViewById(R.id.feature_title);
            index.setText(String.valueOf(i + 1));
            title.setText(features[i]);
            container.addView(card);
        }
    }
}
