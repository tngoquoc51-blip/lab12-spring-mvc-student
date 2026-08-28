package vn.edu.eaut.lab12.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.edu.eaut.lab12.model.Student;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    // Dung cho Bai 10: kiem tra ma sinh vien da ton tai chua
    Optional<Student> findByStudentCode(String studentCode);

    // Dung cho Bai 9: tim kiem sinh vien theo ho ten (khong phan biet hoa/thuong, tim gan dung)
    List<Student> findByFullNameContainingIgnoreCase(String fullName);
}