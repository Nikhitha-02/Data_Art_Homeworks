package cv.tests;

import cv.models.MyCv;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class CvTest {

    private MyCv myCv;

    @BeforeClass
    public void setUp() {
        myCv = MyCv.builder()
                .name("Muni Nikhitha")
                .age(23)
                .address("Tirupathi, Andhra Pradesh")
                .email("nikhitha8@gmail.com")
                .phone("+91-9381945678")
                .skills("Python, Core Java, Selenium, Manual/Regression/UI testing")
                .education("B.Tech (CSE) - SVEC - CGPA 8.32")
                .internship("QA Intern | NANDNOR Software Solutions Pvt Ltd | Jan 2025 – Jun 2025")
                .project("Zero Trust Branch Project - contributed to secure SDB architecture")
                .strengths("Team collaboration, ability to work under pressure")
                .languages("English, Telugu")
                .build();
    }

    @Test
    public void printMyCv() {
        System.out.println(myCv);

        System.out.println("----- BEAUTIFIED CV -----");
        System.out.println("Name        : " + myCv.getName());
        System.out.println("Age         : " + myCv.getAge());
        System.out.println("Address     : " + myCv.getAddress());
        System.out.println("Email       : " + myCv.getEmail());
        System.out.println("Phone       : " + myCv.getPhone());
        System.out.println("Skills      : " + myCv.getSkills());
        System.out.println("Education   : " + myCv.getEducation());
        System.out.println("Internship  : " + myCv.getInternship());
        System.out.println("Project     : " + myCv.getProject());
        System.out.println("Strengths   : " + myCv.getStrengths());
        System.out.println("Languages   : " + myCv.getLanguages());
        System.out.println("--------------------------");
    }

    @AfterClass
    public void validateCvFields() {
        assertThat(myCv.getName()).isNotBlank();
        assertThat(myCv.getAge()).isGreaterThan(0);
        assertThat(myCv.getAddress()).isNotBlank();
        assertThat(myCv.getEmail()).isNotBlank().contains("@");
        assertThat(myCv.getPhone()).isNotBlank();
        assertThat(myCv.getSkills()).isNotBlank();
        assertThat(myCv.getEducation()).isNotBlank();
        assertThat(myCv.getInternship()).isNotBlank();

        
        assertThat(myCv.getEmail()).matches(".+@.+\\..+");
        System.out.println("All CV fields validated successfully!");
    }
}
