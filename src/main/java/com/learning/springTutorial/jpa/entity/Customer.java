package com.learning.springTutorial.jpa.entity;


import jakarta.persistence.*;

@Entity
public class Customer {

    @Id

    //Table strategy
    // @TableGenerator(name = "customer_gen", table = "customer_sequence", pkColumnName = "seq_name", valueColumnName = "seq_value", allocationSize = 1)
    // @GeneratedValue(strategy = GenerationType.TABLE)

    // Sequence strategy
    // @SequenceGenerator(name = "customer_seq", sequenceName = "customer_sequence", allocationSize = 1)
    // @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "customer_seq")

    // Auto strategy
    // @GeneratedValue(strategy = GenerationType.AUTO)

    // Identity strategy
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String email;

    // Constructors
    public Customer() {
    }

    public Customer(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}