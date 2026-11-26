
package com.artificial.smart_electricity_billing.Controller;

import com.artificial.smart_electricity_billing.Model.ElectricityBillEntity;
import com.artificial.smart_electricity_billing.Service.ElectricityBillService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bills")
public class ElectricityBillController {

    private final ElectricityBillService service;

    public ElectricityBillController(ElectricityBillService service) {
        this.service = service;
    }

    @PostMapping
    public ElectricityBillEntity generateBill(@RequestBody ElectricityBillEntity bill) {
        return service.generateBill(bill);
    }

    @GetMapping
    public List<ElectricityBillEntity> getAllBills() {
        return service.getAllBills();
    }

    @GetMapping("/{id}")
    public ElectricityBillEntity getBillById(@PathVariable Long id) {
        return service.getBillById(id);
    }

    @PutMapping("/{id}/status")
    public ElectricityBillEntity updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return service.updateStatus(id, status);
    }

    @DeleteMapping("/{id}")
    public String deleteBill(@PathVariable Long id) {
        service.deleteBill(id);
        return "Electricity bill deleted successfully";
    }
}
