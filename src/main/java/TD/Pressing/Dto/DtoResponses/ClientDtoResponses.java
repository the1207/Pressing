package TD.Pressing.Dto.DtoResponses;

import TD.Pressing.enumeration.Statut;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;

public record ClientDtoResponses (
         String nom,
         String prenom,
         String contact,
         String adresse,
         LocalDate dateCreation
){

}
