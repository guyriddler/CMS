package gov.circuitcourt.CMS.controllers;


import gov.circuitcourt.CMS.models.ChargesDTO;
import gov.circuitcourt.CMS.models.MinutesDTO;
import gov.circuitcourt.CMS.services.BscrchrgService;
import gov.circuitcourt.CMS.services.BscrmntService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.annotation.Secured;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.List;

@Slf4j
@Controller
@RequestMapping("/api/v1")
public class BscrchrgController {

    @Autowired
    BscrchrgService bscrchrgService;

    @GetMapping("/charges/")
    @ResponseStatus(HttpStatus.OK)
    @Secured({"ADMIN", "USER"})
    public String ListCharges(Model model,
                              @RequestParam(defaultValue = "1") int page,
                              @RequestParam(defaultValue = "8") int size,
                              @RequestParam() String caseno,
                              HttpSession session,
                              HttpServletRequest httpServletRequest,
                              HttpServletResponse httpServletResponse,
                              Pageable pageable){

        Pageable paging = PageRequest.of(page - 1, size);

        Page<ChargesDTO> charges;

        charges = bscrchrgService.getCharges(caseno, paging);

        List<ChargesDTO> chargesList = charges.getContent();

        model.addAttribute("caseno", caseno);
        model.addAttribute("chargesList", chargesList);
        model.addAttribute("currentPage", charges.getNumber() + 1);
        model.addAttribute("totalItems", charges.getTotalElements());
        model.addAttribute("totalPages", charges.getTotalPages());
        model.addAttribute("pageSize", size);

        return "chargeslist";

    }

}
