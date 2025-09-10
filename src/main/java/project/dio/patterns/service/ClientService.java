package project.dio.patterns.service;

import project.dio.patterns.model.Client;

public interface ClientService {
    Iterable<Client> searchAll();
    Client searchById(Long id);
    void insert(Client client);
    void update(Long id, Client client);
    void delete(Long id);
}
