package edu.sjsu.cmpe172.starterdemo.controller;

import edu.sjsu.cmpe172.starterdemo.repository.AppointmentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Controller
public class PageController {

    private final AppointmentRepository repo;

    public PageController(AppointmentRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/slots")
    public String slots(Model model) {

        // Simple example: show slots for today from 9:00 to 17:00 each hour
        // (Later you can improve this to exclude already-booked times)
        LocalDate today = LocalDate.now();
        List<String> slots = new ArrayList<>();
        for (int h = 9; h <= 16; h++) {
            slots.add(today + " " + LocalTime.of(h, 0));
        }

        model.addAttribute("slots", slots);
        return "slots";
    }


}