package com.daqiao.ec.util;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;

public class TimeUtil {

    public static Timestamp getTimestampFromString(String timeStr) {
        // 空值校验
        if (timeStr == null || timeStr.trim().isEmpty()) {
            return null;
        }
        // 直接解析 UTC ISO 字符串
        Instant instant = Instant.parse(timeStr);
        // Instant → java.sql.Timestamp
        return Timestamp.from(instant);
    }
}
