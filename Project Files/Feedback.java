/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.servicesystem.model;
import jakarta.persistence.*;

@Entity
/**
 *
 * @author abhil
 */
public class Feedback {
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long requestId;
    private Long customerId;
    private int rating;
    private String comment;
}
