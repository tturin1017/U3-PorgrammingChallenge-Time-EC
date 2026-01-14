package com.example.project;


public class Time{
    //PRIVATE INSTANCE VARIABLES HERE
    private int hour;
    private int minute;
    private int seconds;

    //CONSTRUCTOR HERE 
    public Time() {}
    //constructure should take in 3 parameters (int hour, int minute, int seconds)
    public Time(int hour, int minute, int seconds) {
        this.hour = hour;
        this.minute = minute;
        this.seconds = seconds;
    }

    public String info(){
        String h;
        String m;
        String s;
        if (hour < 10) {
            h = "0" + hour;
        } else {
            h = "" + hour;
        }
        if (minute < 10) {
            m = "0" + minute;
        } else {
            m = "" + minute;
        }
        if (seconds < 10) {
            s = "0" + seconds;
        } else {
            s = "" + seconds;
        }
        return h + ":" + m + ":" + s;
    }


    public void tick(){
        seconds++;
        if (seconds == 60) {
            seconds = 0;
            minute++;
            if (minute == 60) {
                minute = 0;
                hour++;
                if (hour == 24) {
                    hour = 0;
                }
            }
        }
    }


    public void add(Time time2){
       this.seconds += time2.seconds;
       this.minute += time2.minute;
       this.hour += time2.hour;
       
       if (this.seconds >= 60) {
            this.minute += this.seconds / 60;
            this.seconds = this.seconds % 60;
       }
       if (this.minute >= 60) {
            this.hour += this.minute / 60;
            this.minute = this.minute % 60;
       }
       if (this.hour >= 24) {
            this.hour = this.hour % 24;
       }
    }
}

