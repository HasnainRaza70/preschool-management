package com.school.admission.controller;

import com.school.admission.entity.AdmissionApplication;
import com.school.admission.service.AdmissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final AdmissionService admissionService;

    @Autowired
    public AdminController(AdmissionService admissionService) {
        this.admissionService = admissionService;
    }

    @GetMapping("/login")
    public String login(@RequestParam(value = "error", required = false) String error,
                        @RequestParam(value = "logout", required = false) String logout,
                        Model model) {
        model.addAttribute("title", "Admin Login - Rainbow Preschool Saphale");
        if (error != null) {
            model.addAttribute("errorMessage", "Invalid Username or Password!");
        }
        if (logout != null) {
            model.addAttribute("successMessage", "You have logged out successfully.");
        }
        return "admin/login";
    }

    @GetMapping(value = {"", "/dashboard"})
    public String dashboard(@RequestParam(value = "search", required = false) String search,
                            Model model) {
        model.addAttribute("title", "Admin Dashboard - Rainbow Preschool Saphale");
        
        // Count details
        model.addAttribute("totalCount", admissionService.getTotalCount());
        model.addAttribute("pendingCount", admissionService.getPendingCount());
        model.addAttribute("approvedCount", admissionService.getApprovedCount());
        model.addAttribute("rejectedCount", admissionService.getRejectedCount());
        
        // Application lists (either search results or all)
        List<AdmissionApplication> applications;
        if (search != null && !search.trim().isEmpty()) {
            applications = admissionService.searchApplications(search);
            model.addAttribute("searchQuery", search);
        } else {
            applications = admissionService.getAllApplications();
        }
        model.addAttribute("applications", applications);
        
        return "admin/dashboard";
    }

    @PostMapping("/applications/{id}/approve")
    public String approveApplication(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        boolean success = admissionService.updateStatus(id, "APPROVED");
        if (success) {
            redirectAttributes.addFlashAttribute("successMessage", "Application approved successfully!");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Failed to approve application.");
        }
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/applications/{id}/reject")
    public String rejectApplication(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        boolean success = admissionService.updateStatus(id, "REJECTED");
        if (success) {
            redirectAttributes.addFlashAttribute("successMessage", "Application rejected successfully!");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Failed to reject application.");
        }
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/applications/{id}/delete")
    public String deleteApplication(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        boolean success = admissionService.deleteApplication(id);
        if (success) {
            redirectAttributes.addFlashAttribute("successMessage", "Application deleted successfully!");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Failed to delete application.");
        }
        return "redirect:/admin/dashboard";
    }
}
