package com.Route.ClinicManagmentSystem.model;

import com.Route.ClinicManagmentSystem.enums.PaymentMethod;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(nullable = false)
    private LocalDateTime paymentDate;

    @OneToOne(mappedBy = "payment")
    private Invoice invoice;


    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;
}
