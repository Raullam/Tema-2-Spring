package cat.paucasesnoves.unitat_2.repository;

import cat.paucasesnoves.unitat_2.domain.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    // LLISTA CURSOS AMB MÉS DE X CREDITS
    List<Course> findByCreditsGreaterThan(int credits);

    //
    List<Course> findByTeacherFullName(String teacherFullName);
}
