package com.ming.demoboard.application.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@NoArgsConstructor
public class BoardUpdateRequestDto {
    private UUID id;
    private String content;

}
