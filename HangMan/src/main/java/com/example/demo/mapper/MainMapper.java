package com.example.demo.mapper; 

import java.util.List; 
import org.apache.ibatis.annotations.Mapper; 
import com.example.demo.dto.MainDto; 

@Mapper 
public interface MainMapper {
	
	List<MainDto> findAll();
	
	MainDto getRandomWord();
}