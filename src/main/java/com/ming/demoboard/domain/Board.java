package com.ming.demoboard.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import lombok.*;

import java.util.UUID;

@Entity
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Board {

    @Id
    @Column(unique = true, nullable = false, updatable = false)
    private String id;

    @Column(nullable = false)
    private String subject;

    @Column(nullable = false)
    private String content;

    @Column(nullable = false)
    private String user; //user1: board N

    @PrePersist
    private void generateUUID() {
        if(this.id == null) {
            this.id  =UUID.randomUUID().toString();
        }
    }

    public static Board of(String subject, String content, String user) {
        //return new Board(subject, content, user);
        Board board = new Board();
        board.subject = subject;
        board.content = content;
        board.user = user;
        return board;
    }



    public void changeBoard (String content) {
        this.content = content;

    }



}
