package gov.circuitcourt.CMS.controllers;

import gov.circuitcourt.CMS.models.MinutesDTO;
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
import org.springframework.web.bind.annotation.*;


import java.util.List;

@Slf4j
@Controller
@RequestMapping("/api/v1")
public class BscrmntController {

    @Autowired
    BscrmntService bscrmntService;

    @GetMapping("/minutes/")
    @ResponseStatus(HttpStatus.OK)
    @Secured({"ADMIN", "USER"})
    public String ListMinutes(Model model,
                                      @RequestParam(defaultValue = "1") int page,
                                      @RequestParam(defaultValue = "10") int size,
                                      @RequestParam() String caseno,
                                      HttpSession session,
                                      HttpServletRequest httpServletRequest,
                                      HttpServletResponse httpServletResponse,
                                      Pageable pageable) {

        Pageable paging = PageRequest.of(page - 1, size);

        // Create cache key based on caseno and page size
        String cacheKey = "minutes_count_" + caseno + "_" + size;
        Long cachedCount = (Long) session.getAttribute(cacheKey);

        Page<MinutesDTO> minutes;

        if (cachedCount == null || page == 1) {
            // First page or no cached count - do full Page query with count
            minutes = bscrmntService.getMinutesByCaseNo(caseno, paging);
            session.setAttribute(cacheKey, minutes.getTotalElements());
        } else {
            // Subsequent pages - use Slice to avoid count query
            minutes = bscrmntService.getMinutesByCaseNoWithCachedCount(caseno, paging, cachedCount);
        }

        List<MinutesDTO> minutesList = minutes.getContent();

        model.addAttribute("caseno", caseno);
        model.addAttribute("minutesList", minutesList);
        model.addAttribute("currentPage", minutes.getNumber() + 1);
        model.addAttribute("totalItems", minutes.getTotalElements());
        model.addAttribute("totalPages", minutes.getTotalPages());
        model.addAttribute("pageSize", size);

        return "minuteslist";
    }
}
