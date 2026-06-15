package org.tondeuse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tondeuse.models.Tondeuse;

public interface TondeuseRepository extends JpaRepository<Tondeuse,Integer> {
}
