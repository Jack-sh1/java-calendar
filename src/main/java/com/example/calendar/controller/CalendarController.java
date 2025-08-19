package com.example.calendar.controller;

import com.example.calendar.model.CalendarData;
import com.example.calendar.service.CalendarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Controller
public class CalendarController {
    
    @Autowired
    private CalendarService calendarService;
    
    @GetMapping("/")
    public String index(Model model) {
        CalendarData calendarData = calendarService.getCalendarData();
        model.addAttribute("calendarData", calendarData);
        return "calendar";
    }
    
    @GetMapping("/calendar")
    public String calendar(@RequestParam(required = false) String date, Model model) {
        CalendarData calendarData;
        
        if (date != null && !date.isEmpty()) {
            try {
                LocalDate selectedDate = LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                calendarData = calendarService.getCalendarDataForDate(selectedDate);
            } catch (Exception e) {
                calendarData = calendarService.getCalendarData();
            }
        } else {
            calendarData = calendarService.getCalendarData();
        }
        
        model.addAttribute("calendarData", calendarData);
        return "calendar";
    }
}