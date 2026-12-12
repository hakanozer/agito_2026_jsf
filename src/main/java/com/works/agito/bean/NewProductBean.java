package com.works.agito.bean;

import jakarta.faces.event.ActionEvent;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.Serializable;

@Named("newProductBean")
@ViewScoped
@Getter
@Setter
public class NewProductBean implements Serializable {

    private String productName;
    private static final Logger log = LoggerFactory.getLogger(NewProductBean.class);

    // ActionEvent
    public void addProduct( ActionEvent event ) {
        String id = event.getComponent().getId();
        if (id.equals("addProductButton")) {
            log.info("Add Product button clicked. Product Name: {}", productName);
            event.getComponent().getAttributes().put("style", "background-color: red; color: white;");
        }else if (id.equals("updateProductButton")) {
            event.getComponent().getAttributes().put("style", "background-color: blue; color: white;");
        }
    }

}
