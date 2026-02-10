package com.example.communityMessaging.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Student
{
    @Id
    @GeneratedValue
    Long id;

    String firstName;
    String lastName;

    String email;
    String mobileNumber;
}
