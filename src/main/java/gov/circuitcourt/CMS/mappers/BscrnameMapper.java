package gov.circuitcourt.CMS.mappers;

import gov.circuitcourt.CMS.entities.Bscrname;
import gov.circuitcourt.CMS.models.SearchListDTO;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface BscrnameMapper {

        Bscrname SearchListDTOToBscrname(SearchListDTO searchListDTO);

        SearchListDTO BscrnameToSearchListDTO(Bscrname bscrname);

}
