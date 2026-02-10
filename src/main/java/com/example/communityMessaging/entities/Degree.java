package com.example.communityMessaging.entities;

import jakarta.persistence.*;
import lombok.Getter;
import org.springframework.stereotype.Service;

@Entity
@Getter
@Service
public class Degree
{
    @Id
    @GeneratedValue
    Long id;

    @Enumerated(EnumType.STRING)
    DegreeName degreeName;
}
