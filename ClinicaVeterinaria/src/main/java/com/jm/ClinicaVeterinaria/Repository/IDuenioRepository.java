package com.jm.ClinicaVeterinaria.Repository;

import com.jm.ClinicaVeterinaria.Entity.Duenio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDuenioRepository extends JpaRepository<Duenio, Long> {
}
