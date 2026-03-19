package org.mvcstructure.homework2.Controller;

import org.mvcstructure.homework2.Model.Entity.Instructor;
import org.mvcstructure.homework2.Model.Entity.Student;
import org.mvcstructure.homework2.Model.Request.InstructorRequest;
import org.mvcstructure.homework2.Model.Request.StudentRequest;
import org.mvcstructure.homework2.Model.Response.ApiResponse;
import org.mvcstructure.homework2.Service.InstructorService;
import org.mvcstructure.homework2.Service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/instructors")
public class InstructorController {
    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }


    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructor>>> getAllInstructor(@RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "10") int size) {


        List<Instructor> instructors = instructorService.getAllInstructor(page, size);
        ApiResponse<List<Instructor>> response = ApiResponse
                .<List<Instructor>>builder()
                .success(true)
                .httpStatus(HttpStatus.OK)
                .message("Instructors retrieved successfully")
                .payload(instructors)
                .timestamp(LocalDateTime.now().toString())
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{instructor-id}")
    public ResponseEntity<ApiResponse<Optional<Instructor>>> getInstructorById(@PathVariable("instructor-id") Long instructorId) {
        Optional<Instructor> instructor = instructorService.getInstructorById(instructorId);
        if (instructor.isEmpty()) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Optional<Instructor>>builder().success(false).httpStatus(HttpStatus.NOT_FOUND).message("No instructor found with the given ID").payload(null).timestamp(LocalDateTime.now().toString()).build());
        ApiResponse<Optional<Instructor>> response = ApiResponse.<Optional<Instructor>>builder().success(true).httpStatus(HttpStatus.OK).message("Instructor fetched successfully").payload(instructor).timestamp(LocalDateTime.now().toString()).build();
        return ResponseEntity.ok(response);

    }

    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> addInstructor(@RequestBody InstructorRequest request) {
        Instructor instructor = instructorService.addInstructor(request);
        ApiResponse<Instructor> response = ApiResponse.<Instructor>builder().success(true).httpStatus(HttpStatus.OK).message("instructor create successfully").payload(instructor).timestamp(LocalDateTime.now().toString()).build();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{instructor-id}")
    public ResponseEntity<ApiResponse<Optional<Instructor>>> updateInstructor(@PathVariable("instructor-id") Long instructorId, @RequestBody InstructorRequest request) {

        Optional<Instructor> instructor = instructorService.updateInstructor(instructorId, request);
        if (instructor.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Optional<Instructor>>builder().success(false).httpStatus(HttpStatus.NOT_FOUND).message("No instructors found with the given ID").payload(null).timestamp(LocalDateTime.now().toString()).build());
        }
        ApiResponse<Optional<Instructor>> response = ApiResponse.<Optional<Instructor>>builder().success(true).httpStatus(HttpStatus.OK).message("Student update successfully").payload(instructor).timestamp(LocalDateTime.now().toString()).build();
        return ResponseEntity.ok(response);

    }
    @DeleteMapping("/{instructor-id}")
    public ResponseEntity<ApiResponse<Instructor>> deleteInstructorById(@PathVariable("instructor-id") Long instructorId) {
        int instructor = instructorService.deleteInstructorById(instructorId);
        if (instructor == 0) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Instructor>builder().success(false).httpStatus(HttpStatus.NOT_FOUND).message("No instructors found with the given ID").payload(null).timestamp(LocalDateTime.now().toString()).build());
        }
        ApiResponse<Instructor> response = ApiResponse.<Instructor>builder().success(true).httpStatus(HttpStatus.OK).message("Instructor deleted successfully").payload(null).timestamp(LocalDateTime.now().toString()).build();
        return ResponseEntity.ok(response);

    }
}
