package com.example.demo.dto;

import java.util.Set;

import lombok.Data;

@Data
public class GameDto {

	private String answerWord;

	private String currentWord;

	private int remainLife;

	private Set<Character> guessedLetters;

	private boolean gameOver;

	private boolean win;
	
	private String resultMessage;
}
