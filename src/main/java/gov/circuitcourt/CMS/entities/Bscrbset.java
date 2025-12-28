package gov.circuitcourt.CMS.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "bscrbset", schema = "cms", indexes = {
        @Index(name = "CASENO", columnList = "CASENO")
})
public class Bscrbset {
    @Id
    @Column(name = "ID", nullable = false)
    private Integer id;

    @ColumnDefault("NULL")
    @Column(name = "CASENO", length = 12)
    private String caseno;

    @ColumnDefault("NULL")
    @Column(name = "DATE_SET")
    private LocalDate dateSet;

    @ColumnDefault("NULL")
    @Column(name = "SEQNO", length = 2)
    private String seqno;

    @ColumnDefault("NULL")
    @Column(name = "AMOUNT_SET", length = 7)
    private String amountSet;

    @ColumnDefault("NULL")
    @Column(name = "PCT_SET", length = 2)
    private String pctSet;

    @ColumnDefault("NULL")
    @Column(name = "TYPE_SET", length = 3)
    private String typeSet;

    @ColumnDefault("NULL")
    @Column(name = "DIVISION_SET", length = 2)
    private String divisionSet;

    @ColumnDefault("NULL")
    @Column(name = "TEAM_SET")
    private Character teamSet;

    @ColumnDefault("NULL")
    @Column(name = "JUDGE_SET", length = 5)
    private String judgeSet;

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
    @Column(name = "REMARKS", length = 55)
    private String remarks;

}