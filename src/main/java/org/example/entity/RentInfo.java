package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.nio.file.LinkOption;
import java.time.LocalDate;

@Entity
@Table(name = "rent_info")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class RentInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "rent_info_gen")
    @SequenceGenerator(name = "rent_info_gen",sequenceName = "rent_info_seq",allocationSize = 1)
    private Long id;

    @Column(name = "check_in",nullable = false)
    private LocalDate checkIn;
    @Column(name = "check_out",nullable = false)
    private LocalDate checkOut;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "owner_id")
    private Owner owner;

    @ManyToOne
    @JoinColumn(name = "house_id")
    private House house;

    @ManyToOne
    @JoinColumn(name = "agency_id")
    private Agency agency;

    public RentInfo(LocalDate checkIn, LocalDate checkOut, Customer customer, Owner owner, House house, Agency agency) {
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.customer = customer;
        this.owner = owner;
        this.house = house;
        this.agency = agency;
    }

    public RentInfo(LocalDate checkIn, LocalDate checkOut, Customer customer, House house, Agency agency) {
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.customer = customer;
        this.house = house;
        this.agency = agency;
    }
}
