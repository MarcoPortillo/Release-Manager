package com.marco.interview.releasemanager_demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "system_versions")
public class SystemVersion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
