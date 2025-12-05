package com.jm.ClinicaVeterinaria.Service;

import com.jm.ClinicaVeterinaria.DTO.MascotaDTO;
import com.jm.ClinicaVeterinaria.Entity.Mascota;
import com.jm.ClinicaVeterinaria.Repository.IMascotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MascotaService {

    @Autowired
    private IMascotaRepository mascotaRepository;

    public List<Mascota> obtenerMascotas() {
        return mascotaRepository.findAll();
    }


    public Mascota obtenerMascotaPorId(Long id) {
        if(id == null) return null;
        return mascotaRepository.findById(id).orElse(null);
    }

    public List<Mascota> obtenerMascotaPorRazaYEspecie(){
        List<Mascota> mascotas = obtenerMascotas();
        List<Mascota> mascotaPorRazaYEspecie = new ArrayList<>();

        for(Mascota masc : mascotas){
            if(masc.getRaza().equalsIgnoreCase("caniche") && masc.getEspecie().equalsIgnoreCase("perro")){
                mascotaPorRazaYEspecie.add(masc);
            }
        }
        return mascotaPorRazaYEspecie;
    }

    public List<MascotaDTO> obtenerMascotasConDuenios(){
        List<Mascota> listaMascotas = mascotaRepository.findAll();
        List<MascotaDTO> mascotasConDuenios = new ArrayList<>();
        MascotaDTO mascotaDTO = new MascotaDTO();

        for(Mascota masc : listaMascotas){
            mascotaDTO.setNombreMascota(masc.getNombre());
            mascotaDTO.setEspecie(masc.getEspecie());
            mascotaDTO.setRaza(masc.getRaza());
            mascotaDTO.setNombreDuenio(masc.getMiDuenio().getNombre());
            mascotaDTO.setApellidoDuenio(masc.getMiDuenio().getApellido());
            mascotasConDuenios.add(mascotaDTO);
            mascotaDTO = new MascotaDTO();
        }
        return mascotasConDuenios;
    }

    public void crearMascota(Mascota Mascota) {
        if(Mascota == null) return;
        mascotaRepository.save(Mascota);
    }

    public void editarMascota(Long id,Mascota mascota) {
        if(id == null) return;
        Mascota buscada = mascotaRepository.findById(id).orElse(null);
        if(buscada == null) return;
        buscada.setId(mascota.getId());
        buscada.setNombre(mascota.getNombre());
        buscada.setRaza(mascota.getRaza());
        buscada.setEspecie(mascota.getEspecie());
        buscada.setColor(mascota.getColor());
        buscada.setMiDuenio(mascota.getMiDuenio());
        mascotaRepository.save(buscada);
    }

    public void eliminarMascota(Long id) {
        if(id == null) return;
        mascotaRepository.deleteById(id);
    }
}
