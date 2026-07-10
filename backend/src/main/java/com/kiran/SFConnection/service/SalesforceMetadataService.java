package com.kiran.SFConnection.service;

import com.kiran.SFConnection.entity.MetadataComponent;
import com.kiran.SFConnection.repository.MetadataComponentRepository;
import com.sforce.soap.metadata.DescribeMetadataResult;
import com.sforce.soap.metadata.FileProperties;
import com.sforce.soap.metadata.ListMetadataQuery;
import com.sforce.soap.metadata.MetadataConnection;
import com.sforce.ws.ConnectionException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SalesforceMetadataService {

    private final SalesforceConnectionFactory connectionFactory;
    private final MetadataComponentRepository componentRepository;

    public DescribeMetadataResult describeMetadata(String orgName, String apiVersion) throws ConnectionException {

        MetadataConnection metadataConnection = connectionFactory.getMetadataConnection(orgName);
        return metadataConnection.describeMetadata(Double.parseDouble(apiVersion));
    }

    public FileProperties[] listComponents(String orgName, String metadataType, String apiVersion) throws ConnectionException {
        MetadataConnection connection = connectionFactory.getMetadataConnection(orgName);

        ListMetadataQuery query = new ListMetadataQuery();
        query.setType(metadataType);

        return connection.listMetadata(new ListMetadataQuery[]{query}, Double.parseDouble(apiVersion));
    }

    public Page<MetadataComponent> getComponents(String orgName, String metadataType, String apiVersion,
                                                 int page, int size) throws ConnectionException {
        Pageable pageable = PageRequest.of(page, size);
        Page<MetadataComponent> result = componentRepository.findByOrgNameAndMetadataType(orgName, metadataType, pageable);

        if (result.isEmpty() && page == 0) {
            syncComponents(orgName, metadataType, apiVersion);
            result = componentRepository.findByOrgNameAndMetadataType(orgName, metadataType, pageable);
        }

        return result;
    }

    @Transactional
    public void syncComponents(String orgName, String metadataType, String apiVersion) throws ConnectionException {
        MetadataConnection connection = connectionFactory.getMetadataConnection(orgName);

        ListMetadataQuery query = new ListMetadataQuery();
        query.setType(metadataType);
        FileProperties[] components = connection.listMetadata(new ListMetadataQuery[]{query}, Double.parseDouble(apiVersion));

        for (FileProperties fp : components) {
            MetadataComponent entity = componentRepository
                    .findByOrgNameAndMetadataTypeAndFullName(orgName, metadataType, fp.getFullName())
                    .orElseGet(MetadataComponent::new);

            entity.setOrgName(orgName);
            entity.setMetadataType(metadataType);
            entity.setFullName(fp.getFullName());
            entity.setLastModifiedDate(fp.getLastModifiedDate() != null
                    ? fp.getLastModifiedDate().getTime().toString() : null);
            entity.setLastModifiedByName(fp.getLastModifiedByName());

            componentRepository.save(entity);
        }
    }

}
