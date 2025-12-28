package gov.circuitcourt.CMS.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "bscrdaty", schema = "cms", indexes = {
        @Index(name = "CASENO", columnList = "CASENO")
})
public class Bscrdaty {
    @Id
    @Column(name = "ID", nullable = false)
    private Integer id;

    @ColumnDefault("NULL")
    @Column(name = "CASENO", length = 12)
    private String caseno;

    @ColumnDefault("NULL")
    @Column(name = "CYCLE", length = 2)
    private String cycle;

    @ColumnDefault("NULL")
    @Column(name = "MINUTE_DATE")
    private LocalDate minuteDate;

    @ColumnDefault("NULL")
    @Column(name = "DEFT_ATTY_TYPE", length = 2)
    private String deftAttyType;

    @ColumnDefault("NULL")
    @Column(name = "DEFT_ATTY_BARCODE", length = 5)
    private String deftAttyBarcode;

    @ColumnDefault("NULL")
    @Column(name = "PROS_ATTY_TYPE", length = 2)
    private String prosAttyType;

    @ColumnDefault("NULL")
    @Column(name = "PROS_ATTY_BARCODE", length = 5)
    private String prosAttyBarcode;

    @ColumnDefault("NULL")
    @Column(name = "ADD_ACID", length = 8)
    private String addAcid;

    @ColumnDefault("NULL")
    @Column(name = "ADD_DATE")
    private LocalDate addDate;

    @ColumnDefault("NULL")
    @Column(name = "CHANGE_ACID", length = 8)
    private String changeAcid;

    @ColumnDefault("NULL")
    @Column(name = "CHANGE_DATE")
    private LocalDate changeDate;

}