package org.example.javaweb_ss12_bai5.controller;

import org.example.javaweb_ss12_bai5.model.Doctor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/doctors")
public class DoctorController {

    List<Doctor> list = new ArrayList<>();

    @GetMapping
    public String list(Model model) {
        model.addAttribute("doctors", list);
        return "list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "form";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Doctor doctor) {
        list.add(doctor);
        return "redirect:/doctors";
    }


}
