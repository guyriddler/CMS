package gov.circuitcourt.CMS.models;

import java.time.LocalDate;

public record ChargesDTO (
        String cycle,
        String chargeCode,
        String description,
        String statute,
        String chargeCount,
        Character chargeType,
        Character chargeClass,
        LocalDate arraignDate,
        LocalDate findingDate,
        String findingConcl,
        String findingManner,
        String findingDiv,
        String findingJudge
){}
