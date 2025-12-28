package gov.circuitcourt.CMS.services;

import gov.circuitcourt.CMS.models.CaseNameDTO;
import gov.circuitcourt.CMS.models.ChargesDTO;
import gov.circuitcourt.CMS.repositories.IBscrcaseRepository;
import gov.circuitcourt.CMS.repositories.IBscrchrgRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BscrchrgService {

    @Autowired
    IBscrchrgRepository iBscrchrgRepository;

    public Page<ChargesDTO> getCharges(String caseno, Pageable pageable) {

        return iBscrchrgRepository.findChargesByCaseno(caseno, pageable);

    }

}
