package gov.circuitcourt.CMS.controllers;

import gov.circuitcourt.CMS.entities.Bscrname;
import gov.circuitcourt.CMS.exceptions.NotFoundException;
import gov.circuitcourt.CMS.mappers.BscrnameMapperImpl;
import gov.circuitcourt.CMS.models.SearchListDTO;
import gov.circuitcourt.CMS.repositories.IBscrnameRepository;
import gov.circuitcourt.CMS.services.BscrnameService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.annotation.Secured;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@Controller
@RequestMapping("/api/v1")
public class BscrnameController {

    @Autowired
    private BscrnameService service;

    @Autowired
    private BscrnameMapperImpl mapper;

    @GetMapping("/names/list")
    @ResponseStatus(HttpStatus.OK)
    @Secured({"ADMIN", "USER"})
    public String ListNames (Model model, @RequestParam(defaultValue = "1") int page,
                                          @RequestParam(defaultValue = "10") int size,
                                          @RequestParam(required = false) String last,
                                          @RequestParam(required = false) String first,
                                          @RequestParam(required = false) String middle,
                                          @RequestParam(required = false) String caseno,
                                          HttpServletRequest httpServletRequest,
                                          HttpServletResponse httpServletResponse, Pageable pageable) {
try {
    Pageable paging = PageRequest.of(page - 1, size);

    // Page<SearchListDTO> names = service.getAllNamesForListView(paging);
    Page<SearchListDTO> names = service.getNamesSearchedFor(paging, last, first, middle, caseno);

    List<SearchListDTO> namesList = names.getContent();

    model.addAttribute("names", namesList);
    model.addAttribute("last", last);
    model.addAttribute("first", first);
    model.addAttribute("middle", middle);
    model.addAttribute("currentPage", names.getNumber() + 1);
    model.addAttribute("totalItems", names.getTotalElements());
    model.addAttribute("totalPages", names.getTotalPages());
    model.addAttribute("pageSize", size);

    if (names.isEmpty()) {
        throw new NotFoundException("Could not find any name matching = " + first + " " + middle + " " + last);
    }

} catch (Exception e) {
    model.addAttribute("message", e.getMessage());
    model.addAttribute("flashKind", "warning");
    log.error(e.getMessage(), e);
}

        return "nameslist";

}


@GetMapping("search")
@ResponseStatus(HttpStatus.OK)
@Secured({"ADMIN", "USER"})
    public String search () {
        return "search_form";
}

}
