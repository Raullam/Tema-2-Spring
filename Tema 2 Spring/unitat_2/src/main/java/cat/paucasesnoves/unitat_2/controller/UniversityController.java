package cat.paucasesnoves.unitat_2.controller;

import cat.paucasesnoves.unitat_2.domain.entity.Course;
import cat.paucasesnoves.unitat_2.domain.entity.Student;
import cat.paucasesnoves.unitat_2.domain.entity.Teacher;
import cat.paucasesnoves.unitat_2.service.UniversityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/university")
public class UniversityController {

    private final UniversityService universityService;

    @Autowired
    public UniversityController(UniversityService universityService) {
        this.universityService = universityService;
    }

    @PostMapping("/teachers")
    public Teacher getTeachers(@RequestBody Teacher teacher) {
        return universityService.createTeacher(teacher);
    }

    @PostMapping("/students")
    public Student getStudents(@RequestBody Student student) {
        return universityService.createStudent(student);

    }

    @PostMapping("/courses")
    public Course getCourse(@RequestBody Course course) {
        return universityService.createCourse(course);
    }

    // Consultes

    @GetMapping("/courses/teacher/name/{name}")
    public List<Course> getCoursesByTeacher(@PathVariable String name) {
        return universityService.getCoursesByTeacher(name);
    }

    // Alumnes d'un curs
    @GetMapping("/course/{id}/students")
    public List<Student> getStudentsByCourse(@PathVariable Long courseId) {
        return universityService.getStudentsByTeacher(courseId);
    }


}
