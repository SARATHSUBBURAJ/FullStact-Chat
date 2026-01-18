package com.youtube.jwt.controller;


import com.youtube.jwt.entity.ClientsTotalChat;
import com.youtube.jwt.service.ClientsChatContent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/clients")
public class ClientTotalChatController {

    @Autowired
    ClientsChatContent clientsChatContent;

    @GetMapping("/chats/{clientUserName}")
    public List<ClientsTotalChat> getClientTotalChats(@PathVariable String clientUserName) {
        return clientsChatContent.getClientsTotalChatContent(clientUserName);
    }
}
