package gov.circuitcourt.CMS.repositories;

import gov.circuitcourt.CMS.entities.Bscrname;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface IBscrnameRepository extends JpaRepository<Bscrname, Integer> {

    Page<Bscrname> findAll(Pageable pageable);

    @Query("""
        SELECT b FROM Bscrname b
        WHERE (:lastName IS NULL OR LOWER(b.nameLast) LIKE LOWER(CONCAT(:lastName, '%')))
          AND (:firstName IS NULL OR LOWER(b.nameFirst) LIKE LOWER(CONCAT(:firstName, '%')))
          AND (:middleName IS NULL OR LOWER(b.nameMiddle) LIKE LOWER(CONCAT(:middleName, '%')))
          AND (:caseno IS NULL OR LOWER(b.caseno) LIKE LOWER(CONCAT(:caseno, '%')))
        """)
    Page<Bscrname> searchName(
            Pageable pageable,
            @Param("lastName") String lastName,
            @Param("firstName") String firstName,
            @Param("middleName") String middleName,
            @Param("caseno") String caseno
    );

}
