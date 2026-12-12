package com.works.agito.bean;

import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ActionEvent;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;
import org.jboss.logging.annotations.Pos;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.Serializable;

@Named("newProductBean")
@ViewScoped
@Getter
@Setter
public class NewProductBean implements Serializable {

    private String productName;
    private String userName;
    private static final Logger log = LoggerFactory.getLogger(NewProductBean.class);

    @PostConstruct
    public void init() {
        boolean status = FacesContext.getCurrentInstance().isPostback();
        System.out.println("PostConstruct Postback: " + status);
    }

    // ActionEvent
    public void addProduct( ActionEvent event ) {
        boolean status = FacesContext.getCurrentInstance().isPostback();
        System.out.println("Postback: " + status);
        String id = event.getComponent().getId();
        if (id.equals("addProductButton")) {
            System.out.println("CATALINA_HOME: " + System.getProperty("catalina.home"));
            log.debug("Add product clicked. Product name: " + productName);
            event.getComponent().getAttributes().put("style", "background-color: red; color: white;");
        }else if (id.equals("updateProductButton")) {
            event.getComponent().getAttributes().put("style", "background-color: blue; color: white;");
        }
    }

    public void refresh() {
        System.out.println("Refresh");
    }

    public void changeUserName() {
        System.out.println("Change user name :" + userName);
    }

}
