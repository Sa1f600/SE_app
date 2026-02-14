package com.example.a27100279_emotilog;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity
{
    private Button happy_button, sad_button, excited_button, summary_button;
    private LogsDatabase repository;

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

        repository = LogsDatabase.getInstance();;
        happy_button = findViewById(R.id.happy_button);
        sad_button = findViewById(R.id.sad_button);
        excited_button = findViewById(R.id.excited_button);
        summary_button = findViewById(R.id.summary_button);

        happy_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logEmotion("Happy");
            }
        });

        sad_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logEmotion("Sad");
            }
        });

        excited_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logEmotion("Excited");
            }
        });

        summary_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                //this is the code for moving into the summary layout
                Intent intent = new Intent(MainActivity.this, SummaryActivity.class);
                startActivity(intent);
            }
        });

    }

    private void logEmotion(String emotion)
    {
        long time_in_long = System.currentTimeMillis(); // REAL time for storage
        EmotionLog log = new EmotionLog(emotion, time_in_long); //create a log object
        repository.addLog(log); // i add the log to the repository

        String time = new SimpleDateFormat("HH:mm:ss", Locale.getDefault())
                .format(new Date());

        Toast.makeText(this, "Logged " + emotion + " at " + time, Toast.LENGTH_SHORT).show();

    }
}