package com.example.peerai.pokeapi.entity;

import jakarta.persistence.*;

import java.sql.Timestamp;

@Entity(name="log")
public class LogEntity {

    @Id
    @GeneratedValue (strategy= GenerationType.IDENTITY)
    private long id;

    @Column(name = "job_id", nullable = true)
    private long jobId;

    private Timestamp timestamp;
    private String action;
    private String result;


}
