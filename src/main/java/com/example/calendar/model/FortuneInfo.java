package com.example.calendar.model;

public class FortuneInfo {
    private String overall;
    private String work;
    private String health;
    private String lucky;
    private String unlucky;
    private String suitable;
    private String avoid;
    
    public FortuneInfo() {}
    
    public FortuneInfo(String overall, String work, String health, String lucky, 
                      String unlucky, String suitable, String avoid) {
        this.overall = overall;
        this.work = work;
        this.health = health;
        this.lucky = lucky;
        this.unlucky = unlucky;
        this.suitable = suitable;
        this.avoid = avoid;
    }
    
    // Getters and Setters
    public String getOverall() {
        return overall;
    }
    
    public void setOverall(String overall) {
        this.overall = overall;
    }
    
    public String getWork() {
        return work;
    }
    
    public void setWork(String work) {
        this.work = work;
    }
    
    public String getHealth() {
        return health;
    }
    
    public void setHealth(String health) {
        this.health = health;
    }
    
    public String getLucky() {
        return lucky;
    }
    
    public void setLucky(String lucky) {
        this.lucky = lucky;
    }
    
    public String getUnlucky() {
        return unlucky;
    }
    
    public void setUnlucky(String unlucky) {
        this.unlucky = unlucky;
    }
    
    public String getSuitable() {
        return suitable;
    }
    
    public void setSuitable(String suitable) {
        this.suitable = suitable;
    }
    
    public String getAvoid() {
        return avoid;
    }
    
    public void setAvoid(String avoid) {
        this.avoid = avoid;
    }
}