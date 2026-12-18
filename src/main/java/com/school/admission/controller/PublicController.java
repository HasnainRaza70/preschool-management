package com.school.admission.controller;

import com.school.admission.entity.AdmissionApplication;
import com.school.admission.service.AdmissionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PublicController {

    private final AdmissionService admissionService;

    @Autowired
    public PublicController(AdmissionService admissionService) {
        this.admissionService = admissionService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "Home - Rainbow Preschool Saphale");
        return "public/index";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("title", "About Us - Rainbow Preschool Saphale");
        return "public/about";
    }

    @GetMapping("/facilities")
    public String facilities(Model model) {
        model.addAttribute("title", "Facilities - Rainbow Preschool Saphale");
        return "public/facilities";
    }

    @GetMapping("/gallery")
    public String gallery(Model model) {
        model.addAttribute("title", "Gallery - Rainbow Preschool Saphale");
        return "public/gallery";
    }

    @GetMapping("/contact")
    public String contact(Model model) {
        model.addAttribute("title", "Contact Us - Rainbow Preschool Saphale");
        return "public/contact";
    }

    @GetMapping("/admission-form")
    public String showAdmissionForm(Model model) {
        model.addAttribute("title", "Admission Inquiry - Rainbow Preschool Saphale");
        model.addAttribute("application", new AdmissionApplication());
        return "public/admission-form";
    }

    @PostMapping("/admission-form")
    public String processAdmissionForm(
            @Valid @ModelAttribute("application") AdmissionApplication application,
            BindingResult bindingResult,
            Model model) {
        
        if (bindingResult.hasErrors()) {
            model.addAttribute("title", "Admission Inquiry - Rainbow Preschool Saphale");
            return "public/admission-form";
        }
        
        admissionService.saveApplication(application);
        return "redirect:/success";
    }

    @GetMapping("/success")
    public String success(Model model) {
        model.addAttribute("title", "Submission Successful - Rainbow Preschool Saphale");
        return "public/success";
    }
}
