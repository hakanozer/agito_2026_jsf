package com.works.agito.bean;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.AjaxBehaviorEvent;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Getter;
import lombok.Setter;

import java.io.IOException;
import java.io.Serializable;
import java.util.Locale;

@Named("menuBarBean")
@SessionScoped
@Getter @Setter
public class MenuBarBean implements Serializable {

    private String locale = "tr";
    @PostConstruct
    public void init() {
        FacesContext context = FacesContext.getCurrentInstance();
        context.getViewRoot().setLocale(
                Locale.forLanguageTag(locale)
        );
    }

    public void changeLocale(AjaxBehaviorEvent event) {
        System.out.println("CHANGE LOCALE METHOD CALLED!");
        System.out.println("Selected locale: " + locale);
        FacesContext context = FacesContext.getCurrentInstance();
        context.getViewRoot().setLocale(
                Locale.forLanguageTag(locale)
        );
    }

    public void logout() throws IOException {
        FacesContext context = FacesContext.getCurrentInstance();
        HttpServletRequest request = (HttpServletRequest) context.getExternalContext().getRequest();
        request.getSession().invalidate(); // sessionu sonlandır
        context.getExternalContext().redirect("../"); // login sayfasına yönlendir
    }

}
