package ni.edu.uam.reserva_comidas.servicios;

import ni.edu.uam.reserva_comidas.models.Cliente;
import ni.edu.uam.reserva_comidas.repository.ClienteRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepo clienteRepo;

    public ClienteService(ClienteRepo clienteRepo) {
        this.clienteRepo = clienteRepo;
    }

    public List<Cliente> getAllClientes() {
        return clienteRepo.findAll();
    }

    public Cliente getClienteById(Long id) {
        return clienteRepo.findById(id).orElse(null);
    }

    public Cliente saveCliente(Cliente cliente) {
        if (cliente.getComidas() != null) {
            cliente.getComidas().forEach(comida -> comida.setCliente(cliente));
        }
        return clienteRepo.save(cliente);
    }

    public void deleteCliente(Long id) {
        clienteRepo.deleteById(id);
    }
}

