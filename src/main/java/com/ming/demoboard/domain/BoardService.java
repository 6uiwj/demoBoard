package com.ming.demoboard.domain;

import com.ming.demoboard.application.dto.*;

import java.util.UUID;

public interface BoardService {

    BoardDetailResponseDto getBoardDetail(UUID id);
    BoardListResponseDto getBoards();
    BoardResponseDto insertBoard(BoardCreateRequestDto board);
    BoardResponseDto updateBoard(BoardUpdateRequestDto board);
    void deleteBoard(UUID id);
}
