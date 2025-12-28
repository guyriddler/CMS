package gov.circuitcourt.CMS.mappers;

import gov.circuitcourt.CMS.entities.Bscrmnt;
import gov.circuitcourt.CMS.models.MinutesDTO;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface BscrmntMapper {

    Bscrmnt MinutesDTOToBscrmnt(MinutesDTO minutesDTO);

    MinutesDTO BscrmntToMinutesDTO(Bscrmnt bscrmnt);

}
