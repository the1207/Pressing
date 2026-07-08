package TD.Pressing.mapper;

import TD.Pressing.Dto.DtoRequests.ClientDtoResquests;
import TD.Pressing.Dto.DtoResponses.ClientDtoResponses;
import TD.Pressing.Entities.Client;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ClientMapper {
    public Client toEntity(ClientDtoResquests clientDtoResquests){
        Client client = new Client();
        client.setNom(clientDtoResquests.nom());
        client.setPrenom(clientDtoResquests.prenom());
        client.setContact(clientDtoResquests.contact());
        client.setAdresse(clientDtoResquests.adresse());
        return client;
    }
    public ClientDtoResponses toResponse(Client client){
        return new ClientDtoResponses(
                client.getNom(),
                client.getPrenom(),
                client.getContact(),
                client.getAdresse(),
                client.getDateCreation()

        );

    }
    public List<ClientDtoResponses> toResponseList(List<Client> clientList){
        return clientList.stream().map(this::toResponse).toList();
    }


}
