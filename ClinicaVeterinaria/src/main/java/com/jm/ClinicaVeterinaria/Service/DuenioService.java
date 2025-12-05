package com.jm.ClinicaVeterinaria.Service;

import com.jm.ClinicaVeterinaria.Entity.Duenio;
import com.jm.ClinicaVeterinaria.Repository.IDuenioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DuenioService {

    @Autowired
    public IDuenioRepository duenioRepository;

    public List<Duenio> obtenerDuenios() {
        return duenioRepository.findAll();
    }

    public Duenio obtenerPorId(Long id) {
        return  duenioRepository.findById(id).orElse(null);
    }

    public void crearDuenio(Duenio duenio) {
        if(duenio == null) {
            return;
        }
        duenioRepository.save(duenio);
    }

    public void actualizarDuenio(Long id,Duenio duenio) {
        if(id == null) {
            return;
        }
        Duenio aActualizar = duenioRepository.findById(id).orElse(null);
        aActualizar.setIdDuenio(duenio.getIdDuenio());
        aActualizar.setNombre(duenio.getNombre());
        aActualizar.setApellido(duenio.getApellido());
        aActualizar.setDni(duenio.getDni());
        aActualizar.setCelular(duenio.getCelular());
        duenioRepository.save(aActualizar);
    }

    public void eliminarDuenio(Long id) {
        Duenio aEliminar = duenioRepository.findById(id).orElse(null);
        if(aEliminar != null) {
            duenioRepository.delete(aEliminar);
        }
    }
}
