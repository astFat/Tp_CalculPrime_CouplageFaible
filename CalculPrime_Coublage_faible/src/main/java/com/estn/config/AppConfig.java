package com.estn.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.estn.dao.EmployeDaoImpl;
import com.estn.dao.IEmployeDao;
import com.estn.metier.EmployeServiceImpl;
import com.estn.metier.IEmployeService;

@Configuration
public class AppConfig {
    
    @Value("${spring.datasource.url}")
    private String dbUrl;
    
    @Value("${spring.datasource.username}")
    private String dbUser;
    
    @Value("${spring.datasource.password}")
    private String dbPassword;
    
    @Bean
    public IEmployeDao employeDao() {
        System.out.println("✓ Création du bean EmployeDao avec URL: " + dbUrl);
        return new EmployeDaoImpl(dbUrl, dbUser, dbPassword);
    }
    
    @Bean
    public IEmployeService employeService(IEmployeDao employeDao) {
        System.out.println("✓ Injection de EmployeDao dans EmployeService");
        return new EmployeServiceImpl(employeDao);
    }
}