package com.hrmanagement.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;


@Entity
@Table(name = "application")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "application_id")
    private Integer applicationId;

    @Column(name = "application_date", nullable = false)
    private LocalDate applicationDate;

    @Column(name = "status", nullable = false, length = 50)
    private String status;

    @Column(name = "application_method", nullable = false, length = 50)
    private String applicationMethod;

    @Column(name = "education_level", nullable = false, length = 50)
    private String educationLevel;

    @Column(name = "applicant_id", nullable = false)
    private Integer applicantId;

    @Column(name = "vacancy_id", nullable = false)
    private Integer vacancyId;


    @OneToOne(mappedBy = "application", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Hiring hiring;
}
