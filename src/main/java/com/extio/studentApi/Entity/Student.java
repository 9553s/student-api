package com.extio.studentApi.Entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Entity
@Table(name = "student")
@Getter
public class Student {


    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank
    @Column(nullable = false ,length = 100)
    private String name;

    @Email
    @NotBlank
    @Column(nullable = false , unique = true,length = 150)
    private  String email;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String course;


    @CreationTimestamp
    @Column(name = "enrolled_at", updatable = false)
    private LocalDateTime enrolled_at;

    public Student() {
    }

}
