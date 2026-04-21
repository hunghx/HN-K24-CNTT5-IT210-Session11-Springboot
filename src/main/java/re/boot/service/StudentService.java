package re.boot.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import re.boot.model.Student;
import re.boot.repository.StudentDao;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentDao studentDao;

    public List<Student> getStudents() {
        return studentDao.getStudents();
    }

    public void deleteStudent(Long id){
        studentDao.deleteById(id);
    }
    public void addStudent(Student student){
        // tạo id
        // xử ly validate chuyên sâu nếu có
        student.setId(getNewId()); // id tự tăng
        studentDao.addStudent(student);
    }
    private Long getNewId(){
        return getStudents().stream().map(Student::getId)
                .max(Comparator.naturalOrder())
                .orElse(0L)+1;
    }

    public Student getStudentById(Long id){
        return studentDao.getStudentById(id);
    }
    public void updateStudent(Student student){
        studentDao.updateStudent(student);
    }
}
