package gov.circuitcourt.CMS.services;

import gov.circuitcourt.CMS.entities.Bscrname;
import gov.circuitcourt.CMS.mappers.BscrnameMapper;
import gov.circuitcourt.CMS.models.SearchListDTO;
import gov.circuitcourt.CMS.repositories.IBscrnameRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class BscrnameService {

    private final IBscrnameRepository repository;
    private final BscrnameMapper mapper;

public Page<SearchListDTO> getAllNamesForListView(Pageable pageable) {

    Page<Bscrname> bscrnamePage= repository.findAll(pageable);

    return bscrnamePage.map(mapper::BscrnameToSearchListDTO);

    }

    public Page<SearchListDTO> getNamesSearchedFor(Pageable pageable, String last, String first, String middle, String caseno) {
        return repository.searchName(pageable, last, first, middle, caseno).map(mapper::BscrnameToSearchListDTO);
    }


}
