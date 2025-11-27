package com.ridsys.rsms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ridsys.rsms.models.Dummy;

public interface DummyRepository extends JpaRepository<Dummy, Integer> {

}
