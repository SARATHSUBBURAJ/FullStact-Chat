package com.youtube.jwt.service;


import com.youtube.jwt.dao.SingleUserMessageRepositoryDao;
import com.youtube.jwt.entity.SingleUserMessageContent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PrivateMessageService {

    @Autowired
    SingleUserMessageRepositoryDao singleUserMessageRepositoryDao;

    public SingleUserMessageContent sendPrivateMessage(String receiverUserName, String senderUserName, String message) {

        SingleUserMessageContent msg = new SingleUserMessageContent();

        msg.setSenderUserName(senderUserName);
        msg.setReceiverUserName(receiverUserName);
        msg.setMessageContent(message);
        msg.setRead(false);
        msg.setSentAt(LocalDateTime.now());

        return singleUserMessageRepositoryDao.save(msg);
    }


    public List<SingleUserMessageContent> getPrivateMessage(
            String receiverName,
            String senderName
    ) {
        return singleUserMessageRepositoryDao
                .findBySenderUserNameAndReceiverUserNameOrSenderUserNameAndReceiverUserName(
                        senderName,
                        receiverName,
                        receiverName,
                        senderName
                );
    }

    public String markAsRead(String senderName, String receiverName) {
        int updatedCount = singleUserMessageRepositoryDao.markMessagesAsRead(senderName, receiverName);
        return updatedCount + " messages marked as read";
    }


    public String markMessageAsUnread(Long messageId) {
        int updatedRows = singleUserMessageRepositoryDao.markMessageAsUnread(messageId);
        if (updatedRows > 0) {
            return "Message marked as unread successfully";
        } else {
            return "Message not found";
        }
    }

    public String editSentMessage(Long messageId, String newContent) {
        int updatedRows = singleUserMessageRepositoryDao.editMessage(messageId, newContent);
        if (updatedRows > 0) {
            return "Message updated successfully";
        } else {
            return "Message not found";
        }
    }

    public String deleteSentMessage(Long messageId) {
        if (!singleUserMessageRepositoryDao.existsById(messageId)) {
            return "Message not found";
        }

        singleUserMessageRepositoryDao.deleteById(messageId);
        return "Message deleted successfully";
    }
}