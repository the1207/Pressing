package TD.Pressing.Dto.DtoResponses;

import TD.Pressing.enumeration.Statut;

import java.time.LocalDate;

public record ColisDtoResponses(
        String description,
        Double poids,
        Double prixUnitaire,
        LocalDate dateDebut,
        LocalDate dateFin,
        Statut statut
) { }
