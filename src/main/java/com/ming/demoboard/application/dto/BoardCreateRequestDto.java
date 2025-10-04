package com.ming.demoboard.application.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class BoardCreateRequestDto {
    private String subject;
    private String content;
    private String user;

}
