package com.example.calendar.service;

import com.example.calendar.model.CalendarData;
import com.example.calendar.model.FortuneInfo;
import com.example.calendar.model.HistoryEvent;
import com.example.calendar.model.LunarInfo;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Service
public class CalendarService {
    
    public CalendarData getCalendarData() {
        CalendarData calendarData = new CalendarData();
        
        // 设置农历信息
        LunarInfo lunarInfo = new LunarInfo("乙巳(蛇)年", "闰六月", "廿七");
        calendarData.setLunarInfo(lunarInfo);
        
        // 设置运势信息
        FortuneInfo fortuneInfo = new FortuneInfo(
            "限于经络时间来不及来求人满",
            "乙酉人提拔",
            "冲猪(癸亥)煞东",
            "王子 天后 除神 鸣犬",
            "月建 小时 土府 复日 五虚 八专 阴错",
            "祭祀 裁衣 安门 纳财 打扫 进人口 作灶 纳畜 造畜",
            "安床 动土 安葬 开业 合帐"
        );
        calendarData.setFortuneInfo(fortuneInfo);
        
        // 设置历史事件
        List<HistoryEvent> historyEvents = Arrays.asList(
            new HistoryEvent(14, "8月19日", "罗马帝国大火事件", "罗马皇帝尼禄统治时期发生大火"),
            new HistoryEvent(1662, "8月19日", "法国皇室物理学家", "近代物理学的奠基者布莱兹·帕斯卡逝世"),
            new HistoryEvent(1727, "8月19日", "黑尔维修家族科学家", "黑尔维修观察到科学仪器的精确性"),
            new HistoryEvent(1961, "8月19日", "苏联宇航员", "苏联宇航员季托夫进行第二次载人航天飞行")
        );
        calendarData.setHistoryEvents(historyEvents);
        
        return calendarData;
    }
    
    public CalendarData getCalendarDataForDate(LocalDate date) {
        CalendarData calendarData = getCalendarData();
        calendarData.setCurrentDate(date);
        return calendarData;
    }
}