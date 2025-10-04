package com.ming.demoboard.application.dto;

import com.ming.demoboard.domain.Board;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Builder
@Getter
@AllArgsConstructor
public class BoardListResponseDto {
//    int page;
//    int size;
//    int totalCount;
    private final List<BoardResponseDto> boards;

    public static BoardListResponseDto from(List<Board> boards) {
        return new BoardListResponseDto(
            boards.stream()
                    .map(BoardResponseDto::from)
                    .toList()
        );
    }
}
