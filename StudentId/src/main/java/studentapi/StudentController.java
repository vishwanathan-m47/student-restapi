package studentapi;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import model.Student;

@RestController
@RequestMapping("/students") // Sets the Base URL to /students
public class StudentController {

    // In-memory list to store students (acting as a temporary database)
    private List<Student> studentList = new ArrayList<>();

    // 1. View all students
    @GetMapping
    public List<Student> getAllStudents() {
        return studentList;
    }

    // 2. Add a new student (POST)
    @PostMapping
    public String addStudent(@RequestBody Student student) {
        studentList.add(student);
        return "Student added successfully";
    }

    // 3. View a student by ID (GET)
    @GetMapping("/{id}")
    public Object getStudentById(@PathVariable int id) {
        for (Student student : studentList) {
            if (student.getId() == id) {
                return student; // Returns the JSON object if found
            }
        }
        return "Student not found"; // Returns string if not found
    }

    // 4. Update an existing student (PUT)
    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id, @RequestBody Student updatedDetails) {
        for (Student student : studentList) {
            if (student.getId() == id) {
                student.setName(updatedDetails.getName());
                student.setCourse(updatedDetails.getCourse());
                return "Student updated successfully";
            }
        }
        return "Student not found";
    }

    // 5. Delete a student by ID (DELETE)
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        for (Student student : studentList) {
            if (student.getId() == id) {
                studentList.remove(student);
                return "Student deleted successfully";
            }
        }
        return "Student not found";
    }
}
