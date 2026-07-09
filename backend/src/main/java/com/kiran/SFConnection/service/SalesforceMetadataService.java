package com.kiran.SFConnection.service;

import com.sforce.soap.metadata.DescribeMetadataResult;
import com.sforce.soap.metadata.MetadataConnection;
import com.sforce.ws.ConnectionException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SalesforceMetadataService {

    private final SalesforceConnectionFactory connectionFactory;

    public DescribeMetadataResult describeMetadata(String orgName, String apiVersion) throws ConnectionException {

        MetadataConnection metadataConnection = connectionFactory.getMetadataConnection(orgName);
        return metadataConnection.describeMetadata(Double.parseDouble(apiVersion));
    }

}
