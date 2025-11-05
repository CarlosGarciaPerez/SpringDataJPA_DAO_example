package com.devcarlosgarcia.datajpa.model.embedded_id;

import com.devcarlosgarcia.datajpa.model.Course;
import com.devcarlosgarcia.datajpa.model.Student;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
public class StudentCourse {

    @EmbeddedId
    private StudentCoursesKey id;

    @ManyToOne
    @JoinColumn (name = "student_id")
    @MapsId ("studentId")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "course_id")
    @MapsId("courseId")
    private Course course;

    @Column(name = "rating")
    private int rating;

    @Override
    public String toString() {
        return "StudentCourse{" +
                "id=" + id +
                ", student=" + student +
                ", course=" + course +
                ", rating=" + rating +
                '}';
    }
}
