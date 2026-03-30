package com.example.StudentCRUD;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "http://localhost:5173")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // GET all students
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return new ResponseEntity<>(
            studentService.getAllStudents(), HttpStatus.OK);
    }

    // GET student by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable int id) {
        return studentService.getStudentById(id)
            .map(s -> new ResponseEntity<>((Object)s, HttpStatus.OK))
            .orElse(new ResponseEntity<>(
                "Student not found!", HttpStatus.NOT_FOUND));
    }

    // POST - add student
    @PostMapping
    public ResponseEntity<Student> addStudent(
                                @RequestBody Student student) {
        return new ResponseEntity<>(
            studentService.addStudent(student), HttpStatus.CREATED);
    }

    // PUT - update student
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(
            @PathVariable int id, @RequestBody Student student) {
        return studentService.getStudentById(id)
            .map(s -> new ResponseEntity<>(
                (Object)studentService.updateStudent(id, student),
                HttpStatus.OK))
            .orElse(new ResponseEntity<>(
                "Student not found!", HttpStatus.NOT_FOUND));
    }

    // DELETE - delete student
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id) {
        studentService.deleteStudent(id);
        return new ResponseEntity<>(
            "Student deleted successfully!", HttpStatus.OK);
    }
}