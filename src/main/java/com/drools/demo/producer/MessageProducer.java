package com.drools.demo.producer;

import com.drools.demo.dto.RedisMessageDTO;

public interface MessageProducer {
    void publish(RedisMessageDTO message);
}
