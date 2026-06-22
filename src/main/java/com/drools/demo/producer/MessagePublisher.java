package com.drools.demo.producer;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.listener.ChannelTopic;
import org.springframework.stereotype.Service;

import com.drools.demo.dto.RedisMessageDTO;

@Service
public class MessagePublisher implements MessageProducer {

    private final RedisTemplate<String, Object> redisTemplate;

    private final ChannelTopic topic;

    public MessagePublisher(RedisTemplate<String, Object> redisTemplate, ChannelTopic topic) {
        this.redisTemplate = redisTemplate;
        this.topic = topic;
    }

    @Override
    public void publish(RedisMessageDTO message) {
        redisTemplate.convertAndSend(topic.getTopic(), message);
    }
}
