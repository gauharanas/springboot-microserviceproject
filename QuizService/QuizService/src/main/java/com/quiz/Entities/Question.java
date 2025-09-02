package com.quiz.Entities;

import lombok.*;


@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Question {

    private Long Id;

    private String questions;

    private  Long quizId;

}
