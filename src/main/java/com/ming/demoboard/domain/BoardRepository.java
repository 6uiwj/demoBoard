package com.ming.demoboard.domain;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * BoardRepository : 도메이 관점에서의 추상화 된 저장소 계약?
 *     - 필요한 CRUD Method 작성
 *     - 메서드 명을 JPA가 제공하는 방식이 아닌 도메인 언어로 작성권장 (기술(JPA) 노출 금지/최소화)
 *     - 서비스에서 필요로하는 메서드(api 명세서 참조)
 *
 *
 * BoardJpaRepository - JpaRepository 상속
 * BoardRepositoryImpl (implement BoardRepository) - BoardJpaRepository DI
 */

/**
 * 필요한 것 생각해보기
 * 1. 게시판 목록 조회
 * 2. 게시글 상세 조회
 * 3. 게시글 수정
 * 4. 게시글 삭제
 */

//제일 먼저 작성
public interface BoardRepository {

   Optional<Board> findById(String id); // -> findBoardById
   Page<Board> findAll(Pageable pageable); // -> findAllBoards
   Board save(Board board);
   void delete(Board board);

    /**
     * 고민
     * update랑 insert를 여기서 정의해야하는가?
     * id로 조회를 한 다음 데이터가 없으면 insert, 있으면 update하는 방식으로 하지 않나?
     * 만약 여기서 정의해야 한다면 update와 insert를 두는 이유는?
     */
}
