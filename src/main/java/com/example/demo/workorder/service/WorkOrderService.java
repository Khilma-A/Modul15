package com.example.demo.workorder.service;

import com.example.demo.workorder.model.WorkOrder;
import com.example.demo.workorder.repository.WorkOrderRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class WorkOrderService {

    private final WorkOrderRepository repository;

    public WorkOrderService(WorkOrderRepository repository) {
        this.repository = repository;
    }

    public List<WorkOrder> findAll() {
        return repository.findAll();
    }

    public WorkOrder create(WorkOrder wo) {
        return repository.save(wo);
    }

    public WorkOrder update(Integer id, WorkOrder data) {
        WorkOrder existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("WorkOrder tidak ditemukan: " + id));
        existing.setNamaPekerjaan(data.getNamaPekerjaan());
        existing.setPemohon(data.getPemohon());
        existing.setTanggal(data.getTanggal());
        existing.setDeskripsi(data.getDeskripsi());
        existing.setHarga(data.getHarga());
        existing.setStatus(data.getStatus());
        return repository.save(existing);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
        repository.initCounter();
        repository.reorderIds();
        repository.resetAutoIncrement();
    }
}
