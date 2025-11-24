package com.example.cabinet_project.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@ToString
public class Complainant {
    @Id
    private int id;
    private String name;
    private String age;
    private String phone;

    public Complainant(){

    }
    public Complainant(int id, String name, String age, String phone){
        this.id = id;
        this.name = name;
        this.age = age;
        this.phone = phone;
    }
}
