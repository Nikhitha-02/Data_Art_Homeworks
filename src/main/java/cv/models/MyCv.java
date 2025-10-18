package cv.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MyCv {
    private String name;
    private int age;
    private String address;
    private String email;
    private String phone;
    private String skills;
    private String education;
    private String internship;
    private String project;
    private String strengths;
    private String languages;
}
