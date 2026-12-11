package com.works.agito.bean;

import com.works.agito.dao.CustomerDao;
import com.works.agito.entity.Customer;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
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
            // Session Nesnesini Oluştur
            FacesContext context = FacesContext.getCurrentInstance();
            HttpServletRequest request = (HttpServletRequest) context.getExternalContext().getRequest();

            // Session Fixation Önlemi: başarılı giriş sonrası eski oturum geçersiz kılınarak yeni bir session ID atanır
            request.changeSessionId();

            // Yeni oturum alınır (changeSessionId sonrası mevcut oturum; yoksa yeni bir tane açılır)
            HttpSession session = request.getSession(true);

            // Kullanıcı bilgileri yeni oturuma kaydedilir
            session.setAttribute("id", customer.getCid());
            session.setAttribute("name", customer.getName());
            session.setAttribute("email", customer.getEmail());

            // Tarayıcı iz parmağı (User-Agent) kaydı - session hijacking / fixation önlemi
            session.setAttribute("userAgent", request.getHeader("User-Agent"));

            // Session Timeout - 30 dakika
            session.setMaxInactiveInterval(30 * 60);

            context.getExternalContext().redirect("admin/dashboard.xhtml");
        } else {
            setError("Geçersiz email veya şifre");
        }
    }

    public String gotoRegister() {
        return "register?faces-redirect=true";
    }


}
