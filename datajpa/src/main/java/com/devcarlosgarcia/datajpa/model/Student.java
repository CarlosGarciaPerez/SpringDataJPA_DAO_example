package com.devcarlosgarcia.datajpa.model;

//import com.devcarlosgarcia.datajpa.model.id_class.StudentCourse;
import com.devcarlosgarcia.datajpa.model.embedded_id.StudentCourse;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name= "student")
public class Student {

    public Student(String firstName, String lastName, LocalDate birthDate) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "student_generator")
    @SequenceGenerator(name = "student_generator", allocationSize = 1)
    private Long Id;

    @Column(name = "first_name", nullable = false )
    private String firstName;

    @Column(name = "last_name", nullable = false )
    private String lastName;

    @Column(name = "birth_date", nullable = false )
    private LocalDate birthDate;

    @OneToOne (mappedBy = "student", cascade = CascadeType.ALL)
    @PrimaryKeyJoinColumn
    private ContactInfo contactInfo;

    /**
     * Se cancela este codigo por que se agregan los id_class
     * con las entidades StudentCourse, StudentCoourseKey
    @ManyToMany
    @JoinTable(name = "student_course",
               joinColumns = @JoinColumn(name = "student_id"),
               inverseJoinColumns = @JoinColumn(name = "course_id"))
    private Set<Course> courses = new HashSet<>();
    */

    //IdCLass
    /**
     * Se cancela para ser sustituido por la anotacion EmbeddedId
    @OneToMany (mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<StudentCourse> studentCourses = new HashSet<>();
    */

    //EmbeddedId
    @OneToMany(mappedBy = "student")
    private Set<StudentCourse> studentCourses = new HashSet<>();

    @Override
    public String toString() {
        return "Student{" +
                "Id=" + Id +
                ", firtName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", birthDate=" + birthDate +
                '}';
    }
}
