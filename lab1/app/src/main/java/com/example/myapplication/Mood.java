package com.example.myapplication;

import java.util.Date;

// Abstract base class representing a Mood
public abstract class Mood {

    private Date date;


    public Mood() {
        this.date = new Date();
    }


    public Mood(Date date) {
        this.date = date;
    }


    public Date getDate() {
        return date;
    }


    public void setDate(Date date) {
        this.date = date;
    }


    public abstract String getMood();
}
