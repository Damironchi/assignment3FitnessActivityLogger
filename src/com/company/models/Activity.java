package com.company.models;
import java.time.LocalDate;

public class Activity {
    private int id;
    private int userId;
    private String type;
    private int duration;
    private LocalDate date;

    public Activity(int userId, String type, int duration) {
        this.userId = userId;
        this.type = type;
        this.duration = duration;
        this.date = LocalDate.now();
    }
    
    public int getDuration() { return duration; }
    public String getType() { return type; }
}