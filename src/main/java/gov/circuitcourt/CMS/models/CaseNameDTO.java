package gov.circuitcourt.CMS.models;

import java.time.LocalDate;

public record CaseNameDTO (String caseno,
                           Character casevc,
                           Character caseType,
                           String caseStatus,
                           Character confidential,
                           String deftStatus,
                           LocalDate dateFiled,
                           String address,
                           String city,
                           String state,
                           String zipcode,
                           String ssn,
                           LocalDate offenseDate,
                           String nameLast,
                           String nameFirst,
                           String nameMiddle,
                           Character nameIndicator,
                           LocalDate dob,
                           Character race,
                           Character sex,
                           Integer id
                           ){}
