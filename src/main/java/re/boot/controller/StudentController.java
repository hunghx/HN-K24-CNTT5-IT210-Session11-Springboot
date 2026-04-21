package re.boot.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import re.boot.model.Student;
import re.boot.service.StudentService;

@Controller
@RequestMapping("/students") // đường dẫn chung
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;
    // hiển thị
    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("students",studentService.getStudents());
        return "student/list";
    }
    // xóa
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        studentService.deleteStudent(id);
        // điều hướng về trang danh sách
        return "redirect:/students/list";
    }

    // Hiển thị form
    @GetMapping("/form-add")
    public String formAdd(Model model) {
        model.addAttribute("student", new Student());
        return "student/add";
    }

    // submit
    @PostMapping("/add")
    public String addStudent(Student student) {
        studentService.addStudent(student);
        return "redirect:/students/list";
    }

    // form cập nhật
    @GetMapping("/form-edit/{id}")
    public String formEdit(@PathVariable Long id,Model model) {
        model.addAttribute("student", studentService.getStudentById(id));
        return "student/edit";
    }

    // submit
    @PostMapping("/update")
    public String updateStudent(Student student) {
        studentService.updateStudent(student);
        return "redirect:/students/list";
    }
}
