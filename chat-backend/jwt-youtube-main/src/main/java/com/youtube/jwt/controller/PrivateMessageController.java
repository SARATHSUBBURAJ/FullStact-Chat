package com.youtube.jwt.controller;

import com.youtube.jwt.entity.SingleUserMessageContent;
import com.youtube.jwt.service.PrivateMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class PrivateMessageController {

    @Autowired
    PrivateMessageService privateMessageService;

    @PostMapping("/sendMessage/{recieverName}/{senderName}")
    public SingleUserMessageContent sendPrivateMessage(@PathVariable String recieverName, @PathVariable String senderName, @RequestBody String message) {
        return privateMessageService.sendPrivateMessage(recieverName,senderName,message);
    }

    @GetMapping("/sentMessages/{recieverName}/{senderName}")
    public List<SingleUserMessageContent> getPrivateMessages(
            @PathVariable("recieverName") String receiverName,
            @PathVariable("senderName") String senderName
    ) {
        return privateMessageService.getPrivateMessage(receiverName, senderName);
    }

    @PostMapping("/markAsRead/{senderName}/{receiverName}")
    public String markAsRead(
            @PathVariable String senderName,
            @PathVariable String receiverName
    ) {
        return privateMessageService.markAsRead(senderName, receiverName);
    }

    @PostMapping("/markMessageAsUnread/{messageId}")
    public String markMessageAsUnread(@PathVariable Long messageId) {
        return privateMessageService.markMessageAsUnread(messageId);
    }

    @PutMapping("/editSentMessage/{messageId}")
    public String editSentMessage(@PathVariable Long messageId,
                                  @RequestBody String newContent) {
        return privateMessageService.editSentMessage(messageId, newContent);
    }

    @DeleteMapping("/deleteSentMessage/{messageId}")
    public String deleteSentMessage(@PathVariable Long messageId) {
        return privateMessageService.deleteSentMessage(messageId);
    }
}
