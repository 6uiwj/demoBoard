package com.ming.demoboard.infrastructure;

import com.ming.demoboard.domain.Board;
import com.ming.demoboard.domain.BoardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * RepositoryImpl
 *  - 실제 DB 접근 로직
 *  - 성능 최적화
 *  - 트랜잭션이 아닌 데이터 처리 책임
 *  - 도메인 엔티티 생성/조회 결과를 반환
 *  - 검증은 여기서 하지 않음
 *  - Service는 DB 쿼리에 무지해야 한다.
 *  - 서비스가 기대하는 형태(도메인 엔티티/객체)로 반환
 *  - 필요한 인덱스/페치 전략/배치사이즈 설정은 여기에서 적용
 */

@Repository
@RequiredArgsConstructor
public class BoardRepositoryImpl implements BoardRepository {

    private final BoardJpaRepository boardJpaRepository;

    @Override
    public Optional<Board> findById(String id) {
        return boardJpaRepository.findById(id);
    }

    @Override
    public Page<Board> findAll(Pageable pageable) {
        return boardJpaRepository.findAll(pageable);
    }

    @Override
    public Board save(Board board) {
        return boardJpaRepository.save(board);
    }

    @Override
    public void delete(Board board) {
        boardJpaRepository.delete(board);
    }
}
