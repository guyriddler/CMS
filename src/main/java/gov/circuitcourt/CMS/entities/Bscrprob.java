package gov.circuitcourt.CMS.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "bscrprob", schema = "cms", indexes = {
        @Index(name = "CASENO", columnList = "CASENO")
})
public class Bscrprob {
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
    @Column(name = "CHARGE_COUNT", length = 2)
    private String chargeCount;

    @ColumnDefault("NULL")
    @Column(name = "COUNT_SEQNO", length = 2)
    private String countSeqno;

    @ColumnDefault("NULL")
    @Column(name = "DATE_GRANTED")
    private LocalDate dateGranted;

    @ColumnDefault("NULL")
    @Column(name = "DIV_GRANT", length = 2)
    private String divGrant;

    @ColumnDefault("NULL")
    @Column(name = "JUDGE_GRANT", length = 5)
    private String judgeGrant;

    @ColumnDefault("NULL")
    @Column(name = "TEAM_GRANT")
    private Character teamGrant;

    @ColumnDefault("NULL")
    @Column(name = "PROBATION_CODE", length = 4)
    private String probationCode;

    @ColumnDefault("NULL")
    @Column(name = "CONDITION_1", length = 4)
    private String condition1;

    @ColumnDefault("NULL")
    @Column(name = "CONDITION_2", length = 4)
    private String condition2;

    @ColumnDefault("NULL")
    @Column(name = "CONDITION_3", length = 4)
    private String condition3;

    @ColumnDefault("NULL")
    @Column(name = "CONDITION_4", length = 4)
    private String condition4;

    @ColumnDefault("NULL")
    @Column(name = "CONDITION_5", length = 4)
    private String condition5;

    @ColumnDefault("NULL")
    @Column(name = "CONDITION_6", length = 4)
    private String condition6;

    @ColumnDefault("NULL")
    @Column(name = "CONDITION_7", length = 4)
    private String condition7;

    @ColumnDefault("NULL")
    @Column(name = "CONDITION_8", length = 4)
    private String condition8;

    @ColumnDefault("NULL")
    @Column(name = "CONDITION_9", length = 4)
    private String condition9;

    @ColumnDefault("NULL")
    @Column(name = "YEARS", length = 3)
    private String years;

    @ColumnDefault("NULL")
    @Column(name = "MONTHS", length = 2)
    private String months;

    @ColumnDefault("NULL")
    @Column(name = "DAYS", length = 3)
    private String days;

    @ColumnDefault("NULL")
    @Column(name = "TERMINATION_DATE")
    private LocalDate terminationDate;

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
    @Column(name = "REPORTER_ID", length = 5)
    private String reporterId;

    @ColumnDefault("NULL")
    @Column(name = "TAPE_CNTR_FROM", length = 4)
    private String tapeCntrFrom;

    @ColumnDefault("NULL")
    @Column(name = "TAPE_CNTR_TO", length = 4)
    private String tapeCntrTo;

    @ColumnDefault("NULL")
    @Column(name = "EXT_DATE_GRANTED")
    private LocalDate extDateGranted;

    @ColumnDefault("NULL")
    @Column(name = "EXT_DIV_GRANT", length = 2)
    private String extDivGrant;

    @ColumnDefault("NULL")
    @Column(name = "EXT_JUDGE_GRANT", length = 5)
    private String extJudgeGrant;

    @ColumnDefault("NULL")
    @Column(name = "EXT_YEARS", length = 3)
    private String extYears;

    @ColumnDefault("NULL")
    @Column(name = "EXT_MONTHS", length = 2)
    private String extMonths;

    @ColumnDefault("NULL")
    @Column(name = "EXT_DAYS", length = 3)
    private String extDays;

}