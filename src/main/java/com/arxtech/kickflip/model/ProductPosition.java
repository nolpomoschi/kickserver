package com.arxtech.kickflip.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class ProductPosition {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

    private String commentary;

    private int count;

    @ManyToOne
    private Long order;

}
