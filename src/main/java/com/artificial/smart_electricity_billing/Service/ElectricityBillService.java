
package com.artificial.smart_electricity_billing.Service;

import com.artificial.smart_electricity_billing.Model.ElectricityBillEntity;
import com.artificial.smart_electricity_billing.Repository.ElectricityBillRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ElectricityBillService {

    private final ElectricityBillRepository repository;

    public ElectricityBillService(ElectricityBillRepository repository) {
        this.repository = repository;
    }

    public ElectricityBillEntity generateBill(ElectricityBillEntity bill) {

        double total = bill.getUnitsConsumed() * bill.getRatePerUnit();

        bill.setTotalAmount(total);
        bill.setPaymentStatus("PENDING");

        return repository.save(bill);
    }

    public List<ElectricityBillEntity> getAllBills() {
        return repository.findAll();
    }

    public ElectricityBillEntity getBillById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bill not found"));
    }

    public ElectricityBillEntity updateStatus(Long id, String status) {
        ElectricityBillEntity bill = getBillById(id);
        bill.setPaymentStatus(status);
        return repository.save(bill);
    }

    public void deleteBill(Long id) {
        repository.delete(getBillById(id));
    }
}
