package com.works.agito.bean;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.works.agito.model.Product;
import com.works.agito.model.ProductResponse;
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

import java.io.IOException;
import java.io.Serializable;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.sql.Array;
import java.util.ArrayList;
import java.util.List;

@Named("newProductBean")
@ViewScoped
@Getter
@Setter
public class NewProductBean implements Serializable {

    private List<Product> productList = new ArrayList<>();
    private String productName;
    private String userName;
    private static final Logger log = LoggerFactory.getLogger(NewProductBean.class);

    @PostConstruct
    public void init() throws IOException, InterruptedException {
        boolean status = FacesContext.getCurrentInstance().isPostback();
        System.out.println("PostConstruct Postback: " + status);
        String url = "https://jsonbulut.com/api/products?page=1&per_page=10";
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "application/json")
                .GET()
                .build();
        HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());

        ObjectMapper mapper = new ObjectMapper();
        ProductResponse response = mapper.readValue(res.body(), ProductResponse.class);
        List<Product> products = response.getData();
        setProductList(products);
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
