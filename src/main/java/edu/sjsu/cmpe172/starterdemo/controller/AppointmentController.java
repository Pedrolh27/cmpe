package edu.sjsu.cmpe172.starterdemo.controller;

import edu.sjsu.cmpe172.starterdemo.repository.AppointmentRepository;
import edu.sjsu.cmpe172.starterdemo.model.Appointment;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.LocalTime;

@Controller
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentRepository repo;

    public AppointmentController(AppointmentRepository repo) {
        this.repo = repo;
    }

    // OPTIONAL: keep admin list page
    @GetMapping
    public String list(Model model) {
        model.addAttribute("appointments", repo.findAll());
        model.addAttribute("form", new AppointmentForm());
        return "appointments_list"; // your old combined page
    }


    // NEW: book form page
    @GetMapping("/new")
    public String newAppointment(Model model) {
        model.addAttribute("form", new AppointmentForm());
        return "appointments_new";
    }

    // UPDATED: after create -> go to confirmation
    @PostMapping
    public String create(@ModelAttribute("form") AppointmentForm form, RedirectAttributes ra) {
        Appointment appt = new Appointment(
                form.getFullName(),
                form.getPhoneNumber(),
                form.getEmailAddress(),
                form.getCity(),
                form.getDescription(),
                form.getTime(),
                form.getDate(),
                form.getDurationMinutes()
        );
        Appointment saved = repo.save(appt);

        ra.addAttribute("id", saved.getId());
        return "redirect:/appointments/confirmation/{id}";
    }

    // NEW: confirmation page
    @GetMapping("/confirmation/{id}")
    public String confirmation(@PathVariable Long id, Model model) {
        Appointment appt = repo.findById(id).orElseThrow();
        model.addAttribute("appointment", appt);
        return "confirmation";
    }



    // simple form DTO for binding
    public static class AppointmentForm {
        private String fullName;
        private String phoneNumber;
        private String emailAddress;
        private String city;

        // IMPORTANT: use lower-case field name to avoid confusion
        private String description;

        private LocalTime time;
        private LocalDate date;
        private int durationMinutes;

        public String getFullName() { return fullName; }
        public void setFullName(String fullName) { this.fullName = fullName; }

        public String getPhoneNumber() { return phoneNumber; }
        public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

        public String getEmailAddress() { return emailAddress; }
        public void setEmailAddress(String emailAddress) { this.emailAddress = emailAddress; }

        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }

        public LocalTime getTime() { return time; }
        public void setTime(LocalTime time) { this.time = time; }

        public LocalDate getDate() { return date; }
        public void setDate(LocalDate date) { this.date = date; }

        public int getDurationMinutes() { return durationMinutes; }
        public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }
    }
}