package vn.edu.eaut.lab12.service;

import org.springframework.stereotype.Service;
import vn.edu.eaut.lab12.model.Student;
import vn.edu.eaut.lab12.repository.StudentRepository;

import java.util.List;
import java.util.Optional;

/**
 * Bai 2: Service xu ly nghiep vu sinh vien.
 * Da nang cap: khong con dung List trong bo nho, ma goi StudentRepository (JPA) de
 * doc/ghi that vao MySQL. Bo sung ham cho Bai 6 (xem chi tiet), Bai 7 (sua),
 * Bai 8 (xoa), Bai 9 (tim kiem).
 */
@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /** Bai 3: lay toan bo danh sach */
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    /** Bai 6: xem chi tiet theo id */
    public Optional<Student> findById(Long id) {
        return studentRepository.findById(id);
    }

    /** Bai 4: them moi / Bai 7: cap nhat (JPA tu quyet dinh INSERT hay UPDATE dua vao id) */
    public Student save(Student student) {
        return studentRepository.save(student);
    }

    /** Bai 8: xoa sinh vien theo id */
    public void deleteById(Long id) {
        studentRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return studentRepository.existsById(id);
    }

    /** Bai 9: tim kiem theo ho ten, keyword rong thi tra ve toan bo danh sach */
    public List<Student> search(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return findAll();
        }
        return studentRepository.findByFullNameContainingIgnoreCase(keyword.trim());
    }
}