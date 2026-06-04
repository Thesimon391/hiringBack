package com.hrmanagement.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;


@Entity
@Table(name = "contracts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Contract {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "contract_code", nullable = false, length = 80)
    private String contractCode;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "contract_type", nullable = false, length = 50)
    @Builder.Default
    private String contractType = "Fixed-term";

    @Column(name = "employee_name", nullable = false, length = 150)
    private String employeeName;

    @Column(name = "job_title", length = 100)
    private String jobTitle;

    @Column(name = "salary", precision = 12, scale = 2)
    private BigDecimal salary;

    @Column(name = "status", nullable = false, length = 30)
    @Builder.Default
    private String status = "Active";
}
