package edu.isgb.school.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "t_school")
public class School {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PK_school")
    private Integer idSchool;

    @Column(name = "cl_name_school")
    private String name;

    @Column(name = "cl_phone")
    private Integer phone;

    // Bidirectionnel : School <--> Department (1..*)
    @OneToMany(mappedBy = "school", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnoreProperties("school")
    private List<Department> departments = new ArrayList<>();

    // Bidirectionnel : School <--> Instructor (1..*)
    @OneToMany(mappedBy = "school", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnoreProperties("school")
    private List<Instructor> instructors = new ArrayList<>();

    // Bidirectionnel : School <--> Student (1..*)
    @OneToMany(mappedBy = "school", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnoreProperties("school")
    private List<Student> students = new ArrayList<>();

    // Constructeurs
    public School() {
    }

    public School(String name, Integer phone) {
        this.name = name;
        this.phone = phone;
    }

    // Getters et Setters
    public Integer getIdSchool() {
        return idSchool;
    }

    public void setIdSchool(Integer idSchool) {
        this.idSchool = idSchool;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getPhone() {
        return phone;
    }

    public void setPhone(Integer phone) {
        this.phone = phone;
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    public void addDepartment(Department department) {
        departments.add(department);
        department.setSchool(this);
    }

    public List<Instructor> getInstructors() {
        return instructors;
    }

    public void setInstructors(List<Instructor> instructors) {
        this.instructors = instructors;
    }

    public void addInstructor(Instructor instructor) {
        instructors.add(instructor);
        instructor.setSchool(this);
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public void addStudent(Student student) {
        students.add(student);
        student.setSchool(this);
    }

    @Override
    public String toString() {
        return "School{" +
                "idSchool=" + idSchool +
                ", name='" + name + '\'' +
                ", phone=" + phone +
                '}';
    }
}
