
package com.works.agito.bean;

import com.works.agito.dao.CustomerDao;
import com.works.agito.entity.Customer;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;

@Named("userRegisterBean")
@RequestScoped
@Getter
@Setter
public class UserRegisterBean {

    @Inject
    private CustomerDao customerDao;

    private String name;
    private String email;
    private String password;

    public void userRegister() {

        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);

        Customer customer = customerDao.emailCheck(email);
        System.out.println("Customer: " + customer);

    }

    public String gotoLogin() {
        return "index?faces-redirect=true";
    }

}
