package com.ming.demoboard.application.dto;

import com.ming.demoboard.domain.Board;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.util.UUID;

@Getter
@Builder
@AllArgsConstructor
public class BoardResponseDto {
    private String id;
    private String subject;
    private String content;
    private String user;



    public static BoardResponseDto from(Board board) {
        return BoardResponseDto.builder()
        .id(board.getId())
        .subject(board.getSubject())
        .content(board.getContent())
        .user(board.getUser())
        .build();
    }
}
