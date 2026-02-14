package com.example.a27100279_emotilog;

import java.util.ArrayList;

public class LogsDatabase
{

    private ArrayList<EmotionLog> logsRepo = new ArrayList<>();

    public void addLog(EmotionLog log)
    {
        logsRepo.add(log);
    }

    public ArrayList<EmotionLog> getAllLogs()
    {
        return logsRepo;
    }

}
