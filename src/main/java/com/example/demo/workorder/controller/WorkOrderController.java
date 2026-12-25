package com.example.demo.workorder.controller;

import com.example.demo.workorder.model.WorkOrder;
import com.example.demo.workorder.service.WorkOrderService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/workorders")
public class WorkOrderController {

    private final WorkOrderService service;

    public WorkOrderController(WorkOrderService service) {
        this.service = service;
    }

    @GetMapping
    public List<WorkOrder> getAll() {
        return service.findAll();
    }

    @PostMapping
    public WorkOrder create(@RequestBody WorkOrder wo) {
        return service.create(wo);
    }

    @PutMapping("/{id}")
    public WorkOrder update(@PathVariable Integer id, @RequestBody WorkOrder wo) {
        return service.update(id, wo);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
