package com.Employee.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "ADDRESS")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String city;

    private String state;

    private String pincode;

    //if we want Address to also know its Employee, then:
    @OneToOne(mappedBy = "address")
    private Employee employee; // the relationship is bidirectional.

    //Don't create another relationship/foreign key. The Employee entity's address field already manages this relationship.
    /*
    must match the field in Employee:
    private Address address;
    * */

}
