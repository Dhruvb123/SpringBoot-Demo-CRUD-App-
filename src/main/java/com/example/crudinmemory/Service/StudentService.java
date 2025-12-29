package com.example.crudinmemory.Service;

import com.example.crudinmemory.Entity.Student;
import com.example.crudinmemory.Repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentService {
    private final StudentRepository repository;
    private final AtomicLong idGenerator = new AtomicLong(4);

    public StudentService(StudentRepository repo) {
        this.repository = repo;
    }

    public Student createStudent(Student student) {
        student.setId(idGenerator.getAndIncrement());
        repository.addStudent(student);
        return student;
    }

    public List<Student> getAllStudents() {
        return repository.getAll();
    }

    public Student getStudentById(Long id) {
        return repository.getById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public boolean updateStudent(Student updated) {
        return repository.updateStudent(updated);
    }

    public boolean patchStudent(Long id, Student updated) {
        return repository.patchStudent(id, updated);
    }

    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }

}
