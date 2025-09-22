package com.mohamed.abdelfattah.springbootdemo;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class SoftwareEngineerService {
    private final SoftwareEngineerRepository softwareEngineerRepository;

    public SoftwareEngineerService(SoftwareEngineerRepository softwareEngineerRepository) {
        this.softwareEngineerRepository = softwareEngineerRepository;
    }

    public List<SoftwareEngineer> getSoftwareEngineers() {
        return softwareEngineerRepository.findAll();
    }

    public void insertSoftwareEngineer(SoftwareEngineer softwareEngineer) {
        softwareEngineerRepository.save(softwareEngineer);
    }

    public SoftwareEngineer getById(int id) {
        return softwareEngineerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, id + " Not Found"));
    }

    public void updateSoftwareEngineer(int id, SoftwareEngineer softwareEngineer) {
        var existingSoftwareEngineer = softwareEngineerRepository.findById(id).orElseThrow(() -> new IllegalStateException(
                id + " not found"));

        existingSoftwareEngineer.setName(softwareEngineer.getName());
        existingSoftwareEngineer.setTechStack(softwareEngineer.getTechStack());
        softwareEngineerRepository.save(existingSoftwareEngineer);
    }

    public void deleteSoftwareEngineer(int id) {
        softwareEngineerRepository.deleteById(id);
    }
}
