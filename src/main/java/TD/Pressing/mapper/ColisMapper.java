package TD.Pressing.mapper;

import TD.Pressing.Dto.DtoRequests.ColisDtoResquests;
import TD.Pressing.Dto.DtoResponses.ColisDtoResponses;
import TD.Pressing.Entities.Colis;
import org.springframework.stereotype.Component;

@Component
public class ColisMapper {
    public Colis toEntity(ColisDtoResquests colisDtoResquests){
        Colis colis = new Colis();
        colis.setDescription(colisDtoResquests.description());
        colis.setPoids(colisDtoResquests.poids());
        colis.setPrixUnitaire(colisDtoResquests.prixUnitaire());
        colis.setDateDebut(colisDtoResquests.dateDebut());
        colis.setDateFin(colisDtoResquests.dateFin());
        colis.setStatut(colisDtoResquests.statut());
        return colis;
    }
   public ColisDtoResponses toResponse(Colis colis){
        return new ColisDtoResponses(
                colis.getDescription(),
                colis.getPoids(),
                colis.getPrixUnitaire(),
                colis.getDateDebut(),
                colis.getDateFin(),
                colis.getStatut()
        );

    }
}
