/**
 * Se cancela para utilizar la anotacion
 * EmbeddedId
 *
package com.devcarlosgarcia.datajpa.model.id_class;

import com.devcarlosgarcia.datajpa.model.Course;
import com.devcarlosgarcia.datajpa.model.Student;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
public class StudentCourseKey implements Serializable {

    private Student student;

    private Course course;

    public StudentCourseKey(Student student, Course course) {
        this.student = student;
        this.course = course;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        StudentCourseKey that = (StudentCourseKey) o;
        return Objects.equals(student, that.student) && Objects.equals(course, that.course);
    }

    @Override
    public int hashCode() {
        return Objects.hash(student, course);
    }

    @Override
    public String toString() {
        return "StudentCourseKey{" +
                "student=" + student +
                ", course=" + course +
                '}';
    }
}

*/