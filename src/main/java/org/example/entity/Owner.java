package org.example.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.enums.Gender;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "owner")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Owner {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "owner_gen")
    @SequenceGenerator(name = "owner_gen",sequenceName = "owner_seq",allocationSize = 1)
    private Long id;

    @Column(name = "first_name",nullable = false,length = 50)
    private String firstName;
    @Column(name = "last_name",nullable = false,length = 50)
    private String lastName;
    @Column(unique = true,nullable = false, length = 40)
    private String email;
    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;
    private Gender gender;

    @ManyToMany(mappedBy = "owners")
    @ToString.Exclude
    private List<Agency> agencies;

    @OneToMany(mappedBy = "owner")
    @ToString.Exclude
    private List<RentInfo> rentInfos;

    @OneToMany(mappedBy = "owner",cascade = CascadeType.ALL)
    @ToString.Exclude
    private List<House> houses;

    public Owner(String firstName, String lastName, String email, LocalDate dateOfBirth, Gender gender, List<Agency> agencies, List<RentInfo> rentInfos, List<House> houses) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.agencies = agencies;
        this.rentInfos = rentInfos;
        this.houses = houses;
    }
}
