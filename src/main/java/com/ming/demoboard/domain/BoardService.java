package com.ming.demoboard.domain;

import com.ming.demoboard.application.dto.*;
import com.ming.demoboard.global.dto.PagedResponse;

import java.util.UUID;

public interface BoardService {

    BoardDetailResponseDto getBoardDetail(UUID id);
    PagedResponse<BoardResponseDto> getBoards(int page, int size);
    BoardResponseDto insertBoard(BoardCreateRequestDto board);
    BoardResponseDto updateBoard(BoardUpdateRequestDto board, UUID id);
    void deleteBoard(UUID id);
}
