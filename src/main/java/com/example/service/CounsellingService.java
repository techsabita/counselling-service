package com.example.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.dto.CounsellingDTO;
import com.example.entity.Counselling;
import com.example.repository.CounsellingRepository;

@Service
public class CounsellingService {
     @Autowired
	private CounsellingRepository counsellingRepository;

	 public CounsellingDTO create(CounsellingDTO counsellingDTO) {
		
		 Counselling counselling=new Counselling();
		 
		 counselling.setId(counsellingDTO.getId());
		 counselling.setName(counsellingDTO.getName());
		 counselling.setAge(counsellingDTO.getAge());
		 counselling.setAddress(counsellingDTO.getAddress());
         counselling.setCity(counsellingDTO.getCity());
         
         counsellingRepository.saveAndFlush(counselling);
		 
		return counsellingDTO;
	 }

	 public CounsellingDTO update(CounsellingDTO counsellingDTO) {
		
		 
Counselling counselling=new Counselling();
		 
		 counselling.setId(counsellingDTO.getId());
		 counselling.setName(counsellingDTO.getName());
		 counselling.setAge(counsellingDTO.getAge());
		 counselling.setAddress(counsellingDTO.getAddress());
         counselling.setCity(counsellingDTO.getCity());
         
         counsellingRepository.saveAndFlush(counselling);
		 
		return counsellingDTO;
	 }

	 public List<CounsellingDTO> getAll() {
		
		 List<CounsellingDTO> counsellingDTOList=new ArrayList<CounsellingDTO>();
		 List<Counselling> counsellingList=counsellingRepository.findAll();
		for (Counselling counselling : counsellingList) {
			CounsellingDTO counsellingDTO=new CounsellingDTO();
			
			counsellingDTO.setId(counselling.getId());
			counsellingDTO.setName(counselling.getName());
			counsellingDTO.setAge(counselling.getAge());
			counsellingDTO.setAddress(counselling.getAddress());
			counsellingDTO.setCity(counselling.getCity());
			
			counsellingDTOList.add(counsellingDTO);
			
			
		}
		 
		return counsellingDTOList;
	 }

	public CounsellingDTO getById(int id) {
		Optional<Counselling> counselling=counsellingRepository.findById(id);
		
		CounsellingDTO counsellingDTO=new CounsellingDTO();
		
		counsellingDTO.setId(counselling.get().getId());
		counsellingDTO.setName(counselling.get().getName());
		counsellingDTO.setAge(counselling.get().getAge());
		counsellingDTO.setAddress(counselling.get().getAddress());
		counsellingDTO.setCity(counselling.get().getCity());
		
		
		return counsellingDTO;
	 }

	public CounsellingDTO delete(int id) {
		Optional<Counselling> counselling=counsellingRepository.findById(id);
		
CounsellingDTO counsellingDTO=new CounsellingDTO();
		
		counsellingDTO.setId(counselling.get().getId());
		counsellingRepository.delete(counselling.get());
		return counsellingDTO;
	}
}
