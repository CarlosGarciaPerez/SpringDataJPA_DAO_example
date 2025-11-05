package com.devcarlosgarcia.datajpa.model;

//import com.devcarlosgarcia.datajpa.model.id_class.StudentCourse;
import com.devcarlosgarcia.datajpa.model.embedded_id.StudentCourse;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table (name= "course")
public class Course {

    public Course(String name) {
        this.name = name;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "course_generator")
    @SequenceGenerator(name = "course_generator", allocationSize = 1)
    private Long id;

    @Column (name="name", nullable = false)
    private String name;

    @ManyToOne (fetch = FetchType.EAGER )
    private Instructor instructor;

   /**
   * Se cancela este codigo por que se agregan los id_class
   * con las entidades StudentCourse, StudentCoourseKey
    @ManyToMany (mappedBy = "courses")
    private Set<Student> students = new HashSet<>();
    */

   //idClass
   /**
    * Se cancela para ser sustiuido por la anotacion EmbeddedId
   @OneToMany (mappedBy = "course", fetch = FetchType.EAGER)
   private Set<StudentCourse> studentCourses = new HashSet<>();
   */

   //EmbeddedId
   @OneToMany (mappedBy = "course")
   private Set<StudentCourse> studentCourses = new HashSet<>();

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}

