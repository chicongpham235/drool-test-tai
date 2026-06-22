package com.drools.demo.consumer;

import java.io.IOException;

import org.springframework.data.redis.connection.Message;
import org.springframework.stereotype.Service;

import com.drools.demo.dto.RedisMessageDTO;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.data.redis.connection.MessageListener;
import org.springframework.data.redis.listener.ChannelTopic;

@Service
public class MessageSubscriber implements MessageListener {

    private final ChannelTopic topic;

    public MessageSubscriber(ChannelTopic topic) {
        this.topic = topic;
    }

    @Override
    public void onMessage(Message message, byte[] pattern) {
        ObjectMapper objectMapper = new ObjectMapper();

        if (!new String(message.getChannel()).equals(topic.getTopic()))
            return;

        try {
            RedisMessageDTO droolMessage = objectMapper.readValue(message.getBody(), RedisMessageDTO.class);
            System.out.println("Received message: " + droolMessage.getRuleName());
        } catch (IOException e) {
        }

    }
}
