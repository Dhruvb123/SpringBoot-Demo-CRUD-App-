package com.example.crudinmemory.Repository;

import com.example.crudinmemory.Entity.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class StudentRepository {
    // In Memory
    private final List<Student> students = new ArrayList<>();

    public StudentRepository() {
        students.add(new Student(1L, "John Doe", 20, 85.5));
        students.add(new Student(2L, "Jane Smith", 22, 92.0));
        students.add(new Student(3L, "Bob Johnson", 19, 78.5));
    }

    public List<Student> getAll(){
        return students;
    }

    public Optional<Student> getById(Long id) {
        return students.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst();
    }

    public void addStudent(Student student){
        students.add(student);
    }

    public boolean updateStudent(Student stud){
        Optional<Student> st = getById(stud.getId());
        if(st.isPresent()){
            Student cur = st.get();
            cur.setId(stud.getId());
            cur.setAge(stud.getAge());
            cur.setName(stud.getName());
            cur.setScore(stud.getScore());
        }
        return st.isPresent();
    }

    public boolean patchStudent(Long id, Student partialStudent) {
        return students.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .map(existing -> {
                    // Update ONLY provided fields
                    Optional.ofNullable(partialStudent.getName()).ifPresent(existing::setName);
                    Optional.ofNullable(partialStudent.getAge()).ifPresent(existing::setAge);
                    Optional.ofNullable(partialStudent.getScore()).ifPresent(existing::setScore);
                    return true;
                })
                .orElse(false);
    }

    public boolean deleteById(Long id) {
        return students.removeIf(student -> student.getId().equals(id));
    }


}
