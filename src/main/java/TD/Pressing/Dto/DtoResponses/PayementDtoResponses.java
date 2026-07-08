package TD.Pressing.Dto.DtoResponses;

import java.time.LocalDate;

import TD.Pressing.enumeration.Statut;

public record PayementDtoResponses (
        Double montant,
        LocalDate date,
        Statut statut
){}
