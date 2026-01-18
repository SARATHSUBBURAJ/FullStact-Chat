package com.youtube.jwt.dao;

import com.youtube.jwt.entity.SingleUserMessageContent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface SingleUserMessageRepositoryDao
        extends JpaRepository<SingleUserMessageContent, Long> {

    // Fetch conversation between two users (both directions)
    List<SingleUserMessageContent>
    findBySenderUserNameAndReceiverUserNameOrSenderUserNameAndReceiverUserName(
            String sender1,
            String receiver1,
            String sender2,
            String receiver2
    );

    @Modifying
    @Transactional
    @Query("UPDATE SingleUserMessageContent m " +
            "SET m.isRead = true " +
            "WHERE m.senderUserName = :senderName " +
            "AND m.receiverUserName = :receiverName " +
            "AND m.isRead = false")
    int markMessagesAsRead(
            @Param("senderName") String senderName,  // opposite user
            @Param("receiverName") String receiverName  // current user
    );


    @Modifying
    @Transactional
    @Query("UPDATE SingleUserMessageContent m " +
            "SET m.messageContent = :newContent " +
            "WHERE m.id = :messageId")
    int editMessage(@Param("messageId") Long messageId,
                    @Param("newContent") String newContent);


    @Modifying
    @Transactional
    @Query("UPDATE SingleUserMessageContent m " +
            "SET m.isRead = false " +
            "WHERE m.id = :messageId")
    int markMessageAsUnread(@Param("messageId") Long messageId);

    @Query(
            "SELECT m FROM SingleUserMessageContent m " +
                    "WHERE m.senderUserName = :userName OR m.receiverUserName = :userName " +
                    "ORDER BY m.sentAt DESC"
    )
    List<SingleUserMessageContent> findAllChatsForUser(
            @Param("userName") String userName
    );
}
