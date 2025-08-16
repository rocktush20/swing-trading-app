package com.Algo.TradingApp.service;

import java.io.InputStream;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.annotation.PostConstruct;
import lombok.Getter;

@Getter
@Service
public class HolidayService {

    private List<String> holidays;

    @PostConstruct
    private void getMarketHolidays() {
        String key = "holidays";
        try {
            holidays = (List<String>) loadJsonAsMap().get(key);

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public boolean isMarketHoliday() {
        ZonedDateTime specificZoneTime = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String currentDate = specificZoneTime.format(formatter);

        if(holidays != null && holidays.contains(currentDate)) {
            return true;
        }
        return false;
    }

    private Map<String, Object> loadJsonAsMap() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        InputStream is = new ClassPathResource("holidays.json").getInputStream();
        return mapper.readValue(is, new TypeReference<Map<String, Object>>() {});
    }
}
