package com.example.a27100279_emotilog;

import java.util.ArrayList;

public class LogsDatabase
{
    //this is important for a singleton. I don't want new instances of LogsDataBase.
    //ONLY ONE LOGS REPOSITORY (logsRepo) which will not change among diff activities
    private static LogsDatabase instance;
    private ArrayList<EmotionLog> logsRepo;

    private int happy = 0;
    private int sad = 0;
    private int excited = 0;


    private LogsDatabase() // private -> no one can new it
    {
        logsRepo = new ArrayList<>();
    }

    public static LogsDatabase getInstance()  // global access point
    {
        if (instance == null) //first time it is null but once it is created, it will return instance
        {
            instance = new LogsDatabase();
        }
        return instance;
    }
    public void addLog(EmotionLog log)
    {
        if (log.emotion.equals("Happy"))
        {
            happy++;
        }
        else if(log.emotion.equals("Sad"))
        {
            sad++;
        }
        else if(log.emotion.equals("Excited"))
        {
            excited++;
        }
        logsRepo.add(log);
    }

    public ArrayList<EmotionLog> getAllLogs()
    {
        return logsRepo;
    }

    public int getHappyCount() { return happy; }
    public int getSadCount() { return sad; }
    public int getExcitedCount() { return excited; }

}
