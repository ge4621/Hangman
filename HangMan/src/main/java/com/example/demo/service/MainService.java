package com.example.demo.service; 

import java.util.List; 
import org.springframework.stereotype.Service; 
import com.example.demo.dto.MainDto; 
import com.example.demo.mapper.MainMapper; 

@Service 
public class MainService {
	
	private final MainMapper mainMapper;
	
	public MainService(MainMapper mainMapper) {
		this.mainMapper = mainMapper; 
	} 
	
	public List<MainDto> findAll(){
		return mainMapper.findAll(); 
	} 
	
	public MainDto getRandomWord() {
		return mainMapper.getRandomWord();
	}
}