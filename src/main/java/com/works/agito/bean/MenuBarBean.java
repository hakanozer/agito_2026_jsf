package com.works.agito.bean;

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Getter;
import lombok.Setter;

import java.io.IOException;

@Named("menuBarBean")
@RequestScoped
@Getter @Setter
public class MenuBarBean {

    public void logout() throws IOException {
        FacesContext context = FacesContext.getCurrentInstance();
        HttpServletRequest request = (HttpServletRequest) context.getExternalContext().getRequest();
        request.getSession().invalidate(); // sessionu sonlandır
        context.getExternalContext().redirect("../"); // login sayfasına yönlendir
    }

}
