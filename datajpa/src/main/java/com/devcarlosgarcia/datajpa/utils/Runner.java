package com.devcarlosgarcia.datajpa.utils;

import com.devcarlosgarcia.datajpa.dto.CourseDTO;
import com.devcarlosgarcia.datajpa.model.Student;
import com.devcarlosgarcia.datajpa.repository.CourseRepository;
import com.devcarlosgarcia.datajpa.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Component
public class Runner implements CommandLineRunner {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public Runner(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @Transactional
    @Override
    public void run(String... args) throws Exception {
        //save and SaveAll
//        Student student1 =  new Student("John", "Doe", LocalDate.of(1980, 1, 1));
//        Student student2 = new Student("Jane", "Doe", LocalDate.of(1990, 1, 1));
//       studentRepository.saveAll(Set.of(student1, student2));

        //Using @Query
//      studentRepository.findByFirstName("Leora").forEach(System.out::println);
//      studentRepository.frindByFirstNameLike("ri").forEach(System.out::println);
//      studentRepository.findByFirstNameNative("Dari").forEach(System.out::println);

//        studentRepository.findByFirstNameLastNameNamed("Leora", "Tutill").forEach(System.out::println);

        //update
 //       studentRepository.updateFirstNameById( 6L, "Jennifer");
//        studentRepository.updateFirstNameById( 6L, "Jennifer");

        //Using Named Methods
//        studentRepository.searchByBirthDateGreaterThan(LocalDate.of(1985,1 , 1))
//                .forEach(System.out::println);

//        if (studentRepository.existsByFirstName("Leora")){
//            System.out.println("Leora Exists");
//        }
//
//        System.out.println("Count: " +  studentRepository.count());
//        System.out.println("Count: " + studentRepository.countByFirstName("Leora"));
//
//        studentRepository.deleteByFirstName("Leora");

        //Multiples Tables
        //studentRepository.findByContactInfo_StateIgnoreCase("michigan").forEach(System.out::println);
//        studentRepository.findByContactInfo_StateIgnoreCaseOrderByFirstNameAscLastNameDesc("michigan")
//                .forEach(System.out::println);

//        studentRepository.findByContactInfo_StateIgnoreCaseOrderById("michigan").forEach(System.out::println);
//        studentRepository.findByContactInfo_StateOrContactInfo_State("Michigan", "Ohio").forEach(System.out::println);
//        studentRepository.findByContactInfo_StateOrContactInfo_StateAllIgnoreCase("Michigan", "Ohio").forEach(System.out::println);

        //Sorting
//        Sort sort = Sort.by(new Sort.Order(Sort.Direction.DESC, "birthDate"), new Sort.Order(Sort.Direction.ASC, "firstName"));
//        studentRepository.findAll(sort).forEach(System.out::println);

        //Pagination
//        System.out.println("Page 1");
//        Pageable pageable = PageRequest.of(0, 6, Sort.by(Sort.Direction.DESC, "birthDate"));
//        studentRepository.findAll(pageable).forEach(System.out::println);
//
//
//        System.out.println("Page 2");
//        pageable = PageRequest.of(1, 6, Sort.by(Sort.Direction.DESC, "birthDate"));
//        studentRepository.findAll(pageable).forEach(System.out::println);
//        pageable = Pageable.unpaged();

       var result  =  courseRepository.findByInstructor_id(1L);

       for ( var course : result){
           System.out.println(course.getName() + " -> Instructor : " + course.getInstructorName()
                                 + " -> Student: " + course.getStudentCount());
       }
    }
}
