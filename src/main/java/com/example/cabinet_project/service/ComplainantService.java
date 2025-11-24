package com.example.cabinet_project.service;

import com.example.cabinet_project.model.Complainant;
import com.example.cabinet_project.repository.ComplainantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ComplainantService {

    @Autowired
    private ComplainantRepository complainantRepository;

    public String getAllComplainant(){
        return complainantRepository.findAll().toString();
    }

    public String createComplainant(Complainant complainant){
        Complainant complainant1 = complainantRepository.save(complainant);
        return "Added Successfully";
    }

    public String updateComplainant(int id, Complainant complainant){
        return "";
    }
}
