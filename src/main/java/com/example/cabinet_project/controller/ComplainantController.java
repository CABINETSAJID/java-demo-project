package com.example.cabinet_project.controller;

import com.example.cabinet_project.model.Complainant;
import com.example.cabinet_project.service.ComplainantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ComplainantController {

    @Autowired
    private ComplainantService complainantService;

    @GetMapping("/getAllComplainant")
    public String getAllComplainant(){
        return complainantService.getAllComplainant();
    }

    @PostMapping("/addComplainant")
    public String addComplainant(@RequestBody Complainant complainant){
        return complainantService.createComplainant(complainant);
    }

    public String updateComplainant(int id, @RequestBody Complainant complainant){
        return complainantService.updateComplainant(id, complainant);
    }
}
