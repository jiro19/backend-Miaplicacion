package com.mpaz.backend;

import jakarta.persistence.*;

@Entity
@Table(name = "materiales")
public class Material {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public String subject;      
    public String unitName;    
    public String oaCode;       
    public String description;  

    @Column(length = 3000)
    public String contentBody;  

    public String status;       
    public String authorRole;   
    public String dateCreated;  

    public Material() {
    }
}