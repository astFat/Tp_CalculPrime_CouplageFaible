package com.estn.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.estn.metier.IEmployeService;
import com.estn.model.PrimeModel;

@Controller
public class PrimeController {
    
    @Autowired
    private IEmployeService employeService;
    
    // Page d'accueil
    @GetMapping({"/", "/acceuil", "/acceuil.php"})
    public String accueil() {
        return "index";
    }
    
    // Calculer la prime
    @PostMapping("/calculer.php")
    public String calculer(@RequestParam(name = "id_employe", required = false) String idEmploye, 
                          Model model) {
        
        try {
            if (idEmploye == null || idEmploye.trim().isEmpty()) {
                model.addAttribute("errorMessage", "Veuillez saisir un ID d'employé");
                return "404";
            }
            
            int id = Integer.parseInt(idEmploye);
            Map<String, Object> map = employeService.calculerPrime(id);
            
            if (map.containsKey("error")) {
                model.addAttribute("errorMessage", map.get("error"));
                return "404";
            }
            
            PrimeModel primeModel = new PrimeModel();
            primeModel.setNom((String) map.get("nom"));
            primeModel.setPrenom((String) map.get("prenom"));
            primeModel.setPrime((Double) map.get("prime"));
            
            model.addAttribute("pm", primeModel);
            return "resultat";
            
        } catch (NumberFormatException e) {
            model.addAttribute("errorMessage", "ID d'employé invalide");
            return "404";
            
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("errorMessage", "Erreur: " + e.getMessage());
            return "404";
        }
    }
    
    @GetMapping("/calculer.php")
    public String calculerGet(@RequestParam(name = "id_employe", required = false) String idEmploye, 
                             Model model) {
        return calculer(idEmploye, model);
    }
}