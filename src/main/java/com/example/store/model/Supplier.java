package com.example.store.model;

import jakarta.persistence.*;

@Entity
@Table(name = "suppliers")
public class Supplier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;

    @Column(name = "name")
    private String name ;

    @Column(name = "phone")
    private String phone ;

    @Column(name = "city")
    private String city ;

    public Supplier(){

    }

    public Supplier(String name , String phone , String city){
        this.name = name ;
        this.phone = phone ;
        this.city = city;
    }

    public Long getId(){
        return id ;
    }

    public String getName(){
        return name;
    }

    public String getPhone(){
        return phone;
    }

    public String getCity(){
        return city;
    }

    public void setName(String name){
        this.name = name ;
    }

    public void setPhone(String phone){
        this.phone = phone;
    }

    public void setCity(String city){
        this.city = city ;
    }
}
