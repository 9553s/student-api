package com.extio.studentApi.DTO;

import java.time.LocalDateTime;
import java.util.UUID;

public class StudentResponse {


    private UUID id;

    private String name;
    private String email;
    private String course;
    private LocalDateTime enrolle_at;

    public StudentResponse(UUID id, String name, String email, String course, LocalDateTime enrolle_at) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
        this.enrolle_at = enrolle_at;
    }


    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDateTime getEnrolle_at() {
        return enrolle_at;
    }

    public void setEnrolle_at(LocalDateTime enrolle_at) {
        this.enrolle_at = enrolle_at;
    }
    public String getCourse() {

        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
