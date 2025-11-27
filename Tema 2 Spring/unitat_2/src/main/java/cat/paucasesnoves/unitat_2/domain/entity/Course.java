package cat.paucasesnoves.unitat_2.domain.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "COURSE")
public class Course {

    @Id
    @GeneratedValue
    private long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column
    private int credits;

    //    un profesor pot tenir molts de cursos y un curs nomes te 1 profe
    /* RELACIO és ManyToOne
     - molts de cursos poden tenir el mateix profe
     -la clau forana ha d'estar a COURSE(columna teacher_id)

     EN LA RELACION EL QUE ESTA SOLO (MANYTOONE ) ES DONDE SE PONE EL @JOINCOLUMN

*/
    @JoinColumn(name = "tacher_id")
    @ManyToOne(fetch = FetchType.LAZY)
    private Teacher teacher;

    /*
     * Relació ManytoMany
     *  Un curs pot tenir molts d'estudiants
     *  Un estudiant pot tenir molts de cursos
     *  necessitam taula de relació
     *
     * */

    @ManyToMany
    @JoinTable(name = "ENROLLMENT",
            joinColumns = @JoinColumn(name = "course_id"), // se pone este en joinColumns ya que estamos en la clase course, si estuviera en la clase student seria studen en esta linia
            inverseJoinColumns = @JoinColumn(name = "student_id"))
    private List<Student> students = new ArrayList<>();

    public long getId() {
        return id;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }
}
