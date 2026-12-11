package edu.lucas.examendiciembre2.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.lucas.examendiciembre2.Dtos.PrestamoRequestDTO;
import edu.lucas.examendiciembre2.Dtos.PrestamoResponseDTO;
import edu.lucas.examendiciembre2.Services.IPrestamoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {

    @Autowired
    IPrestamoService prestamoService;

    @PostMapping("/")
    public ResponseEntity<PrestamoResponseDTO> crearPrestamo(@RequestBody PrestamoRequestDTO requestDTO) {

        try {
            ResponseEntity.ok(prestamoService.crearPrestamo(requestDTO));
        } catch (IllegalArgumentException e) {
            ResponseEntity.notFound().build();
        }

        return null;
    }

    @GetMapping("/")
    public String getMethodName(@RequestParam String param) {
        return new String();
    }

}
