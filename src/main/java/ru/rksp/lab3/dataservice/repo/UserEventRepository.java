package ru.rksp.lab3.dataservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserEventRepository extends JpaRepository<ru.rksp.lab3.dataservice.entity.UserEvent, Long> {
}
