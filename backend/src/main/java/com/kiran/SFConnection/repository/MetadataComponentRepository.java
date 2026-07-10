package com.kiran.SFConnection.repository;

import com.kiran.SFConnection.entity.MetadataComponent;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MetadataComponentRepository extends JpaRepository<MetadataComponent, Long> {
    Page<MetadataComponent> findByOrgNameAndMetadataType(String orgName, String metadataType, Pageable pageable);
    void deleteByOrgNameAndMetadataType(String orgName, String metadataType);
    Optional<MetadataComponent> findByOrgNameAndMetadataTypeAndFullName(String orgName, String metadataType, String fullName);
}
