package vn.edu.eaut.lab12.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import vn.edu.eaut.lab12.model.Student;
import vn.edu.eaut.lab12.service.StudentService;

import java.util.Optional;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    /**
     * Bai 3 + Bai 9: Hien thi danh sach, ho tro tim kiem qua query param ?keyword=
     * GET /students            -> toan bo danh sach
     * GET /students?keyword=an -> loc theo ho ten chua "an"
     */
    @GetMapping
    public String list(@RequestParam(required = false) String keyword, Model model) {
        model.addAttribute("students", studentService.search(keyword));
        model.addAttribute("keyword", keyword == null ? "" : keyword);
        return "students/list";
    }

    /**
     * Bai 6: Xem chi tiet mot sinh vien theo id.
     * GET /students/{id}
     */
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Optional<Student> student = studentService.findById(id);
        if (student.isEmpty()) {
            return "redirect:/students?notfound=" + id;
        }
        model.addAttribute("student", student.get());
        return "students/detail";
    }

    /**
     * Bai 4: Hien thi form them sinh vien moi.
     * GET /students/create
     */
    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("isEdit", false);
        return "students/form";
    }

    /**
     * Bai 7: Hien thi form voi du lieu co san de sua.
     * GET /students/edit/{id}
     */
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Optional<Student> student = studentService.findById(id);
        if (student.isEmpty()) {
            return "redirect:/students?notfound=" + id;
        }
        model.addAttribute("student", student.get());
        model.addAttribute("isEdit", true);
        return "students/form";
    }

    /**
     * Bai 4 + Bai 5 + Bai 10: Luu sinh vien moi.
     * @Valid kich hoat ca validate tung field (@NotBlank, @Size, @Email)
     * lan validate ca object (@UniqueStudentCode - Bai 10).
     * POST /students/save
     */
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("student") Student student,
                       BindingResult result,
                       Model model) {
        if (result.hasErrors()) {
            model.addAttribute("isEdit", false);
            return "students/form";
        }
        studentService.save(student);
        return "redirect:/students";
    }

    /**
     * Bai 7: Cap nhat sinh vien da ton tai.
     * POST /students/update/{id}
     */
    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("student") Student student,
                         BindingResult result,
                         Model model) {
        // Dam bao khong the doi id qua form (tranh loi giai ma sai id khi submit)
        student.setId(id);

        if (result.hasErrors()) {
            model.addAttribute("isEdit", true);
            return "students/form";
        }
        studentService.save(student);
        return "redirect:/students/" + id;
    }

    /**
     * Bai 8: Xoa sinh vien khoi danh sach.
     * GET /students/delete/{id}  (dung GET + confirm() phia JS cho don gian trong pham vi lab)
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        studentService.deleteById(id);
        return "redirect:/students?deleted=" + id;
    }
}