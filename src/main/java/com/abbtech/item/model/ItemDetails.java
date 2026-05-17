package com.abbtech.item.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "item_details")
@Getter
@Setter
public class ItemDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long id;

    @Column(name = "barcode", unique = true, nullable = false)
    private String barcode;

    @Column(name = "manufacturer")
    private String manufacturer;

    @Column(name = "warranty_period")
    private Integer warrantyPeriod;

    @Column(name = "origin_country")
    private String originCountry;

    @OneToOne
    @JoinColumn(name = "item_id", referencedColumnName = "id", unique = true)
    private Item item;

    }