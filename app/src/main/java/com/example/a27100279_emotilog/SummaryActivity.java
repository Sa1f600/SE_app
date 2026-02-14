package com.example.a27100279_emotilog;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SummaryActivity extends AppCompatActivity
{
    private TextView totalCount, happyCount, sadCount, excitedCount;
    private LogsDatabase repository;

    private Button return_button;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);

        // This connects the screen to summary.xml
        setContentView(R.layout.summary);

        totalCount = findViewById(R.id.tvTotal);
        happyCount = findViewById(R.id.tvHappy);
        sadCount = findViewById(R.id.tvSad);
        excitedCount = findViewById(R.id.tvExcited);

        return_button = findViewById(R.id.return_button);

        repository = LogsDatabase.getInstance();;

        totalCount.setText("Total: " + repository.getAllLogs().size());
        happyCount.setText("Happy: " + repository.getHappyCount());
        sadCount.setText("Sad: " + repository.getSadCount());
        excitedCount.setText("Excited: " + repository.getExcitedCount());

        return_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                //this is the code for moving into the main activity layout
                Intent intent = new Intent(SummaryActivity.this , MainActivity.class);
                startActivity(intent);
            }
        });

    }
}

