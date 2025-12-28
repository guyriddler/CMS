package gov.circuitcourt.CMS.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "bscrcycl", schema = "cms", indexes = {
        @Index(name = "CASENO", columnList = "CASENO")
})
public class Bscrcycl {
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
    @Column(name = "COURT_LEVEL")
    private Character courtLevel;

    @ColumnDefault("NULL")
    @Column(name = "REASON_INITIATED", length = 4)
    private String reasonInitiated;

    @ColumnDefault("NULL")
    @Column(name = "DATE_INITIATED")
    private LocalDate dateInitiated;

    @ColumnDefault("NULL")
    @Column(name = "CASE_TYPE")
    private Character caseType;

    @ColumnDefault("NULL")
    @Column(name = "DIV_ASSIGNED", length = 2)
    private String divAssigned;

    @ColumnDefault("NULL")
    @Column(name = "TEAM_ASSIGNED")
    private Character teamAssigned;

    @ColumnDefault("NULL")
    @Column(name = "CONSOL_W_CASE", length = 12)
    private String consolWCase;

    @ColumnDefault("NULL")
    @Column(name = "DATE_CONSOL")
    private LocalDate dateConsol;

    @ColumnDefault("NULL")
    @Column(name = "CONSOL_COUNT", length = 6)
    private String consolCount;

    @ColumnDefault("NULL")
    @Column(name = "COURT_COSTS", length = 9)
    private String courtCosts;

    @ColumnDefault("NULL")
    @Column(name = "COST_PAID_DATE")
    private LocalDate costPaidDate;

    @ColumnDefault("NULL")
    @Column(name = "COSTS_WAIVED")
    private Character costsWaived;

    @ColumnDefault("NULL")
    @Column(name = "VCCF_AMOUNT_ASD", length = 9)
    private String vccfAmountAsd;

    @ColumnDefault("NULL")
    @Column(name = "VCCF_AMOUNT_PAID", length = 9)
    private String vccfAmountPaid;

    @ColumnDefault("NULL")
    @Column(name = "VCCF_PAID")
    private Character vccfPaid;

    @ColumnDefault("NULL")
    @Column(name = "VCCF_DATE")
    private LocalDate vccfDate;

    @ColumnDefault("NULL")
    @Column(name = "CYCLE_CONCLUSION", length = 4)
    private String cycleConclusion;

    @ColumnDefault("NULL")
    @Column(name = "CYCLE_MANNER", length = 4)
    private String cycleManner;

    @ColumnDefault("NULL")
    @Column(name = "CYCLE_DISP_DATE")
    private LocalDate cycleDispDate;

    @ColumnDefault("NULL")
    @Column(name = "DISP_JUDGE", length = 5)
    private String dispJudge;

    @ColumnDefault("NULL")
    @Column(name = "DISP_DIV", length = 2)
    private String dispDiv;

    @ColumnDefault("NULL")
    @Column(name = "DISP_TEAM")
    private Character dispTeam;

    @ColumnDefault("NULL")
    @Column(name = "DEFT_CONT", length = 6)
    private String deftCont;

    @ColumnDefault("NULL")
    @Column(name = "PLTF_CONT", length = 6)
    private String pltfCont;

    @ColumnDefault("NULL")
    @Column(name = "COURT_CONT", length = 6)
    private String courtCont;

    @ColumnDefault("NULL")
    @Column(name = "OTHER_CONT", length = 6)
    private String otherCont;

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
    @Column(name = "PUB_DEF_LIEN_AMT", length = 9)
    private String pubDefLienAmt;

    @ColumnDefault("NULL")
    @Column(name = "ADD_ACID_MONIES", length = 8)
    private String addAcidMonies;

    @ColumnDefault("NULL")
    @Column(name = "ADD_DATE_MONIES")
    private LocalDate addDateMonies;

    @ColumnDefault("NULL")
    @Column(name = "CHANGE_ACID_MONIES", length = 8)
    private String changeAcidMonies;

    @ColumnDefault("NULL")
    @Column(name = "CHANGE_DATE_MONIES")
    private LocalDate changeDateMonies;

    @ColumnDefault("NULL")
    @Column(name = "OFFND_TYPE_AT_INIT", length = 6)
    private String offndTypeAtInit;

    @ColumnDefault("NULL")
    @Column(name = "OFFND_FOUND_AT_DSP")
    private Character offndFoundAtDsp;

    @ColumnDefault("NULL")
    @Column(name = "OFFND_FOUND_DATE")
    private LocalDate offndFoundDate;

    @ColumnDefault("NULL")
    @Column(name = "ADD_ACID_OFFND", length = 8)
    private String addAcidOffnd;

    @ColumnDefault("NULL")
    @Column(name = "ADD_DATE_OFFND")
    private LocalDate addDateOffnd;

    @ColumnDefault("NULL")
    @Column(name = "CHANGE_ACID_OFFND", length = 8)
    private String changeAcidOffnd;

    @ColumnDefault("NULL")
    @Column(name = "CHANGE_DATE_OFFND")
    private LocalDate changeDateOffnd;

    @ColumnDefault("NULL")
    @Column(name = "TAXED_COSTS", length = 9)
    private String taxedCosts;

    @ColumnDefault("NULL")
    @Column(name = "TAXED_RESTITUTION", length = 11)
    private String taxedRestitution;

    @ColumnDefault("NULL")
    @Column(name = "ADD_ACID_TAXED", length = 8)
    private String addAcidTaxed;

    @ColumnDefault("NULL")
    @Column(name = "ADD_DATE_TAXED")
    private LocalDate addDateTaxed;

    @ColumnDefault("NULL")
    @Column(name = "CHANGE_ACID_TAXED", length = 8)
    private String changeAcidTaxed;

    @ColumnDefault("NULL")
    @Column(name = "CHANGE_DATE_TAXED")
    private LocalDate changeDateTaxed;

    @ColumnDefault("NULL")
    @Column(name = "SCA_RPT_FILED_IND")
    private Character scaRptFiledInd;

    @ColumnDefault("NULL")
    @Column(name = "SCA_RPT_FILED_DATE")
    private LocalDate scaRptFiledDate;

    @ColumnDefault("NULL")
    @Column(name = "SCA_RPT_DISP_IND")
    private Character scaRptDispInd;

    @ColumnDefault("NULL")
    @Column(name = "SCA_RPT_DISP_DATE")
    private LocalDate scaRptDispDate;

    @ColumnDefault("NULL")
    @Column(name = "VCCF_OWC")
    private Character vccfOwc;

    @ColumnDefault("NULL")
    @Column(name = "SPINAL_INJ_OWC")
    private Character spinalInjOwc;

    @ColumnDefault("NULL")
    @Column(name = "SPINAL_INJ_AMT_ASD", length = 9)
    private String spinalInjAmtAsd;

    @ColumnDefault("NULL")
    @Column(name = "SPINAL_INJ_AMT_PD", length = 9)
    private String spinalInjAmtPd;

    @ColumnDefault("NULL")
    @Column(name = "SPINAL_INJ_PAID")
    private Character spinalInjPaid;

    @ColumnDefault("NULL")
    @Column(name = "SPINAL_INJ_DATE")
    private LocalDate spinalInjDate;

}