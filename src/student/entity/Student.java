package student.entity;

import student.annotations.MinAge;
import student.annotations.MinLengthForPassword;
import student.annotations.NotNull;

public class Student {
    @NotNull
    private String userName;
    @MinLengthForPassword(min = 8)
    @NotNull
    private String password;
    @MinAge(18)
    @NotNull
    private int age;

    public Student(String userName, String password, int age) {
        this.userName = userName;
        this.password = password;
        this.age = age;
    }
}
