package com.example.a27100279_emotilog;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class SummaryActivity extends AppCompatActivity
{
    private TextView totalCount, happyCount, sadCount, excitedCount;
    private LogsDatabase repository;
    private Button return_button;
    private ListView logsListView;


    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);

        // This connects the screen to summary.xml
        setContentView(R.layout.summary);

        logsListView = findViewById(R.id.logsListView);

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

        //the following code is for the listview logic
        ArrayList<EmotionLog> logs = repository.getAllLogs();
        ArrayList<String> displayLogs = new ArrayList<>();

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

        for (int i = logs.size() - 1; i >= 0; i--)
        {
            EmotionLog log = logs.get(i);

            String time = sdf.format(new Date(log.timestamp));
            displayLogs.add(time + "  -  " + log.emotion);
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                displayLogs
        );

        logsListView.setAdapter(adapter);


    }
}

