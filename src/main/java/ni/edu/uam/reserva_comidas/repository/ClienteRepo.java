package ni.edu.uam.reserva_comidas.repository;

import ni.edu.uam.reserva_comidas.models.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepo extends JpaRepository<Cliente, Long> {
}

