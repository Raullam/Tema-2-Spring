package cat.paucasesnoves.unitat_2.domain.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "STUDENT")
public class Student {

    @Id
    @GeneratedValue
    private Long id;

    @Column(nullable = false)
    private String fullName;

//    si ponemos transient en el examen si no tiene que tener persistencia

    @Column(unique = true, nullable = false)
    private String email;

    /*
    * @ManytoMany, però com que no conte la taula de relació
    * sols eé necessari referencair el nom de l'atribut de l'altra entitat
    * */

    @ManyToMany(mappedBy = "students")
    private List<Course> courses = new ArrayList<>();


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

