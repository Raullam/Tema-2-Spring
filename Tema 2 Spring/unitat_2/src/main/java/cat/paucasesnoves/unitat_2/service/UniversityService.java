package cat.paucasesnoves.unitat_2.service;

import cat.paucasesnoves.unitat_2.domain.entity.Course;
import cat.paucasesnoves.unitat_2.domain.entity.Student;
import cat.paucasesnoves.unitat_2.domain.entity.Teacher;
import cat.paucasesnoves.unitat_2.repository.CourseRepository;
import cat.paucasesnoves.unitat_2.repository.StudentRepository;
import cat.paucasesnoves.unitat_2.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UniversityService {
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;


    @Autowired
    public UniversityService(CourseRepository courseRepository, StudentRepository studentRepository, TeacherRepository teacherRepository) {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
    }

    // crear entitats

    public Course createCourse(Course course) {
        return courseRepository.save(course);
    }
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }
    public Teacher createTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    // Consultes
    public List<Course> getCoursesByTeacher(String teacherName) {
        return courseRepository.findByTeacherFullName(teacherName);
    }


    // ATENTO ESTE ES UN EJEMPLO DE COMO USAR EL METODO GET DE UN PARAMETRO OBTENIDO
    // EN ESTE CASO OBTENEMOS UN COURSE, como puede devolver nullo es mejor usar el map juntamente con el.orElseThrow()
    public List<Student> getStudentsByTeacher(Long courseId) {
        return courseRepository.findById(courseId).map(Course::getStudents).orElseThrow();
    }

}
