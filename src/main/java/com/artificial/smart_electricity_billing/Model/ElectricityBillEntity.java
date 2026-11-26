
package com.artificial.smart_electricity_billing.Model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "electricity_bills")
public class ElectricityBillEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;

    private String meterNumber;

    private double unitsConsumed;

    private double ratePerUnit;

    private double totalAmount;

    private String paymentStatus;

    private LocalDateTime createdAt = LocalDateTime.now();
}
