package com.example.cabinet_project.controller;

import com.example.cabinet_project.model.Complainant;
import com.example.cabinet_project.service.ComplainantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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

    @PutMapping("/updateComplainant/{id}")
    public String updateComplainant(@PathVariable("id") int id, @RequestBody Complainant complainant){
        return complainantService.updateComplainant(id, complainant);
    }

    @DeleteMapping("/deleteComplainant/{id}")
    public String deleteComplainant(@PathVariable("id") int id){
        return complainantService.deleteComplainant(id);
    }
}
