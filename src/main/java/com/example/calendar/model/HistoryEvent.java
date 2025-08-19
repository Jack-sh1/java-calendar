package com.example.calendar.model;

public class HistoryEvent {
    private int year;
    private String date;
    private String title;
    private String description;
    
    public HistoryEvent() {}
    
    public HistoryEvent(int year, String date, String title, String description) {
        this.year = year;
        this.date = date;
        this.title = title;
        this.description = description;
    }
    
    // Getters and Setters
    public int getYear() {
        return year;
    }
    
    public void setYear(int year) {
        this.year = year;
    }
    
    public String getDate() {
        return date;
    }
    
    public void setDate(String date) {
        this.date = date;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
}