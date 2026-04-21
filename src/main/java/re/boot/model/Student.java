package re.boot.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
// lombok
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Student {
    private Long id;
    private String name;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate birthDate;
    private String email;
    private String phone;
    private SexEnum sex;
}
