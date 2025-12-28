package gov.circuitcourt.CMS.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "bscrname", schema = "cms", indexes = {
        @Index(name = "CASENO", columnList = "CASENO"),
        @Index(name = "NAME_FIRST", columnList = "NAME_FIRST"),
        @Index(name = "NAME_LAST", columnList = "NAME_LAST")
})
public class Bscrname {
    @Id
    @Column(name = "ID", nullable = false)
    private Integer id;

    @ColumnDefault("NULL")
    @Column(name = "CASENO", length = 12)
    private String caseno;

    @ColumnDefault("NULL")
    @Column(name = "CASEVC")
    private Character casevc;

    @ColumnDefault("NULL")
    @Column(name = "NAME_TYPE")
    private Character nameType;

    @ColumnDefault("NULL")
    @Column(name = "NAME_INDICATOR")
    private Character nameIndicator;

    @ColumnDefault("NULL")
    @Column(name = "NAME_SEQNO", length = 2)
    private String nameSeqno;

    @ColumnDefault("NULL")
    @Column(name = "CASE_TYPE")
    private Character caseType;

    @ColumnDefault("NULL")
    @Column(name = "CASE_STATUS", length = 4)
    private String caseStatus;

    @ColumnDefault("NULL")
    @Column(name = "DEFT_STATUS", length = 4)
    private String deftStatus;

    @ColumnDefault("NULL")
    @Column(name = "CONFIDENTIAL")
    private Character confidential;

    @ColumnDefault("NULL")
    @Column(name = "NAME_LAST", length = 20)
    private String nameLast;

    @ColumnDefault("NULL")
    @Column(name = "NAME_FIRST", length = 20)
    private String nameFirst;

    @ColumnDefault("NULL")
    @Column(name = "NAME_MIDDLE", length = 15)
    private String nameMiddle;

    @ColumnDefault("NULL")
    @Column(name = "DOB")
    private LocalDate dob;

    @ColumnDefault("NULL")
    @Column(name = "RACE")
    private Character race;

    @ColumnDefault("NULL")
    @Column(name = "SEX")
    private Character sex;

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