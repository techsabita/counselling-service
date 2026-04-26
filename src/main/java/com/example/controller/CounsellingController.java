package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.CounsellingDTO;
import com.example.service.CounsellingService;

@RestController
@RequestMapping("/counselling")
public class CounsellingController {
	@Autowired
	private CounsellingService counsellingService;
	
	@PostMapping
	public CounsellingDTO create(@RequestBody CounsellingDTO counsellingDTO) {
		return counsellingService.create(counsellingDTO);
	}
	
	@PutMapping
	public CounsellingDTO update(@RequestBody CounsellingDTO counsellingDTO) {
		 return counsellingService.update(counsellingDTO);
	}
	
	@GetMapping
	public List<CounsellingDTO> getAll(){
		return counsellingService.getAll();
	}
	@GetMapping("/get/{id}")
	public CounsellingDTO getById(@PathVariable ("id")int id ) {
		return counsellingService.getById(id);
	}
	
	@DeleteMapping("/delete/{id}")
	public CounsellingDTO delete(@PathVariable ("id") int id) {
		return counsellingService.delete(id);
	}

}
