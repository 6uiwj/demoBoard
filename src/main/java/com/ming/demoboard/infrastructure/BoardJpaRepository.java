package com.ming.demoboard.infrastructure;

import com.ming.demoboard.domain.Board;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BoardJpaRepository extends JpaRepository<Board, String> {
}
