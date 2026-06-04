package com.hrmanagement.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;


@Entity
@Table(name = "hiring")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Hiring {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "hiring_id")
    private Integer hiringId;

    @Column(name = "hiring_date", nullable = false)
    private LocalDate hiringDate;

    @Column(name = "contract_type", nullable = false, length = 50)
    private String contractType;

    @Column(name = "final_salary", nullable = false, precision = 12, scale = 2)
    private BigDecimal finalSalary;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "application_id", nullable = false,
            foreignKey = @ForeignKey(
                    name = "fk_hiring_application",
                    foreignKeyDefinition = "FOREIGN KEY (application_id) " +
                            "REFERENCES application(application_id) " +
                            "ON DELETE CASCADE ON UPDATE CASCADE"))
    private Application application;
}
