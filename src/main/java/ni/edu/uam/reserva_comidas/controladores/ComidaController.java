package ni.edu.uam.reserva_comidas.controladores;

import ni.edu.uam.reserva_comidas.models.Comida;
import ni.edu.uam.reserva_comidas.servicios.ComidaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comidas")
public class ComidaController {
    private final ComidaService comidaService;

    public ComidaController(ComidaService comidaService) {
        this.comidaService = comidaService;
    }

    @GetMapping
    public List<Comida> getAllComidas() {
        return comidaService.getAllComidas();
    }

    @GetMapping("/{id}")
    public Comida getComidaById(@PathVariable Long id) {
        return comidaService.getComidaById(id);
    }

    @PostMapping
    public Comida saveComida(@RequestBody Comida comida) {
        return comidaService.saveComida(comida);
    }

    @PutMapping("/{id}")
    public Comida updateComida(@PathVariable Long id, @RequestBody Comida comida) {
        comida.setId(id);
        return comidaService.saveComida(comida);
    }

    @DeleteMapping("/{id}")
    public void deleteComida(@PathVariable Long id) {
        comidaService.deleteComida(id);
    }

}
