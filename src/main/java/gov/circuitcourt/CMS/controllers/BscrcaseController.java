package gov.circuitcourt.CMS.controllers;

import gov.circuitcourt.CMS.models.CaseNameDTO;
import gov.circuitcourt.CMS.services.BscrcaseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@Controller
@RequestMapping("/api/v1")
public class BscrcaseController {

    @Autowired
    BscrcaseService bscrcaseService;

    @GetMapping("/cases/{id}")
    @ResponseStatus(HttpStatus.OK)
    @Secured({"ADMIN", "USER"})
    public  String OpenCase(Model model, @PathVariable Integer id) {

        CaseNameDTO casefile = bscrcaseService.getNameID(id);

        Character caseType = casefile.caseType();
        String labelValue = switch (caseType) {
            case 'T' -> "STATE TRAFFIC";
            case 'C' -> "CITY APPEAL";
            case 'M' -> "MISDEMEANOR CASE";
            case 'F' -> "FELONY";
            case 'P' -> "POST CONVICTION REME.";
            default ->
                // Optional: handle cases where CASE_TYPE doesn't match any condition
                    "UNKNOWN TYPE";
        };
        System.out.println(caseType);
        model.addAttribute("casefile", casefile);
        model.addAttribute("caseTypeValue", labelValue);
        System.out.println("casefile = " + casefile);

    return "case_information";

    }
}
