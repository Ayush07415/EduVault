package com.userdashboard.personalinfo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "user_personal_info")
public class UserPersonalInfo{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String middleName;
    private String lastName;
    private String instituteType;
    private String instituteName;
    private String caste;
    private String stream;
    private String gender;
    private Integer age;
    private String income;
    private String passoutYear;



}

