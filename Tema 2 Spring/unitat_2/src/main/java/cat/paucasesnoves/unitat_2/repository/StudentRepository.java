package cat.paucasesnoves.unitat_2.repository;

import cat.paucasesnoves.unitat_2.domain.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Esto hace una query con un like
    List<Student> findByFullNameContainingIgnoreCase(String fullName);



}
