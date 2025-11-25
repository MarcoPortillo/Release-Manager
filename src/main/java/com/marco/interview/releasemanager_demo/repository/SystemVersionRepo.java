package com.marco.interview.releasemanager_demo.repository;

import com.marco.interview.releasemanager_demo.model.SystemVersion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SystemVersionRepo extends JpaRepository<SystemVersion, Long> {}

