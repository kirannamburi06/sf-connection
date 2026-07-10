package com.kiran.SFConnection.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "metadata_component",
        uniqueConstraints = @UniqueConstraint(columnNames = {"org_name", "metadata_type", "full_name"}))
@Getter
@Setter
@NoArgsConstructor
public class MetadataComponent {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    private String orgName;
    private String metadataType;
    private String fullName;
    private String lastModifiedDate;
    private String lastModifiedByName;
}
