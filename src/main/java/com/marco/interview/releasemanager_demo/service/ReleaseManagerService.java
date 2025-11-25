package com.marco.interview.releasemanager_demo.service;

import com.marco.interview.releasemanager_demo.dto.ServiceVersionDTO;
import com.marco.interview.releasemanager_demo.model.ServiceEntity;
import com.marco.interview.releasemanager_demo.model.SystemVersion;
import com.marco.interview.releasemanager_demo.model.SystemVersionServiceEntry;
import com.marco.interview.releasemanager_demo.repository.ServiceRepo;
import com.marco.interview.releasemanager_demo.repository.SystemVersionRepo;
import com.marco.interview.releasemanager_demo.repository.SystemVersionServicesRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReleaseManagerService {

    private final ServiceRepo serviceRepo;
    private final SystemVersionRepo systemVersionRepo;
    private final SystemVersionServicesRepo svsRepo;


    public ReleaseManagerService(ServiceRepo serviceRepo, SystemVersionRepo systemVersionRepo, SystemVersionServicesRepo svsRepo) {
        this.serviceRepo = serviceRepo;
        this.systemVersionRepo = systemVersionRepo;
        this.svsRepo = svsRepo;
    }

    public Long handleDeploy(String name, int newVersion) {

        ServiceEntity service = serviceRepo.findById(name).orElse(null);


        boolean changed = (service == null) || (service.getCurrentVersion() != newVersion);

        if (!changed) {
            return systemVersionRepo.findAll()
                    .stream()
                    .mapToLong(SystemVersion::getId)
                    .max()
                    .orElse(1L);
        }

        SystemVersion sys = systemVersionRepo.save(new SystemVersion());
        long sysId = sys.getId();

        if (service == null) {
            service = new ServiceEntity();
            service.setServiceName(name);
        }

        service.setCurrentVersion(newVersion);
        serviceRepo.save(service);

        for (ServiceEntity s : serviceRepo.findAll()) {
            SystemVersionServiceEntry entry = new SystemVersionServiceEntry();
            entry.setSystemVersionId(sysId);
            entry.setServiceName(s.getServiceName());
            entry.setServiceVersion(s.getCurrentVersion());
            svsRepo.save(entry);
        }

        return sysId;
    }

    public List<ServiceVersionDTO> getServicesForSystem(Long sysId) {
        return svsRepo.findBySystemVersionId(sysId).stream()
                .map(e -> new ServiceVersionDTO(e.getServiceName(), e.getServiceVersion()))
                .toList();
    }

}
