
package com.works.agito.bean;

import com.works.agito.dao.CustomerDao;
import com.works.agito.entity.Customer;
import com.works.agito.service.CustomerService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;

@Named("customerRegisterBean")
@RequestScoped
@Getter
@Setter
public class CustomerRegisterBean {

    @Inject
    private CustomerService customerService;

    private String name;
    private String email;
    private String password;

    public String customerRegister() {
        Customer customer = customerService.getEmail(email);
        if (customer == null) {
            // Bu emaile sahip kullanıcı yok, kayt yap
            Customer saveCustomer = new Customer();
            saveCustomer.setName(name);
            saveCustomer.setEmail(email);
            saveCustomer.setPassword(password);
            saveCustomer = customerService.save(saveCustomer);
            if (saveCustomer != null) {
                // redirect to login page
                return "index?faces-redirect=true";
            }else {
                return "register?error=Registration failed&faces-redirect=true";
            }
        }else {
            // Bu email daha önce kullanılmış, hata mesajı göster
            return "register?error=Email already exists&faces-redirect=true";
        }
    }

    public String gotoLogin() {
        return "index?faces-redirect=true";
    }

}
