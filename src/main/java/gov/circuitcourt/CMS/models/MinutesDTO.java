package gov.circuitcourt.CMS.models;

import java.time.LocalDate;

public record MinutesDTO (
String cycle,
LocalDate date,
String dateSeq,
String lineNumber,
String source,
String sourceSeq,
String text,
String addAcid,
LocalDate addDate,
Integer id,
String caseno
){}

