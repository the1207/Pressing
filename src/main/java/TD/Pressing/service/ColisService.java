package TD.Pressing.service;

import TD.Pressing.Dto.DtoRequests.ColisDtoResquests;
import TD.Pressing.Dto.DtoResponses.ColisDtoResponses;

public interface ColisService {
    ColisDtoResponses create(ColisDtoResquests colisDtoResquests);
    ColisDtoResponses GetColis(Long id);
    ColisDtoResponses Update(Long id, ColisDtoResquests colisDtoResquests);
    void delete(Long id);
}
