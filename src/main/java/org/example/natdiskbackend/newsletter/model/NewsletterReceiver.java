package org.example.natdiskbackend.newsletter.model;

import jakarta.persistence.*;
import org.example.natdiskbackend.address.model.City;

@Entity
public class NewsletterReceiver {
    @Id
    private String email;
    private String name;
    private String phoneNum;
    @ManyToOne
    @JoinColumn(name = "city_id")
    private City city;

    public NewsletterReceiver(String email, String name, String phoneNum, City city) {
        this.email = email;
        this.name = name;
        this.phoneNum = phoneNum;
        this.city = city;
    }

    public NewsletterReceiver() {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNum() {
        return phoneNum;
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }

    public City getCity() {
        return city;
    }

    public void setCity(City city) {
        this.city = city;
    }
}
