package com.ming.demoboard.application;

import com.ming.demoboard.application.dto.*;
import com.ming.demoboard.domain.Board;
import com.ming.demoboard.domain.BoardRepository;
import com.ming.demoboard.domain.BoardService;

import com.ming.demoboard.exception.BoardNotFoundException;
import com.ming.demoboard.global.dto.PagedResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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
        System.out.println("게시글 상세 조회 서비스로 넘어옴 : "+ id);
        String covertedUUID = id.toString();
        Board board = boardRepository.findById(covertedUUID).orElseThrow(BoardNotFoundException::new);
        System.out.println(board.getContent());
        return BoardDetailResponseDto.from(board);

    }

    /**
     * 전체 게시글 조회
     * @return
     */
    @Transactional(readOnly = true)
    @Override
    public PagedResponse<BoardResponseDto> getBoards(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Board> boards = boardRepository.findAll(pageable);

        List<BoardResponseDto> PagedBoards = boards.getContent().stream().map(BoardResponseDto::from)
                .toList();

        return PagedResponse.success(PagedBoards, page, size, boards.hasNext());
    }

    /**
     * 게시글 생성
     * @param requestDto
     * @return
     */
    @Transactional
    @Override
    public BoardResponseDto insertBoard(BoardCreateRequestDto requestDto) {
        Board board = Board.of(requestDto.getSubject(), requestDto.getContent(), requestDto.getUser());
        Board savedBoard = boardRepository.save(board);
        return BoardResponseDto.from(savedBoard);

    }

    /**
     * 게시글 수정
     * @param updateRequestDto
     * @param id
     * @return
     */
    @Transactional
    @Override
    public BoardResponseDto updateBoard(BoardUpdateRequestDto updateRequestDto, UUID id) {
        String covertedUUID = id.toString();
        Board getBoard = boardRepository.findById(covertedUUID).orElseThrow(BoardNotFoundException::new);
            getBoard.changeBoard(updateRequestDto.getContent());
            return BoardResponseDto.from(getBoard);
    }

    /**
     * 게시글 삭제
     * @param id
     */
    @Transactional
    @Override
    public void deleteBoard(UUID id) {
        String covertedUUID = id.toString();
        Board board = boardRepository.findById(covertedUUID).orElseThrow(BoardNotFoundException::new);
        boardRepository.delete(board);
    }
}
