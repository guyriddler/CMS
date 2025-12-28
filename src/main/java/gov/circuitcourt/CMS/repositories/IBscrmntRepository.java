package gov.circuitcourt.CMS.repositories;

import gov.circuitcourt.CMS.entities.Bscrmnt;
import gov.circuitcourt.CMS.models.MinutesDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface IBscrmntRepository extends JpaRepository<Bscrmnt, Integer> {

    @Query(value = """
        SELECT new gov.circuitcourt.CMS.models.MinutesDTO(
            m.cycle,
            m.date,
            m.dateSeq,
            m.lineNumber,
            m.source,
            m.sourceSeq,
            m.text,
            m.addAcid,
            m.addDate,
            m.id,
            m.caseno
        )
        FROM Bscrmnt m
        WHERE m.caseno = :caseno
        ORDER BY  m.cycle, m.date, m.dateSeq, m.lineNumber, m.source, m.id
        """
    )
    Page<MinutesDTO> findMntsByCaseId(String caseno, Pageable pageable);

    // New method that returns Slice (no count query)
    @Query(value = """
        SELECT new gov.circuitcourt.CMS.models.MinutesDTO(
            m.cycle,
            m.date,
            m.dateSeq,
            m.lineNumber,
            m.source,
            m.sourceSeq,
            m.text,
            m.addAcid,
            m.addDate,
            m.id,
            m.caseno
        )
        FROM Bscrmnt m
        WHERE m.caseno = :caseno
        ORDER BY  m.cycle, m.date, m.dateSeq, m.lineNumber, m.source, m.id
        """
    )
    Slice<MinutesDTO> findMntsByCaseIdSlice(String caseno, Pageable pageable);

}
