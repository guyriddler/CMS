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
@Table(name = "tbljdglist", schema = "cms")
public class Tbljdglist {
    @Id
    @Column(name = "ID", nullable = false)
    private Integer id;

    @ColumnDefault("NULL")
    @Column(name = "BAR_NUMBER", length = 15)
    private String barNumber;

    @ColumnDefault("NULL")
    @Column(name = "JUDGE", length = 50)
    private String judge;

}