package TD.Pressing.service;

import TD.Pressing.Dto.DtoRequests.PayementDtoRequests;
import TD.Pressing.Dto.DtoResponses.PayementDtoResponses;

public interface PayementService {
	PayementDtoResponses Create(PayementDtoRequests payementDtoRequests);
	PayementDtoResponses GetPayement(Long id);
	PayementDtoResponses Update(Long id, PayementDtoRequests payementDtoRequests);
	void Delete(Long id);
}
