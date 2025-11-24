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
        Complainant complainant1 = complainantRepository.findById(id).orElse(null);

        complainant1.setName(complainant.getName());
        complainant1.setAge(complainant.getAge());
        complainant1.setPhone(complainant.getPhone());

        complainantRepository.save(complainant1);

        return "Updated Successfully";
    }

    public String deleteComplainant(int id){
        Complainant complainant = complainantRepository.findById(id).orElse(null);

        complainantRepository.delete(complainant);

        return "Deleted Successfully";
    }
}
