package com.project.helpdesk.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Getter
@Setter
@Table(name = "agents")
public class Agent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private  String email;

    @Enumerated(EnumType.STRING)
    private AgentSkill skill;

    private boolean available=true;
    private String passwordHash;
    @Enumerated(EnumType.STRING)
    private Role role;
    private List<Long> tickets=new ArrayList<>();


    private Instant createdAt = Instant.now();

}