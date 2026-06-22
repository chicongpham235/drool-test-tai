package com.drools.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RedisMessageDTO {
    private String ruleName;
    private byte[] ruleData;
}
