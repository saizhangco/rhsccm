package com.daqiao.ec.config;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Data
@Component
public class SystemEnv {

    public static String getTerminalId() {
        String terminalId = System.getenv("TerminalId");
        if (StringUtils.hasText(terminalId)) {
            return terminalId;
        }
        return "EW01";
    }

}
