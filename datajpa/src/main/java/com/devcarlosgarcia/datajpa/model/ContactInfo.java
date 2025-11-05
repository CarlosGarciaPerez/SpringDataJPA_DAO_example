package com.devcarlosgarcia.datajpa.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table (name = "contact_info")
public class ContactInfo {

    public ContactInfo(String email, String phone, String address, String city, String state, String zip) {
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zip = zip;
    }

    /**
     * Se deshabilita la esta key primary independiente y se crea
     * otra primary Key compartida  con la entidad Student para la rerlacion 1:1
    @Id
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "contac_info_generator")
    @SequenceGenerator(name = "contact_info_generator", allocationSize = 1)
    private Long id;
    */

    @Id
    @Column ( name = "student_id")
    private Long id;

    @Column (name ="email", nullable = false)
    private String email;

    @Column (name ="phone", nullable = false)
    private String phone;

    @Column (name ="address", nullable = false)
    private String address;

    @Column (name ="city", nullable = false)
    private String city;

    @Column (name ="state", nullable = false)
    private String state;

    @Column (name ="zip", nullable = false)
    private String zip;

    @OneToOne (cascade = CascadeType.ALL, optional = false)
    @MapsId    /** Se agrego maps para copias los valores de la tabla Student*/
    @JoinColumn (name = "student_id")
    private Student student;

    @Override
    public String toString() {
        return "ContactInfo{" +
                "id=" + id +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", address='" + address + '\'' +
                ", city='" + city + '\'' +
                ", state='" + state + '\'' +
                ", zip='" + zip + '\'' +
                '}';
    }
}
