package gov.circuitcourt.CMS.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "temptable", schema = "cms")
public class Temptable {
    @Id
    @Column(name = "CASENO", nullable = false, length = 12)
    private String caseno;

}