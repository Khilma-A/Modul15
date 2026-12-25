package com.example.demo.workorder.repository;

import com.example.demo.workorder.model.WorkOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

public interface WorkOrderRepository extends JpaRepository<WorkOrder, Integer> {

    @Modifying
    @Transactional
    @Query(value = "SET @count = 0", nativeQuery = true)
    void initCounter();

    @Modifying
    @Transactional
    @Query(value = "UPDATE work_order SET id = (@count := @count + 1) ORDER BY id", nativeQuery = true)
    void reorderIds();

    @Modifying
    @Transactional
    @Query(value = "ALTER TABLE work_order AUTO_INCREMENT = 1", nativeQuery = true)
    void resetAutoIncrement();
}
