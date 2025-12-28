package gov.circuitcourt.CMS.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "bscrcaty", schema = "cms", indexes = {
        @Index(name = "CASENO", columnList = "CASENO")
})
public class Bscrcaty {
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
    @Column(name = "PLTF_DEFT_IND")
    private Character pltfDeftInd;

    @ColumnDefault("NULL")
    @Column(name = "SEQNO", length = 2)
    private String seqno;

    @ColumnDefault("NULL")
    @Column(name = "ATTY_TYPE", length = 2)
    private String attyType;

    @ColumnDefault("NULL")
    @Column(name = "BARCODE", length = 5)
    private String barcode;

    @ColumnDefault("NULL")
    @Column(name = "ENTER_DATE")
    private LocalDate enterDate;

    @ColumnDefault("NULL")
    @Column(name = "WITHDRAW_DATE")
    private LocalDate withdrawDate;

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

    @ColumnDefault("NULL")
    @Column(name = "APPOINTED_IND")
    private Character appointedInd;

    @ColumnDefault("NULL")
    @Column(name = "CO_COUNSEL_IND")
    private Character coCounselInd;

}