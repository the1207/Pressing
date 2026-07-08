package TD.Pressing.service;

import TD.Pressing.Dto.DtoRequests.ClientDtoResquests;
import TD.Pressing.Dto.DtoResponses.ClientDtoResponses;

import java.util.List;

public interface ClientService {
    ClientDtoResponses Create(ClientDtoResquests clientDtoResquests);
    ClientDtoResponses GetClient(Long id);
    ClientDtoResponses Update(Long id, ClientDtoResquests clientDtoResquests);
    void Delete(Long id);
    List<ClientDtoResponses> GetAllClient();
    }

