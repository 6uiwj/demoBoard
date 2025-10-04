package com.ming.demoboard.application;

import com.ming.demoboard.application.dto.*;
import com.ming.demoboard.domain.Board;
import com.ming.demoboard.domain.BoardRepository;
import com.ming.demoboard.domain.BoardService;

import com.ming.demoboard.exception.BoardNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * ServiceImpl
 * - 비즈니스 결과를 만들어냄
 * - 트랜잭션 경계를 정의
 * - 권한/유효성 검사, 비즈니스 규칙 적용, 이벤트 발행, 외부 API 호출
 * - 여러 Repository를 조합해서 도메인 행위 완성
 */
@RequiredArgsConstructor
@Service
public class BoardServiceImpl implements BoardService {

    private final BoardRepository boardRepository;


    /**
     * 게시글 상세조회
     * @param id
     * @return
     */
    @Transactional(readOnly = true)
    @Override
    public BoardDetailResponseDto getBoardDetail(UUID id) {
        Board board = boardRepository.findById(id).orElseThrow(BoardNotFoundException::new);

        return BoardDetailResponseDto.from(board);

//        return BoardDetailResponseDto.builder()
//                .id(board.getId())
//                .title(board.getSubject())
//                .user(board.getUser())
//                .build();

    }

    /**
     * 전체 게시글 조회
     * @return
     */
    @Transactional(readOnly = true)
    @Override
    public BoardListResponseDto getBoards() {
        List<Board> boards = boardRepository.findAll();

        return BoardListResponseDto.from(boards);
    }

    @Transactional
    @Override
    public BoardResponseDto insertBoard(BoardCreateRequestDto requestDto) {
        Board board = Board.of(requestDto.getSubject(), requestDto.getContent(), requestDto.getUser());
        Board savedBoard = boardRepository.save(board);
        return BoardResponseDto.from(savedBoard);

    }

    @Transactional
    @Override
    public BoardResponseDto updateBoard(BoardUpdateRequestDto updateRequestDto) {
        Board getBoard = boardRepository.findById(updateRequestDto.getId()).orElseThrow(BoardNotFoundException::new);
            getBoard.changeBoard(updateRequestDto.getContent());
            return BoardResponseDto.from(getBoard);


    }

    @Transactional
    @Override
    public void deleteBoard(UUID id) {
        Board board = boardRepository.findById(id).orElseThrow(BoardNotFoundException::new);
        boardRepository.delete(board);
    }
}
