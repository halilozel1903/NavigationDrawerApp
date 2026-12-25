package com.halil.ozel.navigationdrawerapp;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import androidx.appcompat.app.AppCompatActivity;

/** Shows the topic that was selected in the drawer. */
public class TopicActivity extends AppCompatActivity {

    private static final String EXTRA_TITLE = "title";

    static Intent createIntent(Context context, String title) {
        return new Intent(context, TopicActivity.class).putExtra(EXTRA_TITLE, title);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        EdgeToEdge.enable(this, SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT));
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_topic);

        TextView textView = findViewById(R.id.textView);
        textView.setText(getIntent().getStringExtra(EXTRA_TITLE));
    }
}
