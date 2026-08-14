package com.harika.reroute.service;

import com.harika.reroute.model.Donation;
import com.harika.reroute.model.OrganizationMatch;
import com.harika.reroute.repository.GraphRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatchingService {

    private final GraphRepository graphRepository;

    public MatchingService(GraphRepository graphRepository) {
        this.graphRepository = graphRepository;
    }

    public List<OrganizationMatch> findMatches(String donationId) {
        return graphRepository.findMatchingOrganizations(donationId);
    }

    public List<Donation> getAllDonations() {
        return graphRepository.findAllDonations();
    }
}