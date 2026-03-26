package org.example.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.AnyDiscriminatorImplicitValues;

import java.util.List;

@Entity
@Table(name = "agencies")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Agency {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "agency_gen")
    @SequenceGenerator(name = "agency_gen",sequenceName = "agency_seq" ,allocationSize = 1)
    private Long id;
    private String name;
    @Column(name = "phone_number",length = 13)
    private String phoneNumber;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id")
    private Address address;

   @ManyToMany(cascade = {
           CascadeType.DETACH,
           CascadeType.MERGE,
           CascadeType.REFRESH,
           CascadeType.PERSIST
   })
   @JoinTable(name = "agency_owner",
           joinColumns = @JoinColumn(name = "agency_id"),
           inverseJoinColumns = @JoinColumn(name = "owner_id")
      )
   @ToString.Exclude
   private List<Owner> owners;

   @OneToMany(cascade = CascadeType.REMOVE)
   @ToString.Exclude
   @JoinTable(name = "agency_rent_info",
           joinColumns = @JoinColumn(name = "agency_id"),
           inverseJoinColumns = @JoinColumn(name = "ren_info_id")
   )
   private List<RentInfo> rentInfos;

    public Agency(String name, String phoneNumber, Address address, List<Owner> owners) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.owners = owners;
    }
}
