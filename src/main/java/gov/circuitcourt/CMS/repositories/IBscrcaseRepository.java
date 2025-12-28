package gov.circuitcourt.CMS.repositories;

import gov.circuitcourt.CMS.entities.Bscrcase;
import gov.circuitcourt.CMS.models.CaseNameDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface IBscrcaseRepository extends JpaRepository<Bscrcase, String> {

    @Query("""
            SELECT new gov.circuitcourt.CMS.models.CaseNameDTO(
            c.caseno,
            c.casevc,
            c.caseType,
            c.caseStatus,
            c.confidential,
            c.deftStatus,
            c.dateFiled,
            c.address,
            c.city,
            c.state,
            c.zipcode,
            c.ssn,
            c.offenseDate,
            n.nameLast,
            n.nameFirst,
            n.nameMiddle,
            n.nameIndicator,
            n.dob,
            n.race,
            n.sex,
            n.id
            )
            FROM Bscrcase c
            JOIN Bscrname n ON c.caseno = n.caseno
            WHERE n.id = ?1
""")
    CaseNameDTO findByNameId(Integer id);

}
