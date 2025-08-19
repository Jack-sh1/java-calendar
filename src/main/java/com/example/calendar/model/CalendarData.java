package com.example.calendar.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class CalendarData {
    private LocalDate currentDate;
    private LunarInfo lunarInfo;
    private FortuneInfo fortuneInfo;
    private List<HistoryEvent> historyEvents;
    
    public CalendarData() {
        this.currentDate = LocalDate.now();
    }
    
    public CalendarData(LocalDate currentDate, LunarInfo lunarInfo, 
                       FortuneInfo fortuneInfo, List<HistoryEvent> historyEvents) {
        this.currentDate = currentDate;
        this.lunarInfo = lunarInfo;
        this.fortuneInfo = fortuneInfo;
        this.historyEvents = historyEvents;
    }
    
    // 格式化日期
    public String getFormattedDate() {
        return currentDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }
    
    // 获取星期
    public String getDayOfWeek() {
        String[] days = {"星期日", "星期一", "星期二", "星期三", "星期四", "星期五", "星期六"};
        return days[currentDate.getDayOfWeek().getValue() % 7];
    }
    
    // 获取日期数字
    public int getDayNumber() {
        return currentDate.getDayOfMonth();
    }
    
    // Getters and Setters
    public LocalDate getCurrentDate() {
        return currentDate;
    }
    
    public void setCurrentDate(LocalDate currentDate) {
        this.currentDate = currentDate;
    }
    
    public LunarInfo getLunarInfo() {
        return lunarInfo;
    }
    
    public void setLunarInfo(LunarInfo lunarInfo) {
        this.lunarInfo = lunarInfo;
    }
    
    public FortuneInfo getFortuneInfo() {
        return fortuneInfo;
    }
    
    public void setFortuneInfo(FortuneInfo fortuneInfo) {
        this.fortuneInfo = fortuneInfo;
    }
    
    public List<HistoryEvent> getHistoryEvents() {
        return historyEvents;
    }
    
    public void setHistoryEvents(List<HistoryEvent> historyEvents) {
        this.historyEvents = historyEvents;
    }
}