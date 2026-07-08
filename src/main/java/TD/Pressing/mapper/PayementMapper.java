package TD.Pressing.mapper;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import TD.Pressing.Dto.DtoRequests.PayementDtoRequests;
import TD.Pressing.Dto.DtoResponses.PayementDtoResponses;
import TD.Pressing.Entities.Payement;

@Component
public class PayementMapper {
	public Payement toEntity(PayementDtoRequests dto){
		Payement p = new Payement();
		p.setMontant(dto.montant());
		p.setStatut(dto.statut());
		return p;
	}

	public PayementDtoResponses toResponse(Payement p){
		return new PayementDtoResponses(
				p.getMontant(),
				p.getDate(),
				p.getStatut()
		);
	}
}
