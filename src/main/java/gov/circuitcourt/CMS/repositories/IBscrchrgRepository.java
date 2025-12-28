package gov.circuitcourt.CMS.repositories;

import gov.circuitcourt.CMS.entities.Bscrchrg;
import gov.circuitcourt.CMS.models.CaseNameDTO;
import gov.circuitcourt.CMS.models.ChargesDTO;
import gov.circuitcourt.CMS.models.MinutesDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IBscrchrgRepository extends JpaRepository<Bscrchrg, Integer> {

    @Query(value = """
        SELECT new gov.circuitcourt.CMS.models.ChargesDTO(
            c.cycle,
            c.chargeCode,
            c.description,
            c.statute,
            c.chargeCount,
            c.chargeType,
            c.chargeClass,
            c.arraignDate,
            c.findingDate,
            c.findingConcl,
            c.findingManner,
            c.findingDiv,
            c.findingJudge
        )
        FROM Bscrchrg c
        WHERE c.caseno = :caseno
        """
    )
    Page<ChargesDTO> findChargesByCaseno(String caseno, Pageable pageable);

}
