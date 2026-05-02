package edu.isgb.school.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "t_instructor")
public class Instructor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_Instructor")
    private Integer idInstructor;

    @Column(name = "name_Instructor")
    private String name;

    // Bidirectionnel : Instructor <--> School (*..1)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "school_PK_school")
    @JsonIgnoreProperties("instructors")
    @JsonIgnore
    private School school;

    // Bidirectionnel : Instructor <--> Course (*..*)
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.LAZY)
    @JoinTable(
            name = "t_instructor_t_course",
            joinColumns = @JoinColumn(name = "t_instructor_pk_Instructor"),
            inverseJoinColumns = @JoinColumn(name = "courses_pk_course")
    )
    @JsonIgnoreProperties("instructors")
    private List<Course> courses = new ArrayList<>();

    // Constructeurs
    public Instructor() {
    }

    public Instructor(String name) {
        this.name = name;
    }

    // Getters et Setters
    public Integer getIdInstructor() {
        return idInstructor;
    }

    public void setIdInstructor(Integer idInstructor) {
        this.idInstructor = idInstructor;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public School getSchool() {
        return school;
    }

    public void setSchool(School school) {
        this.school = school;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public void addCourse(Course course) {
        courses.add(course);
        course.getInstructors().add(this);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
        course.getInstructors().remove(this);
    }

    @Override
    public String toString() {
        return "Instructor{" +
                "idInstructor=" + idInstructor +
                ", name='" + name + '\'' +
                '}';
    }
}
