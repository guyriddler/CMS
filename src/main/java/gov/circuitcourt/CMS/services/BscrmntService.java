package gov.circuitcourt.CMS.services;


import gov.circuitcourt.CMS.mappers.BscrmntMapperImpl;
import gov.circuitcourt.CMS.models.MinutesDTO;
import gov.circuitcourt.CMS.repositories.IBscrmntRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BscrmntService {


    private final IBscrmntRepository iBscrmntRepository;

    public Page<MinutesDTO> getMinutesByCaseNo(String caseno, Pageable pageable) {

        return iBscrmntRepository.findMntsByCaseId(caseno, pageable);

    }

    // New method that uses Slice and creates Page with cached count
    public Page<MinutesDTO> getMinutesByCaseNoWithCachedCount(String caseno, Pageable pageable, long totalCount) {
        Slice<MinutesDTO> slice = iBscrmntRepository.findMntsByCaseIdSlice(caseno, pageable);
        return new PageImpl<>(slice.getContent(), pageable, totalCount);
    }

}
