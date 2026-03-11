package com.alura.forohub.controller;

import com.alura.forohub.domain.topico.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository topicoRepository;

    @PostMapping
    public void registrarTopico(@RequestBody @Valid DatosRegistroTopico datosRegistroTopico) {
        topicoRepository.save(new Topico(datosRegistroTopico));
        System.out.println("¡Tópico guardado en la base de datos!: " + datosRegistroTopico.titulo());
    }

    @GetMapping
    public List<DatosListadoTopico> listarTopicos() {
        return topicoRepository.findAll().stream().map(DatosListadoTopico::new).toList();
    }

    @PutMapping
    @jakarta.transaction.Transactional
    public void actualizarTopico(@RequestBody @Valid DatosActualizarTopico datos) {
        Topico topico = topicoRepository.getReferenceById(datos.id());
        topico.actualizarInformacion(datos);
    }

    @DeleteMapping("/{id}")
    @jakarta.transaction.Transactional
    public void eliminarTopico(@PathVariable Long id) {
        Topico topico = topicoRepository.getReferenceById(id);
        topicoRepository.delete(topico);
    }

    @GetMapping("/{id}")
    public org.springframework.http.ResponseEntity detallarTopico(@PathVariable Long id) {
        var optionalTopico = topicoRepository.findById(id);

        if (optionalTopico.isPresent()) {
            var topico = optionalTopico.get();
            return org.springframework.http.ResponseEntity.ok(new DatosDetalleTopico(topico));
        }

        return org.springframework.http.ResponseEntity.notFound().build();
    }
}