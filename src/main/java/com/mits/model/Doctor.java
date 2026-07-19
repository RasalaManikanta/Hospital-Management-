package com.mits.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.mits.controller.DoctorController;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Doctor {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
    private String name;
    private int age;
    private String email;
    private String specialization;
    private String gender;
    private String mobile;
    private double fees;
    private int experience;
    @OneToMany(mappedBy =  "doctor",cascade = CascadeType.ALL)
    @ToString.Exclude
    @JsonIgnore
    private List<Patient> pat;
}
