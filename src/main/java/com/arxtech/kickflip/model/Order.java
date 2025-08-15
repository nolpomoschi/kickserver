package com.arxtech.kickflip.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Order {

    @Id
    @GeneratedValue
    private Long id;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<ProductPosition> productPositionList;

    @ManyToOne
    private User client;

    @OneToOne
    private User courier;

    private String address;

    private String status;

}
