package org.mvcstructure.homework2.Controller;

import org.mvcstructure.homework2.Model.Entity.Student;
import org.mvcstructure.homework2.Model.Request.StudentRequest;
import org.mvcstructure.homework2.Model.Response.ApiResponse;
import org.mvcstructure.homework2.Service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }


    @GetMapping
    public ResponseEntity<ApiResponse<List<Student>>> getAllStudent(@RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "10") int size) {


        List<Student> students = studentService.getAllStudent(page, size);
        ApiResponse<List<Student>> response = ApiResponse
                .<List<Student>>builder()
                .success(true)
                .httpStatus(HttpStatus.OK)
                .message("Students retrieved successfully")
                .payload(students)
                .timestamp(LocalDateTime.now().toString())
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{student-id}")
    public ResponseEntity<ApiResponse<Optional<Student>>> getStudentById(@PathVariable("student-id") Long studentId) {
        Optional<Student> student = studentService.getStudentById(studentId);
        if (student.isEmpty()) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Optional<Student>>builder().success(false).httpStatus(HttpStatus.NOT_FOUND).message("No students found with the given ID").payload(null).timestamp(LocalDateTime.now().toString()).build());
        ApiResponse<Optional<Student>> response = ApiResponse.<Optional<Student>>builder().success(true).httpStatus(HttpStatus.OK).message("Student fetched successfully").payload(student).timestamp(LocalDateTime.now().toString()).build();
        return ResponseEntity.ok(response);

    }

    @PostMapping
    public ResponseEntity<ApiResponse<Optional<Student>>> addStudent(@RequestBody StudentRequest request) {
        Optional<Student> student = studentService.addSave(request);
        if(student.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Optional<Student>>builder().success(false).httpStatus(HttpStatus.NOT_FOUND).message("No Course found with the given ID").payload(null).timestamp(LocalDateTime.now().toString()).build());
        }
        ApiResponse<Optional<Student>> response = ApiResponse.<Optional<Student>>builder().success(true).httpStatus(HttpStatus.OK).message("Student create successfully").payload(student).timestamp(LocalDateTime.now().toString()).build();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{student-id}")
    public ResponseEntity<ApiResponse<Optional<Student>>> updateStudent(@PathVariable("student-id") Long studentId, @RequestBody StudentRequest request) {

        Optional<Student> student = studentService.updateStudent(studentId, request);
        if(student == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Optional<Student>>builder().success(false).httpStatus(HttpStatus.NOT_FOUND).message("No Students found with the given ID").payload(null).timestamp(LocalDateTime.now().toString()).build());
        }
        if (student.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Optional<Student>>builder().success(false).httpStatus(HttpStatus.NOT_FOUND).message("No Courses found with the given ID").payload(null).timestamp(LocalDateTime.now().toString()).build());
        }
        ApiResponse<Optional<Student>> response = ApiResponse.<Optional<Student>>builder().success(true).httpStatus(HttpStatus.OK).message("Student update successfully").payload(student).timestamp(LocalDateTime.now().toString()).build();
        return ResponseEntity.ok(response);

    }
    @DeleteMapping("/{student-id}")
    public ResponseEntity<ApiResponse<Student>> deleteStudentById(@PathVariable("student-id") Long studentId) {
        int student = studentService.deleteStudentById(studentId);
        if (student == 0) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Student>builder().success(false).httpStatus(HttpStatus.NOT_FOUND).message("No students found with the given ID").payload(null).timestamp(LocalDateTime.now().toString()).build());
        }
        ApiResponse<Student> response = ApiResponse.<Student>builder().success(true).httpStatus(HttpStatus.OK).message("Student deleted successfully").payload(null).timestamp(LocalDateTime.now().toString()).build();
        return ResponseEntity.ok(response);

    }

}
