package com.works.agito.bean;

import com.works.agito.dao.CustomerDao;
import com.works.agito.entity.Customer;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;

import javax.imageio.IIOException;
import java.io.IOException;

@Named("customerLoginBean")
@RequestScoped // Tek kullanımlık form değerlerini göndermek için
@Getter @Setter
public class CustomerLoginBean {

    @Inject private CustomerDao customerDao;

    private String email;
    private String password;
    private String error;

    public void customerLogin() throws IOException {
        setError(null);
        Customer customer = customerDao.login(email, password);
        if (customer != null) {
            FacesContext.getCurrentInstance().getExternalContext().redirect("admin/dashboard.xhtml");
        } else {
            setError("Geçersiz email veya şifre");
        }
    }

    public String gotoRegister() {
        return "register?faces-redirect=true";
    }


}
