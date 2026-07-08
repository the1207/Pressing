package TD.Pressing.service.implementation;

import TD.Pressing.Dto.DtoRequests.ClientDtoResquests;
import TD.Pressing.Dto.DtoResponses.ClientDtoResponses;
import TD.Pressing.Entities.Client;
import TD.Pressing.Repositories.ClientRepository;
import TD.Pressing.mapper.ClientMapper;
import TD.Pressing.service.ClientService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ClientImplementation implements ClientService {

private final ClientRepository clientRepository;
private final ClientMapper clientMapper;
    public ClientImplementation(ClientRepository clientRepository, ClientMapper clientMapper) {
        this.clientRepository = clientRepository;
        this.clientMapper = clientMapper;
    }

    @Override
    public ClientDtoResponses Create(ClientDtoResquests clientDtoResquests) {
        //conversion du dto en entite
        Client client = clientMapper.toEntity(clientDtoResquests);
        client.setDateCreation(LocalDate.now());
        //sauvegarde en base de donnee
        Client client1 = clientRepository.save(client);


        return clientMapper.toResponse(client1);
    }

    @Override
    public ClientDtoResponses GetClient(Long id) {
        //recherche de client par id
        Client client = clientRepository.findById(id).orElseThrow(()-> new RuntimeException("erreur client non trouve"));
        return clientMapper.toResponse(client);
    }

    @Override
    public ClientDtoResponses Update(Long id, ClientDtoResquests clientDtoResquests) {
        Client client = clientRepository.findById(id).orElseThrow(()-> new RuntimeException("erreur client non trouve"));
        client.setNom(clientDtoResquests.nom());
        client.setPrenom(clientDtoResquests.prenom());
        client.setContact(clientDtoResquests.contact());
        client.setAdresse(clientDtoResquests.adresse());

        clientRepository.save(client);
        return clientMapper.toResponse(client);
    }

    @Override
    public void Delete(Long id) {

        if(id == null){
            throw new IllegalArgumentException("l'id est nul");
        }
        Client client = clientRepository.findById(id).orElseThrow(()-> new RuntimeException("erreur client non trouve"));
        clientRepository.deleteById(id);
    }

    @Override
    public List<ClientDtoResponses> GetAllClient() {
        List<Client> clientList = clientRepository.findAll();
        return clientMapper.toResponseList(clientList);
    }
}
