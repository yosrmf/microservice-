package edu.isgb.school.controller;

import edu.isgb.school.entities.*;
import edu.isgb.school.service.SchoolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/school")
public class TestSchoolController {

    private final SchoolService schoolService;

    @Autowired
    public TestSchoolController(SchoolService schoolService) {
        this.schoolService = schoolService;
    }

    // =========================================
    // Endpoints pour School
    // =========================================

    /**
     * a. Creer une nouvelle School avec Student, Instructor et Department
     * POST /api/school/schools
     */
    @PostMapping("/schools")
    public ResponseEntity<School> createSchool(@RequestBody School school,
                                               @RequestParam(required = false) List<Student> students,
                                               @RequestParam(required = false) List<Instructor> instructors,
                                               @RequestParam(required = false) List<Department> departments) {
        School createdSchool = schoolService.createSchoolWithAssociations(school, students, instructors, departments);
        return new ResponseEntity<>(createdSchool, HttpStatus.CREATED);
    }

    /**
     * b. Retourner une School par id
     * GET /api/school/schools/{id}
     */
    @GetMapping("/schools/{id}")
    public ResponseEntity<School> getSchoolById(@PathVariable Integer id) {
        School school = schoolService.getSchoolById(id);
        return ResponseEntity.ok(school);
    }

    /**
     * Lister toutes les Schools
     * GET /api/school/schools
     */
    @GetMapping("/schools")
    public ResponseEntity<List<School>> getAllSchools() {
        List<School> schools = schoolService.getAllSchools();
        return ResponseEntity.ok(schools);
    }

    // =========================================
    // Endpoints pour Student
    // =========================================

    /**
     * c. Creer un nouveau Student avec son Address et son School
     * POST /api/school/students?schoolId={id}
     */
    @PostMapping("/students")
    public ResponseEntity<Student> createStudent(@RequestBody Student student,
                                                  @RequestParam Integer schoolId) {
        Student createdStudent = schoolService.createStudentWithAddressAndSchool(student, schoolId);
        return new ResponseEntity<>(createdStudent, HttpStatus.CREATED);
    }

    /**
     * d. Lister tous les Students
     * GET /api/school/students
     */
    @GetMapping("/students")
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = schoolService.getAllStudents();
        return ResponseEntity.ok(students);
    }

    /**
     * Retourner un Student par id
     * GET /api/school/students/{id}
     */
    @GetMapping("/students/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Integer id) {
        Student student = schoolService.getStudentById(id);
        return ResponseEntity.ok(student);
    }

    // =========================================
    // Endpoints pour Instructor
    // =========================================

    /**
     * e. Creer un Instructor avec une liste de cours
     * POST /api/school/instructors
     */
    @SuppressWarnings("unchecked")
    @PostMapping("/instructors")
    public ResponseEntity<Instructor> createInstructor(@RequestBody Map<String, Object> payload) {
        Instructor instructor = new Instructor();
        instructor.setName((String) payload.get("name"));

        // Extraire la liste des courses du payload si presente
        List<Map<String, String>> coursesData = (List<Map<String, String>>) payload.get("courses");
        List<Course> courses = new java.util.ArrayList<>();
        if (coursesData != null) {
            for (Map<String, String> courseData : coursesData) {
                Course course = new Course(courseData.get("name"));
                courses.add(course);
            }
        }

        Instructor createdInstructor = schoolService.createInstructorWithCourses(instructor, courses);
        return new ResponseEntity<>(createdInstructor, HttpStatus.CREATED);
    }

    /**
     * f. Lister les Instructors par nom
     * GET /api/school/instructors/search?name={nom}
     */
    @GetMapping("/instructors/search")
    public ResponseEntity<List<Instructor>> getInstructorsByName(@RequestParam String name) {
        List<Instructor> instructors = schoolService.getInstructorsByName(name);
        return ResponseEntity.ok(instructors);
    }

    /**
     * g. Retourner un Instructor par id
     * GET /api/school/instructors/{id}
     */
    @GetMapping("/instructors/{id}")
    public ResponseEntity<Instructor> getInstructorById(@PathVariable Integer id) {
        Instructor instructor = schoolService.getInstructorById(id);
        return ResponseEntity.ok(instructor);
    }

    /**
     * Lister tous les Instructors
     * GET /api/school/instructors
     */
    @GetMapping("/instructors")
    public ResponseEntity<List<Instructor>> getAllInstructors() {
        List<Instructor> instructors = schoolService.getAllInstructors();
        return ResponseEntity.ok(instructors);
    }

    // =========================================
    // Endpoints pour Course
    // =========================================

    /**
     * h. Retourner un Course par id
     * GET /api/school/courses/{id}
     */
    @GetMapping("/courses/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Integer id) {
        Course course = schoolService.getCourseById(id);
        return ResponseEntity.ok(course);
    }

    /**
     * i. Lister les Courses d'un Instructor par son id
     * GET /api/school/instructors/{id}/courses
     */
    @GetMapping("/instructors/{id}/courses")
    public ResponseEntity<List<Course>> getCoursesByInstructorId(@PathVariable Integer id) {
        List<Course> courses = schoolService.getCoursesByInstructorId(id);
        return ResponseEntity.ok(courses);
    }

    /**
     * j. Rajouter un nouveau Course a un Instructor existant
     * POST /api/school/instructors/{id}/courses
     */
    @PostMapping("/instructors/{id}/courses")
    public ResponseEntity<Instructor> addCourseToInstructor(@PathVariable Integer id,
                                                             @RequestBody Course course) {
        Instructor updatedInstructor = schoolService.addCourseToInstructor(id, course);
        return ResponseEntity.ok(updatedInstructor);
    }

    /**
     * Lister tous les Courses
     * GET /api/school/courses
     */
    @GetMapping("/courses")
    public ResponseEntity<List<Course>> getAllCourses() {
        List<Course> courses = schoolService.getAllCourses();
        return ResponseEntity.ok(courses);
    }
}
