package edu.isgb.school.service;

import edu.isgb.school.entities.*;
import edu.isgb.school.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class SchoolService {

    private final SchoolRepository schoolRepository;
    private final StudentRepository studentRepository;
    private final InstructorRepository instructorRepository;
    private final CourseRepository courseRepository;
    private final DepartmentRepository departmentRepository;
    private final AddressRepository addressRepository;

    @Autowired
    public SchoolService(SchoolRepository schoolRepository,
                         StudentRepository studentRepository,
                         InstructorRepository instructorRepository,
                         CourseRepository courseRepository,
                         DepartmentRepository departmentRepository,
                         AddressRepository addressRepository) {
        this.schoolRepository = schoolRepository;
        this.studentRepository = studentRepository;
        this.instructorRepository = instructorRepository;
        this.courseRepository = courseRepository;
        this.departmentRepository = departmentRepository;
        this.addressRepository = addressRepository;
    }

    // =========================================
    // a. Creer une nouvelle School avec listes
    // =========================================
    public School createSchoolWithAssociations(School school,
                                                List<Student> students,
                                                List<Instructor> instructors,
                                                List<Department> departments) {
        // Sauvegarder d'abord la school
        School savedSchool = schoolRepository.save(school);

        // Associer et sauvegarder les departments
        if (departments != null) {
            for (Department dept : departments) {
                savedSchool.addDepartment(dept);
            }
        }

        // Associer et sauvegarder les students
        if (students != null) {
            for (Student student : students) {
                // Sauvegarder l'adresse d'abord si elle existe
                if (student.getAddress() != null) {
                    Address savedAddress = addressRepository.save(student.getAddress());
                    student.setAddress(savedAddress);
                }
                savedSchool.addStudent(student);
            }
        }

        // Associer et sauvegarder les instructors avec leurs cours
        if (instructors != null) {
            for (Instructor instructor : instructors) {
                if (instructor.getCourses() != null) {
                    List<Course> coursesToAdd = instructor.getCourses();
                    instructor.setCourses(new java.util.ArrayList<>());
                    savedSchool.addInstructor(instructor);
                    for (Course course : coursesToAdd) {
                        instructor.addCourse(course);
                    }
                } else {
                    savedSchool.addInstructor(instructor);
                }
            }
        }

        return schoolRepository.save(savedSchool);
    }

    // =========================================
    // b. Retourner une School par id
    // =========================================
    @Transactional(readOnly = true)
    public School getSchoolById(Integer id) {
        return schoolRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("School non trouvee avec l'id: " + id));
    }

    // =========================================
    // c. Creer un nouveau Student avec Address et School
    // =========================================
    public Student createStudentWithAddressAndSchool(Student student, Integer schoolId) {
        School school = schoolRepository.findById(schoolId)
                .orElseThrow(() -> new RuntimeException("School non trouvee avec l'id: " + schoolId));

        // Sauvegarder l'adresse d'abord
        if (student.getAddress() != null) {
            Address savedAddress = addressRepository.save(student.getAddress());
            student.setAddress(savedAddress);
        }

        // Associer le student a la school
        school.addStudent(student);

        return studentRepository.save(student);
    }

    // =========================================
    // d. Lister tous les Students
    // =========================================
    @Transactional(readOnly = true)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // =========================================
    // e. Creer un Instructor avec une liste de cours
    // =========================================
    public Instructor createInstructorWithCourses(Instructor instructor, List<Course> courses) {
        Instructor savedInstructor = instructorRepository.save(instructor);

        if (courses != null) {
            for (Course course : courses) {
                savedInstructor.addCourse(course);
            }
        }

        return instructorRepository.save(savedInstructor);
    }

    // =========================================
    // f. Lister les Instructors par nom
    // =========================================
    @Transactional(readOnly = true)
    public List<Instructor> getInstructorsByName(String name) {
        return instructorRepository.findByNameContainingIgnoreCase(name);
    }

    // =========================================
    // g. Retourner un Instructor par id
    // =========================================
    @Transactional(readOnly = true)
    public Instructor getInstructorById(Integer id) {
        return instructorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instructor non trouve avec l'id: " + id));
    }

    // =========================================
    // h. Retourner un Course par id
    // =========================================
    @Transactional(readOnly = true)
    public Course getCourseById(Integer id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course non trouve avec l'id: " + id));
    }

    // =========================================
    // i. Lister les Courses d'un Instructor par id
    // =========================================
    @Transactional(readOnly = true)
    public List<Course> getCoursesByInstructorId(Integer instructorId) {
        Instructor instructor = instructorRepository.findById(instructorId)
                .orElseThrow(() -> new RuntimeException("Instructor non trouve avec l'id: " + instructorId));
        return instructor.getCourses();
    }

    // =========================================
    // j. Rajouter un nouveau Course a un Instructor existant
    // =========================================
    public Instructor addCourseToInstructor(Integer instructorId, Course course) {
        Instructor instructor = instructorRepository.findById(instructorId)
                .orElseThrow(() -> new RuntimeException("Instructor non trouve avec l'id: " + instructorId));

        instructor.addCourse(course);
        return instructorRepository.save(instructor);
    }

    // =========================================
    // Methodes utilitaires supplementaires
    // =========================================

    @Transactional(readOnly = true)
    public List<School> getAllSchools() {
        return schoolRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Instructor> getAllInstructors() {
        return instructorRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Student getStudentById(Integer id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student non trouve avec l'id: " + id));
    }
}
