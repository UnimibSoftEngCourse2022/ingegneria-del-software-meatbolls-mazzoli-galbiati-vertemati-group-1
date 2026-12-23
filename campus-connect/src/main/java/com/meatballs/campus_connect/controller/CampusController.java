package com.meatballs.campus_connect.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import com.meatballs.campus_connect.service.CampusService;

@RestController
public class CampusController {

    private final CampusService campusService;

    public CampusController(CampusService campusService) {
        this.campusService = campusService;
    }

    @GetMapping("/")
    public String greet(@RequestParam(defaultValue = "User") String nome) {
        return campusService.saluta(nome);
    }
}