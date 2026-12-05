package com.works.agito.bean;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;

@Named("customerLoginBean")
@RequestScoped // Tek kullanımlık form değerlerini göndermek için
@Getter @Setter
public class CustomerLoginBean {

    private String email;
    private String password;

    public void customerLogin() {
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
    }

    public String gotoRegister() {
        return "register?faces-redirect=true";
    }


}
