package com.works.agito.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "customer")
@Getter @Setter
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer cid;

    @Column(length = 100)
    private String name;

    @Column(unique = true, length = 150)
    private String email;

    @Column(length = 1000)
    private String password;

}
