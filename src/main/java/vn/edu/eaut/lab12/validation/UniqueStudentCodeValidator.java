package vn.edu.eaut.lab12.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import vn.edu.eaut.lab12.model.Student;
import vn.edu.eaut.lab12.repository.StudentRepository;

import java.util.Optional;

/**
 * Bai 10: Validator kiem tra ma sinh vien khong trung.
 * - Neu them moi (id == null): chi can khong ton tai studentCode nao trung.
 * - Neu sua (id != null): cho phep trung voi chinh no, nhung khong duoc trung voi sinh vien khac.
 */
@Component
public class UniqueStudentCodeValidator implements ConstraintValidator<UniqueStudentCode, Student> {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public boolean isValid(Student student, ConstraintValidatorContext context) {
        if (student.getStudentCode() == null || student.getStudentCode().isBlank()) {
            // De @NotBlank o field studentCode xu ly truong hop rong, o day coi la hop le
            return true;
        }

        Optional<Student> existing = studentRepository.findByStudentCode(student.getStudentCode());

        boolean isDuplicate = existing.isPresent()
                && (student.getId() == null || !existing.get().getId().equals(student.getId()));

        if (isDuplicate) {
            // Gan loi vao dung field studentCode de hien thi len form dung vi tri
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Mã sinh viên đã tồn tại trong danh sách")
                    .addPropertyNode("studentCode")
                    .addConstraintViolation();
            return false;
        }

        return true;
    }
}