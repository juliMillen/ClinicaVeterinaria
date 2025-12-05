package com.jm.ClinicaVeterinaria.Controller;

import com.jm.ClinicaVeterinaria.Entity.Duenio;
import com.jm.ClinicaVeterinaria.Service.DuenioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DuenioController {

    @Autowired
    private DuenioService duenioService;


    @GetMapping("/duenios")
    public ResponseEntity<List<Duenio>> obtenerDuenios(){
        return ResponseEntity.ok(duenioService.obtenerDuenios());
    }

    @GetMapping("/duenio/{id}")
    public ResponseEntity<Duenio> obtenerDuenioPorId(@PathVariable Long id){
        Duenio buscado = duenioService.obtenerPorId(id);
        return ResponseEntity.ok(buscado);
    }

    @PostMapping("/persona")
    public ResponseEntity<String> crearDuenio(@RequestBody Duenio duenio){
        duenioService.crearDuenio(duenio);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/duenio/editar/{id}")
    public ResponseEntity<String> editarDuenio(@PathVariable Long id,@RequestBody Duenio duenio){
        duenioService.actualizarDuenio(id, duenio);
        String mensaje = "Dueño editado correctamente";
        return new ResponseEntity<>(mensaje, HttpStatus.OK);
    }

    @DeleteMapping("/eliminarDuenio/{id}")
    public ResponseEntity<String> eliminarDuenioPorId(@PathVariable Long id){
        duenioService.eliminarDuenio(id);
        String mensaje = "Dueño eliminado correctamente";
        return new  ResponseEntity<>(mensaje, HttpStatus.OK);
    }
}
