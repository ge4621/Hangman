package com.example.demo.service;

import java.util.HashSet;

import org.springframework.stereotype.Service;

import com.example.demo.dto.GameDto;
import com.example.demo.dto.MainDto;

@Service
public class GameService {

	private final MainService mainService;

	private GameDto game;

	public GameService(MainService mainService) {
		this.mainService = mainService;
	}

	public GameDto startGame() {

		MainDto wordDto = mainService.getRandomWord();

		String answer = wordDto.getWord().toUpperCase();

		game = new GameDto();

		game.setAnswerWord(answer);
		game.setRemainLife(6);
		game.setGuessedLetters(new HashSet<>());

		game.setGameOver(false);
		game.setWin(false);

		game.setCurrentWord(createMask(answer));

		return game;
	}

	private String createMask(String word) {

		StringBuilder sb = new StringBuilder();

		for(int i=0;i<word.length();i++) {
			sb.append("_");
		}

		return sb.toString();
	}

	public GameDto guessLetter(String input) {
		if(input == null || input.length() != 1) {
		    return game;
		}
		
		if(game.isGameOver()) {
		    return game;
		}

	    char letter = Character.toUpperCase(input.charAt(0));
	    
	    if(!Character.isLetter(letter)) {
	        return game;
	    }

	    if(!game.getGuessedLetters().contains(letter)) {
	        game.getGuessedLetters().add(letter);
	        if(!containsLetter(letter)) {
	            game.setRemainLife(game.getRemainLife()- 1);
	        }
	    }
	    updateCurrentWord();
	    checkGameStatus();

	    return game;
	}
	
	private void updateCurrentWord() {

		StringBuilder sb = new StringBuilder();

		String answer = game.getAnswerWord();

		for(char c : answer.toCharArray()) {
			if(game.getGuessedLetters().contains(c)) {
				sb.append(c);
			}else {
				sb.append("_");
			}
		}

		game.setCurrentWord(sb.toString());
	}
	
	private void checkGameStatus() {

	    if(game.getCurrentWord().equals(game.getAnswerWord())) {
	        game.setWin(true);
	        game.setGameOver(true);
	        game.setResultMessage("축하합니다. 정답입니다.");
	        return;
	    }

	    if(game.getRemainLife() <= 0) {
	        game.setGameOver(true);
	        game.setWin(false);
	        game.setResultMessage("게임 오버. 정답은 " + game.getAnswerWord());
	    }
	}
	
	private boolean containsLetter(char letter) {
	    return game.getAnswerWord().indexOf(letter) >= 0;
	}
}
