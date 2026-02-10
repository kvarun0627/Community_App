package com.example.communityMessaging.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Community
{
    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private Long parentId;
}
