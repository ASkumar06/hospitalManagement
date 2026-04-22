package com.springboot.basics.hospitalManagement.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.springboot.basics.hospitalManagement.types.BloodGroupType;
import jakarta.persistence.*;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@ToString
@Table(
        uniqueConstraints = {
                @UniqueConstraint(name = "email_constraint", columnNames = "email"),
                @UniqueConstraint(name="name_birthdate_constraint",columnNames = {"name","birthDate"})
        },
        indexes={
                @Index(name = "birthDate_idx", columnList = "birthDate")
        }
)
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    
    @ToString.Exclude
    private LocalDate birthDate;

    private String email;

    private String gender;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @Enumerated(EnumType.STRING)
    private BloodGroupType bloodGroup;
}
