package edu.lucas.examendiciembre2.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.lucas.examendiciembre2.Dtos.PrestamoRequestDTO;
import edu.lucas.examendiciembre2.Dtos.PrestamoResponseDTO;
import edu.lucas.examendiciembre2.Services.IPrestamoService;

@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {

    @Autowired
    IPrestamoService prestamoService;

    @PostMapping("/")
    public ResponseEntity<PrestamoResponseDTO> crearPrestamo(@RequestBody PrestamoRequestDTO requestDTO) {
        try {
            return ResponseEntity.ok(prestamoService.crearPrestamo(requestDTO));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/")
    public ResponseEntity<List<PrestamoResponseDTO>> devolverPrestamos() {
        return ResponseEntity.ok(prestamoService.devolverPrestamos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PrestamoResponseDTO> devolverPrestamoId(@PathVariable("id") Long id) {
        try {
            return ResponseEntity.ok(prestamoService.devolverPrestamoId(id));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPrestamo(@PathVariable("id") Long id) {
        try {
            prestamoService.eliminarPrestamo(id);
            return ResponseEntity.ok().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

}
