package com.example.communityMessaging.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Program
{
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private Branch branch;

    @ManyToOne
    private Degree degree;;
}
