package com.youtube.jwt.service;

import com.youtube.jwt.dao.SingleUserMessageRepositoryDao;
import com.youtube.jwt.entity.ClientsTotalChat;
import com.youtube.jwt.entity.SingleUserMessageContent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ClientsChatContent {

    @Autowired
    private SingleUserMessageRepositoryDao singleUserMessageRepositoryDao;

    public List<ClientsTotalChat> getClientsTotalChatContent(String clientUserName) {
        List<SingleUserMessageContent> messages = singleUserMessageRepositoryDao.findAllChatsForUser(clientUserName);
        Map<String, ClientsTotalChat> chatMap = new LinkedHashMap<>();
        for (SingleUserMessageContent msg : messages) {
            String otherUser = msg.getSenderUserName().equals(clientUserName) ? msg.getReceiverUserName() : msg.getSenderUserName();
            if (!chatMap.containsKey(otherUser)) {
                ClientsTotalChat dto = new ClientsTotalChat(otherUser, msg.getMessageContent(), msg.isRead() ? "true" : "false", msg.getSentAt());
                chatMap.put(otherUser, dto);
            }
        }
        return new ArrayList<>(chatMap.values());
    }
}