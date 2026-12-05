
package com.works.agito.bean;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;

@Named("userRegisterBean")
@RequestScoped
@Getter
@Setter
public class UserRegisterBean {

    private String name;
    private String email;
    private String password;

    public void userRegister() {

        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);

    }

    public String gotoLogin() {
        return "index?faces-redirect=true";
    }

}
