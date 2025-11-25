package com.marco.interview.releasemanager_demo.repository;

import com.marco.interview.releasemanager_demo.model.SystemVersionServiceEntry;
import com.marco.interview.releasemanager_demo.model.SystemVersionServiceKey;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SystemVersionServicesRepo extends JpaRepository<SystemVersionServiceEntry, SystemVersionServiceKey> {

    List<SystemVersionServiceEntry> findBySystemVersionId(Long id);
}