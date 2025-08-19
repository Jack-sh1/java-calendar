package com.example.calendar.model;

public class LunarInfo {
    private String year;
    private String month;
    private String day;
    
    public LunarInfo() {}
    
    public LunarInfo(String year, String month, String day) {
        this.year = year;
        this.month = month;
        this.day = day;
    }
    
    // Getters and Setters
    public String getYear() {
        return year;
    }
    
    public void setYear(String year) {
        this.year = year;
    }
    
    public String getMonth() {
        return month;
    }
    
    public void setMonth(String month) {
        this.month = month;
    }
    
    public String getDay() {
        return day;
    }
    
    public void setDay(String day) {
        this.day = day;
    }
}