package vn.edu.eaut.lab12.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Bai 10: Annotation kiem tra ma sinh vien khong bi trung trong danh sach hien co.
 * Gan o cap TYPE (tren ca class Student) vi validator can biet ca id lan studentCode
 * de phan biet truong hop "sua chinh no" voi truong hop "trung voi sinh vien khac".
 */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = UniqueStudentCodeValidator.class)
public @interface UniqueStudentCode {

    String message() default "Mã sinh viên đã tồn tại trong danh sách";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}