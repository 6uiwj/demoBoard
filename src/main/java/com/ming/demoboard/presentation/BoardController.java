package com.ming.demoboard.presentation;

import com.ming.demoboard.application.dto.*;
import com.ming.demoboard.domain.BoardService;
import com.ming.demoboard.global.dto.PagedResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@RequestMapping("/board")
@RestController
public class BoardController {

    private final BoardService boardService;

    /**
     * 게시글 목록 조회
     * @return
     */
    @GetMapping
    public ResponseEntity<PagedResponse<BoardResponseDto>> getAllBoards(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        PagedResponse<BoardResponseDto> response = boardService.getBoards(page, size);

        return ResponseEntity.ok(response);
    }

    /**
     * 게시글 상세 조회
     */
    @GetMapping("/{id}")
    public ResponseEntity<BoardDetailResponseDto> getBoardDetail(@PathVariable UUID id) {
        System.out.println("게시글 상세조회 컨트롤러에서 받음");
        return ResponseEntity.ok()
                .body(boardService.getBoardDetail(id));
    }

    /**
     * 게시글 생성
     */
    @PostMapping
    public ResponseEntity<BoardResponseDto> createBoard(@RequestBody BoardCreateRequestDto boardCreateRequestDto ) {
        return ResponseEntity.ok()
                .body(boardService.insertBoard(boardCreateRequestDto));
    }

    /**
     * 계시글 수정
     */
    @PatchMapping("/{id}")
    public ResponseEntity<BoardResponseDto> updateBoard(@RequestBody BoardUpdateRequestDto boardUpdateRequestDto, @PathVariable UUID id) {
        return ResponseEntity.ok()
                .body(boardService.updateBoard(boardUpdateRequestDto, id));
    }

    /**
     * 게시글 삭제
     */

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBoard(@PathVariable UUID id) {
        boardService.deleteBoard(id);
        return ResponseEntity.ok().build();
    }
}
