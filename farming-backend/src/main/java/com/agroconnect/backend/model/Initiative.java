package com.agroconnect.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "initiatives")
public class Initiative {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String sector;
    private String status;
    private int participants;

    public Initiative() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getSector() { return sector; }
    public void setSector(String sector) { this.sector = sector; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getParticipants() { return participants; }
    public void setParticipants(int participants) { this.participants = participants; }
}
