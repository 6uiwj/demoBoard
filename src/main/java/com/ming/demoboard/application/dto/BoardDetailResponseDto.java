package com.ming.demoboard.application.dto;

import com.ming.demoboard.domain.Board;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import java.util.UUID;

@Getter
@AllArgsConstructor(access = AccessLevel.PROTECTED)
@Builder
public class BoardDetailResponseDto {

    private String id;
    private String subject;
    private String content;
    private String user;

    public static BoardDetailResponseDto from(Board board) {
        return BoardDetailResponseDto.builder()
                .id(board.getId())
                .subject(board.getSubject())
                .user(board.getUser())
                .content(board.getContent())
                .build();
    }

//    @Builder
//    public BoardDetailResponseDto(UUID id, String title, String content, String user) {
//        this.id = id;
//        this.title = title;
//        this.content = content;
//        this.user = user;
//    }

}
