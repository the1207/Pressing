package TD.Pressing.service.implementation;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import TD.Pressing.Dto.DtoRequests.PayementDtoRequests;
import TD.Pressing.Dto.DtoResponses.PayementDtoResponses;
import TD.Pressing.Entities.Payement;
import TD.Pressing.Repositories.PayementRepository;
import TD.Pressing.mapper.PayementMapper;
import TD.Pressing.service.PayementService;

@Service
public class PayementImplementation implements PayementService {

	private final PayementRepository payementRepository;
	private final PayementMapper payementMapper;

	public PayementImplementation(PayementRepository payementRepository, PayementMapper payementMapper) {
		this.payementRepository = payementRepository;
		this.payementMapper = payementMapper;
	}

	@Override
	public PayementDtoResponses Create(PayementDtoRequests payementDtoRequests) {
		Payement p = payementMapper.toEntity(payementDtoRequests);
		Payement saved = payementRepository.save(p);
		return payementMapper.toResponse(saved);
	}

	@Override
	public PayementDtoResponses GetPayement(Long id) {
		Payement p = payementRepository.findById(id).orElseThrow(() -> new RuntimeException("Payement non trouvé"));
		return payementMapper.toResponse(p);
	}

	@Override
	public PayementDtoResponses Update(Long id, PayementDtoRequests payementDtoRequests) {
		Payement p = payementRepository.findById(id).orElseThrow(() -> new RuntimeException("Payement non trouvé"));
		p.setMontant(payementDtoRequests.montant());
		p.setDate(payementDtoRequests.date());
		p.setStatut(payementDtoRequests.statut());
		payementRepository.save(p);
		return payementMapper.toResponse(p);
	}

	@Override
	public void Delete(Long id) {
		Payement p = payementRepository.findById(id).orElseThrow(() -> new RuntimeException("Payement non trouvé"));
		payementRepository.deleteById(id);
	}
}
