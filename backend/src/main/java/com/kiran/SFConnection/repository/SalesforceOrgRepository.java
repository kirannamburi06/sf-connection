package com.kiran.SFConnection.repository;

import com.kiran.SFConnection.entity.SalesforceOrg;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SalesforceOrgRepository extends JpaRepository<SalesforceOrg, Long> {

    Optional<SalesforceOrg> findByOrgName(String orgName);
    boolean existsByOrgName(String orgName);
}
