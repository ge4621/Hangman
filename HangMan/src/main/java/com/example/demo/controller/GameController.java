package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.GameDto;
import com.example.demo.dto.GuessDto;
import com.example.demo.service.GameService;

@RestController
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping("/start")
    public GameDto startGame() {

        return gameService.startGame();
    }

    @PostMapping("/guess")
    public GameDto guess(
            @RequestBody GuessDto dto) {

        return gameService.guessLetter(
                dto.getLetter());
    }
}