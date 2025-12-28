package gov.circuitcourt.CMS.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "bscrchrg", schema = "cms", indexes = {
        @Index(name = "CASENO", columnList = "CASENO")
})
public class Bscrchrg {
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
    @Column(name = "PREV_CYCLE", length = 2)
    private String prevCycle;

    @ColumnDefault("NULL")
    @Column(name = "PREV_CHG_COUNT", length = 2)
    private String prevChgCount;

    @ColumnDefault("NULL")
    @Column(name = "CHARGE_COUNT", length = 2)
    private String chargeCount;

    @ColumnDefault("NULL")
    @Column(name = "COUNT_SEQNO", length = 2)
    private String countSeqno;

    @ColumnDefault("NULL")
    @Column(name = "ALT_COUNT", length = 2)
    private String altCount;

    @ColumnDefault("NULL")
    @Column(name = "AMENDED_IND")
    private Character amendedInd;

    @ColumnDefault("NULL")
    @Column(name = "DATE_FILED_AMENDED")
    private LocalDate dateFiledAmended;

    @ColumnDefault("NULL")
    @Column(name = "CHARGE_CODE", length = 8)
    private String chargeCode;

    @ColumnDefault("NULL")
    @Column(name = "DESCRIPTION", length = 24)
    private String description;

    @ColumnDefault("NULL")
    @Column(name = "EXTENSION", length = 24)
    private String extension;

    @ColumnDefault("NULL")
    @Column(name = "STATUTE", length = 12)
    private String statute;

    @ColumnDefault("NULL")
    @Column(name = "CHARGE_TYPE")
    private Character chargeType;

    @ColumnDefault("NULL")
    @Column(name = "CHARGE_CLASS")
    private Character chargeClass;

    @ColumnDefault("NULL")
    @Column(name = "UTT", length = 9)
    private String utt;

    @ColumnDefault("NULL")
    @Column(name = "OCN", length = 8)
    private String ocn;

    @ColumnDefault("NULL")
    @Column(name = "ARRAIGN_DATE")
    private LocalDate arraignDate;

    @ColumnDefault("NULL")
    @Column(name = "FINDING_DATE")
    private LocalDate findingDate;

    @ColumnDefault("NULL")
    @Column(name = "FINDING_CONCL", length = 4)
    private String findingConcl;

    @ColumnDefault("NULL")
    @Column(name = "FINDING_MANNER", length = 4)
    private String findingManner;

    @ColumnDefault("NULL")
    @Column(name = "FINDING_DIV", length = 2)
    private String findingDiv;

    @ColumnDefault("NULL")
    @Column(name = "FINDING_TEAM")
    private Character findingTeam;

    @ColumnDefault("NULL")
    @Column(name = "FINDING_JUDGE", length = 5)
    private String findingJudge;

    @ColumnDefault("NULL")
    @Column(name = "PSI_ORDER")
    private Character psiOrder;

    @ColumnDefault("NULL")
    @Column(name = "REPORTER_ID", length = 5)
    private String reporterId;

    @ColumnDefault("NULL")
    @Column(name = "TRIAL_DAYS", length = 3)
    private String trialDays;

    @ColumnDefault("NULL")
    @Column(name = "TRIAL_START")
    private LocalDate trialStart;

    @ColumnDefault("NULL")
    @Column(name = "TRIAL_END")
    private LocalDate trialEnd;

    @ColumnDefault("NULL")
    @Column(name = "POINT_FLAG")
    private Character pointFlag;

    @ColumnDefault("NULL")
    @Column(name = "DOR_PRINTED_FLAG")
    private Character dorPrintedFlag;

    @ColumnDefault("NULL")
    @Column(name = "ADD_ACID_CHRG", length = 8)
    private String addAcidChrg;

    @ColumnDefault("NULL")
    @Column(name = "ADD_DATE_CHRG")
    private LocalDate addDateChrg;

    @ColumnDefault("NULL")
    @Column(name = "CHANGE_ACID_CHRG", length = 8)
    private String changeAcidChrg;

    @ColumnDefault("NULL")
    @Column(name = "CHANGE_DATE_CHRG")
    private LocalDate changeDateChrg;

    @ColumnDefault("NULL")
    @Column(name = "ADD_ACID_FIND", length = 8)
    private String addAcidFind;

    @ColumnDefault("NULL")
    @Column(name = "ADD_DATE_FIND")
    private LocalDate addDateFind;

    @ColumnDefault("NULL")
    @Column(name = "CHANGE_ACID_FIND", length = 8)
    private String changeAcidFind;

    @ColumnDefault("NULL")
    @Column(name = "CHANGE_DATE_FIND")
    private LocalDate changeDateFind;

    @ColumnDefault("NULL")
    @Column(name = "TAPE_CNTR_FROM", length = 4)
    private String tapeCntrFrom;

    @ColumnDefault("NULL")
    @Column(name = "TAPE_CNTR_TO", length = 4)
    private String tapeCntrTo;

    @ColumnDefault("NULL")
    @Column(name = "DEFT_CONF_AT_FIND")
    private Character deftConfAtFind;

    @ColumnDefault("NULL")
    @Column(name = "FINDING_IS_CNFD")
    private Character findingIsCnfd;

}