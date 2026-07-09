package com.kiran.SFConnection.service;

import com.kiran.SFConnection.dto.OrgResponseDTO;
import com.kiran.SFConnection.entity.SalesforceOrg;
import com.kiran.SFConnection.mapper.OrgMapper;
import com.kiran.SFConnection.repository.SalesforceOrgRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SalesforceOrgService {

    private final SalesforceOrgRepository orgRepository;
    private final OrgMapper orgMapper;

    public List<OrgResponseDTO> getAllOrgs() {

        return orgRepository.findAll().stream()
                .map(orgMapper::toDTO)
                .toList();

    }
}
