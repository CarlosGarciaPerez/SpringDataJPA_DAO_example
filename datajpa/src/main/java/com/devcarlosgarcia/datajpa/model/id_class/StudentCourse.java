/**
 * Se cancela para ser sustituido poe la anotacion
 * EmbeddedId
 *
package com.devcarlosgarcia.datajpa.model.id_class;

import com.devcarlosgarcia.datajpa.model.Course;
import com.devcarlosgarcia.datajpa.model.Student;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@IdClass(StudentCourse.class)
public class StudentCourse {

    @Id
    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private Student student;

    @Id
    @ManyToOne (fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private Course course;

    @Column(name = "rating")
    private int rating;

    @Override
    public String toString() {
        return "StudentCourse{" +
                "student=" + student +
                ", course=" + course +
                ", rating=" + rating +
                '}';
    }
}

*/