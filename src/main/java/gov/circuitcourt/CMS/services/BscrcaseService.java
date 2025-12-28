package gov.circuitcourt.CMS.services;

import gov.circuitcourt.CMS.models.CaseNameDTO;
import gov.circuitcourt.CMS.repositories.IBscrcaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BscrcaseService {

    @Autowired
    IBscrcaseRepository iBscrcaseRepository;

    public CaseNameDTO getNameID(Integer id){

        return iBscrcaseRepository.findByNameId(id);

    }

}
