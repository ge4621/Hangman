package com.example.demo.controller; 

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.demo.dto.MainDto;
import com.example.demo.service.MainService; 

@Controller
public class MainController {

    private final MainService mainService;

    public MainController(MainService mainService) {
    	this.mainService = mainService;
    }

    @GetMapping("/")
    public String main() {
        return "main";
    }
    
    @ResponseBody
    @RequestMapping("/words")
    public List<MainDto> getWords() {
        return mainService.findAll();
    }
    
    @ResponseBody
    @GetMapping("/random")
    public MainDto getRandomWord() {
    	return mainService.getRandomWord();
    }
}
