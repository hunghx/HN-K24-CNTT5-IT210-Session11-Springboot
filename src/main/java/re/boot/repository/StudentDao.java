package re.boot.repository;

import org.springframework.stereotype.Repository;
import re.boot.model.SexEnum;
import re.boot.model.Student;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
@Repository
public class StudentDao {
    private static final List<Student> students = new ArrayList<>();
    static {
        students.add(new Student(1L,"Nguyen Van A", LocalDate.of(2006,10,10),"anv@gmail.com","0974385645", SexEnum.MALE));
    }
    public List<Student> getStudents() {
        return students;
    }

    public void deleteById(Long id) {
        Student s = getStudentById(id);
        if(s!=null){
            students.remove(s);
        }
    }

    public Student getStudentById(Long id) {
        return students.stream().filter(s->s.getId().equals(id))
                .findFirst().orElse(null);
    }

    public void addStudent(Student student){
        students.add(student);
    }

    public void updateStudent(Student student){
        int index = students.indexOf(getStudentById(student.getId()));
        if(index!=-1){
            students.set(index,student);
        }
        System.out.println("Kết thúc");
    }
}
