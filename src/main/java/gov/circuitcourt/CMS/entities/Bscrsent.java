package gov.circuitcourt.CMS.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "bscrsent", schema = "cms", indexes = {
        @Index(name = "CASENO", columnList = "CASENO")
})
public class Bscrsent {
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
    @Column(name = "RESENT_SEQNO", length = 2)
    private String resentSeqno;

    @ColumnDefault("NULL")
    @Column(name = "DATE_SENTENCED")
    private LocalDate dateSentenced;

    @ColumnDefault("NULL")
    @Column(name = "DIVISION", length = 2)
    private String division;

    @ColumnDefault("NULL")
    @Column(name = "TEAM")
    private Character team;

    @ColumnDefault("NULL")
    @Column(name = "JUDGE", length = 5)
    private String judge;

    @ColumnDefault("NULL")
    @Column(name = "FINE", length = 11)
    private String fine;

    @ColumnDefault("NULL")
    @Column(name = "FINE_STATUS")
    private Character fineStatus;

    @ColumnDefault("NULL")
    @Column(name = "FINE_PAID_DATE")
    private LocalDate finePaidDate;

    @ColumnDefault("NULL")
    @Column(name = "RESTITUTION", length = 11)
    private String restitution;

    @ColumnDefault("NULL")
    @Column(name = "RESTITUTION_STATUS")
    private Character restitutionStatus;

    @ColumnDefault("NULL")
    @Column(name = "RESTITUTION_P_DATE")
    private LocalDate restitutionPDate;

    @ColumnDefault("NULL")
    @Column(name = "JAIL_TYPE", length = 4)
    private String jailType;

    @ColumnDefault("NULL")
    @Column(name = "JAIL_YEARS", length = 6)
    private String jailYears;

    @ColumnDefault("NULL")
    @Column(name = "JAIL_MONTHS", length = 6)
    private String jailMonths;

    @ColumnDefault("NULL")
    @Column(name = "JAIL_DAYS", length = 6)
    private String jailDays;

    @ColumnDefault("NULL")
    @Column(name = "TYPE_SENT", length = 4)
    private String typeSent;

    @ColumnDefault("NULL")
    @Column(name = "SHOCK_INCARC")
    private Character shockIncarc;

    @ColumnDefault("NULL")
    @Column(name = "OFFENDER_CODE", length = 3)
    private String offenderCode;

    @ColumnDefault("NULL")
    @Column(name = "CONSEQ_CONCUR1", length = 2)
    private String conseqConcur1;

    @ColumnDefault("NULL")
    @Column(name = "CASE_CONCUR1", length = 12)
    private String caseConcur1;

    @ColumnDefault("NULL")
    @Column(name = "CHG_COUNT_CONCUR1", length = 2)
    private String chgCountConcur1;

    @ColumnDefault("NULL")
    @Column(name = "CASE_CONCUR2", length = 15)
    private String caseConcur2;

    @ColumnDefault("NULL")
    @Column(name = "CHG_COUNT_CONCUR2", length = 2)
    private String chgCountConcur2;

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
    @Column(name = "OFFENDER_CODE2", length = 3)
    private String offenderCode2;

    @ColumnDefault("NULL")
    @Column(name = "OFFENDER_CODE3", length = 3)
    private String offenderCode3;

    @ColumnDefault("NULL")
    @Column(name = "OFFENDER_CODE4", length = 3)
    private String offenderCode4;

    @ColumnDefault("NULL")
    @Column(name = "OFFENDER_CODE5", length = 3)
    private String offenderCode5;

    @ColumnDefault("NULL")
    @Column(name = "CONSEQ_CONCUR2", length = 2)
    private String conseqConcur2;

    @ColumnDefault("NULL")
    @Column(name = "TAPE_CNTR_TO", length = 4)
    private String tapeCntrTo;

    @ColumnDefault("NULL")
    @Column(name = "TAPE_CNTR_FROM", length = 4)
    private String tapeCntrFrom;

}