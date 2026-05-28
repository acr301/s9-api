package ni.edu.uam.reserva_comidas.repository;

import ni.edu.uam.reserva_comidas.models.Comida;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComidaRepo extends JpaRepository<Comida, Long>{

}
