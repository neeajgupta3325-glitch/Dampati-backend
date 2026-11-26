
package org.dampati.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Column;
import java.util.Set;
import java.util.HashSet;


@Entity
@Table(name = "messages")
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    public void setId(Long id) {
        this.id = id;
    }

    public void setSentAt(LocalDateTime sentAt) {
        this.sentAt = sentAt;
    }

    @ElementCollection
    @CollectionTable(
            name = "message_deletions",
            joinColumns = @JoinColumn(name = "message_id")
    )
    @Column(name = "user_id")
    private Set<Long> deletedForUserIds = new HashSet<>();

    @Column(name = "deleted_for_everyone", nullable = false)
    private boolean deletedForEveryone = false;

    public Set<Long> getDeletedForUserIds() {
        return deletedForUserIds;
    }

    public void setDeletedForUserIds(Set<Long> deletedForUserIds) {
        this.deletedForUserIds = deletedForUserIds;
    }

    public boolean isDeletedForEveryone() {
        return deletedForEveryone;
    }

    public void setDeletedForEveryone(boolean deletedForEveryone) {
        this.deletedForEveryone = deletedForEveryone;
    }


    @ManyToOne
    @JoinColumn(name = "sender_id", nullable = false)
    private User sender;

    @ManyToOne
    @JoinColumn(name = "receiver_id", nullable = false)
    private User receiver;

    @Column(nullable = false, length = 2000)
    private String content;

    private LocalDateTime sentAt;

    @Column(name = "is_seen", nullable = false, columnDefinition = "boolean default false")
    private boolean seen = false;


    @PrePersist
    public void onCreate() {
        sentAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public User getSender() {
        return sender;
    }

    public void setSender(User sender) {
        this.sender = sender;
    }

    public User getReceiver() {
        return receiver;
    }

    public void setReceiver(User receiver) {
        this.receiver = receiver;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public boolean isSeen() {
        return seen;
    }

    public void setSeen(boolean seen) {
        this.seen = seen;
    }
}
