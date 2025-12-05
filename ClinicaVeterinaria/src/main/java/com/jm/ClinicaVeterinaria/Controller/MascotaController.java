package com.jm.ClinicaVeterinaria.Controller;

import com.jm.ClinicaVeterinaria.DTO.MascotaDTO;
import com.jm.ClinicaVeterinaria.Entity.Mascota;
import com.jm.ClinicaVeterinaria.Service.MascotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MascotaController {

    @Autowired
    private MascotaService mascotaService;


    @GetMapping("/mascotas")
    public ResponseEntity<List<Mascota>> obtenerMascotas(){
        return ResponseEntity.ok(mascotaService.obtenerMascotas());
    }

    @GetMapping("/mascota/{id}")
    public ResponseEntity<Mascota> obtenerMascotaPorId(@PathVariable Long id){
        Mascota buscada = mascotaService.obtenerMascotaPorId(id);
        return ResponseEntity.ok(buscada);
    }

    @GetMapping("/mascotasPorRazaYEspecie")
    public ResponseEntity<List<Mascota>> obtenerMascotasPorRazaYEspecie(){
        return ResponseEntity.ok(mascotaService.obtenerMascotaPorRazaYEspecie());
    }

    @GetMapping("/mascotasConDuenio")
    public ResponseEntity<List<MascotaDTO>> obtenerMascotasDTO(){
        return ResponseEntity.ok(mascotaService.obtenerMascotasConDuenios());
    }

    @PostMapping("/mascota")
    public ResponseEntity<String> crearMascota(@RequestBody Mascota mascota){
        mascotaService.crearMascota(mascota);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/mascota/editar/{id}")
    public ResponseEntity<String> editarMascota(@PathVariable Long id,@RequestBody Mascota mascota){
        mascotaService.editarMascota(id, mascota);
        String mensaje = "Mascota editada correctamente";
        return new ResponseEntity<>(mensaje, HttpStatus.OK);
    }

    @DeleteMapping("/eliminarMascota/{id}")
    public ResponseEntity<String> eliminarMascotaPorId(@PathVariable Long id){
        mascotaService.eliminarMascota(id);
        String mensaje = "Mascota eliminada correctamente";
        return new  ResponseEntity<>(mensaje, HttpStatus.OK);
    }

}
