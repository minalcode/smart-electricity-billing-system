
package com.artificial.smart_electricity_billing.Repository;

import com.artificial.smart_electricity_billing.Model.ElectricityBillEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ElectricityBillRepository
        extends JpaRepository<ElectricityBillEntity, Long> {
}
