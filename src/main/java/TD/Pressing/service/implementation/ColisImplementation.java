package TD.Pressing.service.implementation;

import TD.Pressing.Dto.DtoRequests.ColisDtoResquests;
import TD.Pressing.Dto.DtoResponses.ColisDtoResponses;
import TD.Pressing.Entities.Colis;
import TD.Pressing.Repositories.ColisRepository;
import TD.Pressing.mapper.ColisMapper;
import TD.Pressing.service.ColisService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ColisImplementation implements ColisService {
    private final ColisRepository colisRepository;
    private final ColisMapper colisMapper;
    public ColisImplementation(ColisRepository colisRepository, ColisMapper colisMapper){
        this.colisRepository = colisRepository;
        this.colisMapper = colisMapper;
    }


    @Override
    public ColisDtoResponses create(ColisDtoResquests colisDtoResquests) {
        Colis colis = colisMapper.toEntity(colisDtoResquests);
        colis.setDateDebut(LocalDate.now());
        Colis colis1 = colisRepository.save(colis);

        return  colisMapper.toResponse(colis1);

    }

    @Override
    public ColisDtoResponses GetColis(Long id) {
        Colis colis = colisRepository.findById(id).orElseThrow(()-> new RuntimeException("Colis non trouver"));
        return colisMapper.toResponse(colis);
    }

    @Override
    public ColisDtoResponses Update(Long id, ColisDtoResquests colisDtoResquests) {
        Colis colis = colisRepository.findById(id).orElseThrow(()-> new RuntimeException("Colis non trouver"));
        colis.setDescription(colisDtoResquests.description());
        colis.setDateDebut(colisDtoResquests.dateDebut());
        colis.setPoids(colisDtoResquests.poids());
        colis.setPrixUnitaire(colisDtoResquests.prixUnitaire());
        colis.setStatut(colisDtoResquests.statut());
        colisRepository.save(colis);
        return colisMapper.toResponse(colis);
    }

    @Override
    public void delete(Long id) {
        Colis colis = colisRepository.findById(id).orElseThrow(()-> new RuntimeException("Colis non trouver"));
        colisRepository.deleteById(id);

    }
}
