package TD.Pressing.Dto.DtoRequests;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

public record ClientDtoResquests(
        String nom,
        String prenom,
        String contact,
        String adresse
){}
