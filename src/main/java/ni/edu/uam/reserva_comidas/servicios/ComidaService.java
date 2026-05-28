package ni.edu.uam.reserva_comidas.servicios;

import ni.edu.uam.reserva_comidas.models.Comida;
import ni.edu.uam.reserva_comidas.repository.ComidaRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComidaService {

    private final ComidaRepo comidaRepo;

    public ComidaService(ComidaRepo comidaRepo) {
        this.comidaRepo = comidaRepo;
    }

    public List<Comida> getAllComidas() {
        return comidaRepo.findAll();
    }

    public Comida getComidaById(Long id) {
        return comidaRepo.findById(id).orElse(null);
    }

    public Comida saveComida(Comida comida) {
        return comidaRepo.save(comida);
    }

    public void deleteComida(Long id) {
        comidaRepo.deleteById(id);
    }

}
