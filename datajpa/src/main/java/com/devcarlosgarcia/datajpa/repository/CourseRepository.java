package com.devcarlosgarcia.datajpa.repository;

import com.devcarlosgarcia.datajpa.dto.CourseDTO;
import com.devcarlosgarcia.datajpa.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository  extends JpaRepository<Course, Long> {

    List<CourseDTO> findByInstructor_id(Long id);
}
