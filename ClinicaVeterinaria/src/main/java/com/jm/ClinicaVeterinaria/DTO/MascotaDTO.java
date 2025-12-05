package com.jm.ClinicaVeterinaria.DTO;

import com.jm.ClinicaVeterinaria.Entity.Duenio;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class MascotaDTO {

    private String nombreMascota;

    private String especie;

    private String raza;

    private String nombreDuenio;

    private String apellidoDuenio;
}
