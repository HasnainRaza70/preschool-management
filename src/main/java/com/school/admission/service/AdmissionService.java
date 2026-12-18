package com.school.admission.service;

import com.school.admission.entity.AdmissionApplication;
import com.school.admission.repository.AdmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AdmissionService {

    private final AdmissionRepository admissionRepository;

    @Autowired
    public AdmissionService(AdmissionRepository admissionRepository) {
        this.admissionRepository = admissionRepository;
    }

    public AdmissionApplication saveApplication(AdmissionApplication application) {
        return admissionRepository.save(application);
    }

    @Transactional(readOnly = true)
    public List<AdmissionApplication> getAllApplications() {
        return admissionRepository.findAllByOrderByCreatedAtDesc();
    }

    @Transactional(readOnly = true)
    public Optional<AdmissionApplication> getApplicationById(Long id) {
        return admissionRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<AdmissionApplication> searchApplications(String query) {
        if (query == null || query.trim().isEmpty()) {
            return getAllApplications();
        }
        return admissionRepository.searchApplications(query.trim());
    }

    public boolean updateStatus(Long id, String status) {
        Optional<AdmissionApplication> optionalApp = admissionRepository.findById(id);
        if (optionalApp.isPresent()) {
            AdmissionApplication app = optionalApp.get();
            if ("APPROVED".equalsIgnoreCase(status) || "REJECTED".equalsIgnoreCase(status) || "PENDING".equalsIgnoreCase(status)) {
                app.setStatus(status.toUpperCase());
                admissionRepository.save(app);
                return true;
            }
        }
        return false;
    }

    public boolean deleteApplication(Long id) {
        if (admissionRepository.existsById(id)) {
            admissionRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Transactional(readOnly = true)
    public long getTotalCount() {
        return admissionRepository.count();
    }

    @Transactional(readOnly = true)
    public long getPendingCount() {
        return admissionRepository.countByStatus("PENDING");
    }

    @Transactional(readOnly = true)
    public long getApprovedCount() {
        return admissionRepository.countByStatus("APPROVED");
    }

    @Transactional(readOnly = true)
    public long getRejectedCount() {
        return admissionRepository.countByStatus("REJECTED");
    }
}
