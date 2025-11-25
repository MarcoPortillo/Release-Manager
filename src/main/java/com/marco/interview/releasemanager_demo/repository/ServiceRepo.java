package com.marco.interview.releasemanager_demo.repository;

import com.marco.interview.releasemanager_demo.model.ServiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceRepo extends JpaRepository<ServiceEntity, String> {}
