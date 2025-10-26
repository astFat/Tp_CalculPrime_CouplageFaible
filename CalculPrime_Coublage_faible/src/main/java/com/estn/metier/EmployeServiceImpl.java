package com.estn.metier;

import java.time.LocalDate;
import java.time.Period;
import java.util.HashMap;
import java.util.Map;

import com.estn.dao.Employe;
import com.estn.dao.IEmployeDao;

public class EmployeServiceImpl implements IEmployeService {
    
    private IEmployeDao dao;
    
    public EmployeServiceImpl(IEmployeDao dao) {
        this.dao = dao;
    }
    
    @Override
    public Map<String, Object> calculerPrime(long id) {
        Map<String, Object> map = new HashMap<>();
        Employe e = dao.getEmploye(id);
        
        if (e == null || e.getId() == 0) {
            map.put("error", "Employé non trouvé");
            return map;
        }
        
        double prime = 0.0;
        
        if (e.getEmbauche() != null) {
            Period p = Period.between(
                LocalDate.parse(e.getEmbauche().toString()), 
                LocalDate.now()
            );
            prime = e.getSalaire() + (p.getYears() * 500);
        } else {
            prime = e.getSalaire();
        }
        
        map.put("nom", e.getNom());
        map.put("prenom", e.getPrenom());
        map.put("prime", prime);
        
        return map;
    }
}