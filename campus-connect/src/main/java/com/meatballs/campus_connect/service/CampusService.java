package com.meatballs.campus_connect.service;
import org.springframework.stereotype.Service;

@Service
public class CampusService {

    public String saluta(String nome) {
        return "Ciao, " + nome + "!";
    }
}