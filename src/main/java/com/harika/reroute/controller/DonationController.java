package com.harika.reroute.controller;

import com.harika.reroute.model.Donation;
import com.harika.reroute.service.MatchingService;
import org.springframework.stereotype.Controller;
import com.harika.reroute.model.OrganizationMatch;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class DonationController {

    private final MatchingService matchingService;

    public DonationController(MatchingService matchingService) {
        this.matchingService = matchingService;
    }
    @GetMapping("/")
    public String home() {
        return "index";
    }
    @GetMapping("/matches/{donationId}")
    public String showMatches(
            @PathVariable String donationId,
            Model model
    ) {

        List<OrganizationMatch> matches =
                matchingService.findMatches(donationId);

        model.addAttribute("matches", matches);

        return "matches";
    }
    @GetMapping("/donations")
    public String showDonations(Model model) {

        List<Donation> donations =
                matchingService.getAllDonations();

        model.addAttribute("donations", donations);

        return "donations";
    }
}
