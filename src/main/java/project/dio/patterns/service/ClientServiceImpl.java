package project.dio.patterns.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import project.dio.patterns.model.Address;
import project.dio.patterns.model.AddressRepository;
import project.dio.patterns.model.Client;
import project.dio.patterns.model.ClientRepository;

import java.util.Optional;

@Service
public class ClientServiceImpl implements ClientService {
    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    AddressRepository addressRepository;
    @Autowired
    private ViaCepService viaCepService;

    @Override
    public Iterable<Client> searchAll() {
        return clientRepository.findAll();
    }

    @Override
    public Client searchById(Long id) {
        Optional<Client> client = clientRepository.findById(id);
        return client.get();
    }

    @Override
    public void insert(Client client) {
        saveWithPostalCode(client);
    }

    @Override
    public void update(Long id, Client client) {
        Optional<Client> clientBd = clientRepository.findById(id);
        if (clientBd.isPresent()) {
            saveWithPostalCode(client);
        }
    }

    @Override
    public void delete(Long id) {
        clientRepository.deleteById(id);
    }

    private void saveWithPostalCode(Client client) {
        String postalCode = client.getAddress().getPostalCode();
        Address address = addressRepository.findById(postalCode).orElseGet(() -> {
            Address newAddress = viaCepService.getAddress(postalCode);
            addressRepository.save(newAddress);

            return newAddress;
        });
        client.setAddress(address);

        clientRepository.save(client);
    }
}
