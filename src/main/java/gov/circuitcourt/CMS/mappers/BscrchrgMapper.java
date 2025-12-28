package gov.circuitcourt.CMS.mappers;

import gov.circuitcourt.CMS.entities.Bscrchrg;
import gov.circuitcourt.CMS.entities.Bscrname;
import gov.circuitcourt.CMS.models.ChargesDTO;
import gov.circuitcourt.CMS.models.SearchListDTO;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface BscrchrgMapper {

    Bscrchrg ChargesDTOToBscrchrg(ChargesDTO chargesDTO);
    ChargesDTO BscrchrgToChargesDTO(Bscrchrg bscrchrg);

}
