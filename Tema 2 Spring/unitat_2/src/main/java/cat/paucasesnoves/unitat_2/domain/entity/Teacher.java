package cat.paucasesnoves.unitat_2.domain.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "TEACHER")
public class Teacher {
    @Id
    @GeneratedValue
    private long id;

    @Column(nullable = false)
    private String fullName;

    @Column
    private String department;

    /*
    * Relació OneToMany

        * mappedBy = teacher -> Indica que la clau forana està a course
        * cascade i orphanRemoval: si elimina un profe, elimina
        * També tots els cursos asociats
    * */

    @OneToMany(mappedBy = "teacher", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Course> cursos = new ArrayList<>();

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public List<Course> getCursos() {
        return cursos;
    }

    public void setCursos(List<Course> cursos) {
        this.cursos = cursos;
    }
}
