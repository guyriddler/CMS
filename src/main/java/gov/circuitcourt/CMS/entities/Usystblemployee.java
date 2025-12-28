package gov.circuitcourt.CMS.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

@Getter
@Setter
@Entity
@Table(name = "usystblemployees", schema = "cms")
public class Usystblemployee {
    @Id
    @Column(name = "lngEmpID", nullable = false)
    private Integer id;

    @ColumnDefault("NULL")
    @Column(name = "strEmpName", length = 8)
    private String strEmpName;

    @ColumnDefault("NULL")
    @Column(name = "strEmpPassword", length = 12)
    private String strEmpPassword;

    @ColumnDefault("NULL")
    @Column(name = "strAccess", length = 20)
    private String strAccess;

    @ColumnDefault("NULL")
    @Column(name = "ConfidentialCases")
    private Short confidentialCases;

    @ColumnDefault("NULL")
    @Column(name = "MakeChanges")
    private Short makeChanges;

    @ColumnDefault("NULL")
    @Column(name = "Valid")
    private Short valid;

}