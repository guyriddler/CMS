package gov.circuitcourt.CMS.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "bscrcase", schema = "cms")
public class Bscrcase {
    @Id
    @Column(name = "CASENO", nullable = false, length = 12)
    private String caseno;

    @ColumnDefault("NULL")
    @Column(name = "CASEVC")
    private Character casevc;

    @ColumnDefault("NULL")
    @Column(name = "CASE_TYPE")
    private Character caseType;

    @ColumnDefault("NULL")
    @Column(name = "CASE_STATUS", length = 4)
    private String caseStatus;

    @ColumnDefault("NULL")
    @Column(name = "CONFIDENTIAL")
    private Character confidential;

    @ColumnDefault("NULL")
    @Column(name = "CONF_DATE")
    private LocalDate confDate;

    @ColumnDefault("NULL")
    @Column(name = "WARRANT_STATUS")
    private Character warrantStatus;

    @ColumnDefault("NULL")
    @Column(name = "WARRANT_REFNO", length = 9)
    private String warrantRefno;

    @ColumnDefault("NULL")
    @Column(name = "CASE_CATEGORY", length = 2)
    private String caseCategory;

    @ColumnDefault("NULL")
    @Column(name = "CO_DEF_SEVER_FLAG")
    private Character coDefSeverFlag;

    @ColumnDefault("NULL")
    @Column(name = "CURRENT_CYCLE", length = 2)
    private String currentCycle;

    @ColumnDefault("NULL")
    @Column(name = "PLNTF_RESP", length = 4)
    private String plntfResp;

    @ColumnDefault("NULL")
    @Column(name = "PROS_CASENO", length = 8)
    private String prosCaseno;

    @ColumnDefault("NULL")
    @Column(name = "ORIG_CASENO", length = 12)
    private String origCaseno;

    @ColumnDefault("NULL")
    @Column(name = "ORIGIN", length = 2)
    private String origin;

    @ColumnDefault("NULL")
    @Column(name = "GRAND_JURY")
    private Character grandJury;

    @ColumnDefault("NULL")
    @Column(name = "EARLIEST_ARRAIGN")
    private LocalDate earliestArraign;

    @ColumnDefault("NULL")
    @Column(name = "DATE_FILED")
    private LocalDate dateFiled;

    @ColumnDefault("NULL")
    @Column(name = "DIV_FILED", length = 2)
    private String divFiled;

    @ColumnDefault("NULL")
    @Column(name = "TEAM_FILED")
    private Character teamFiled;

    @ColumnDefault("NULL")
    @Column(name = "INIT_DOCU_ISS", length = 4)
    private String initDocuIss;

    @ColumnDefault("NULL")
    @Column(name = "PCR_JUDGE", length = 5)
    private String pcrJudge;

    @ColumnDefault("NULL")
    @Column(name = "POLICE_ARR", length = 9)
    private String policeArr;

    @ColumnDefault("NULL")
    @Column(name = "POLICE_OCA", length = 9)
    private String policeOca;

    @ColumnDefault("NULL")
    @Column(name = "POLICE_OCN", length = 8)
    private String policeOcn;

    @ColumnDefault("NULL")
    @Column(name = "POLICE_ORI", length = 9)
    private String policeOri;

    @ColumnDefault("NULL")
    @Column(name = "POLICE_TNO", length = 10)
    private String policeTno;

    @ColumnDefault("NULL")
    @Column(name = "UTT", length = 9)
    private String utt;

    @ColumnDefault("NULL")
    @Column(name = "DEFT_STATUS", length = 4)
    private String deftStatus;

    @ColumnDefault("NULL")
    @Column(name = "ADDRESS", length = 25)
    private String address;

    @ColumnDefault("NULL")
    @Column(name = "CITY", length = 15)
    private String city;

    @ColumnDefault("NULL")
    @Column(name = "STATE", length = 2)
    private String state;

    @ColumnDefault("NULL")
    @Column(name = "ZIPCODE", length = 9)
    private String zipcode;

    @ColumnDefault("NULL")
    @Column(name = "AGE_AT_FILING", length = 2)
    private String ageAtFiling;

    @ColumnDefault("NULL")
    @Column(name = "EYES", length = 3)
    private String eyes;

    @ColumnDefault("NULL")
    @Column(name = "HAIR", length = 3)
    private String hair;

    @ColumnDefault("NULL")
    @Column(name = "HEIGHT", length = 3)
    private String height;

    @ColumnDefault("NULL")
    @Column(name = "WEIGHT", length = 3)
    private String weight;

    @ColumnDefault("NULL")
    @Column(name = "AFIS", length = 9)
    private String afis;

    @ColumnDefault("NULL")
    @Column(name = "CID", length = 9)
    private String cid;

    @ColumnDefault("NULL")
    @Column(name = "LID", length = 9)
    private String lid;

    @ColumnDefault("NULL")
    @Column(name = "OLN", length = 18)
    private String oln;

    @ColumnDefault("NULL")
    @Column(name = "OLS", length = 2)
    private String ols;

    @ColumnDefault("NULL")
    @Column(name = "SSN", length = 9)
    private String ssn;

    @ColumnDefault("NULL")
    @Column(name = "ORION_STATUS", length = 4)
    private String orionStatus;

    @ColumnDefault("NULL")
    @Column(name = "ORION_STATUS_DATE")
    private LocalDate orionStatusDate;

    @ColumnDefault("NULL")
    @Column(name = "ORION_LOCATION", length = 6)
    private String orionLocation;

    @ColumnDefault("NULL")
    @Column(name = "ENTER_TRAN", length = 8)
    private String enterTran;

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
    @Column(name = "OFFENSE_DATE")
    private LocalDate offenseDate;

    @ColumnDefault("NULL")
    @Column(name = "OFFENSE_LOC", length = 40)
    private String offenseLoc;

    @ColumnDefault("NULL")
    @Column(name = "OFFENSE_TIME", length = 8)
    private String offenseTime;

    @ColumnDefault("NULL")
    @Column(name = "PROS_CASENO_TYPE")
    private Character prosCasenoType;

    @ColumnDefault("NULL")
    @Column(name = "TRY_BY_MIN_DATE")
    private LocalDate tryByMinDate;

    @ColumnDefault("NULL")
    @Column(name = "TRY_BY_DATE")
    private LocalDate tryByDate;

    @ColumnDefault("NULL")
    @Column(name = "INDICTMENT_DATE")
    private LocalDate indictmentDate;

    @ColumnDefault("NULL")
    @Column(name = "INDICTMENT_DIV", length = 2)
    private String indictmentDiv;

    @ColumnDefault("NULL")
    @Column(name = "INDICTMENT_TEAM")
    private Character indictmentTeam;

    @ColumnDefault("NULL")
    @Column(name = "INDICTMENT_JUDGE", length = 5)
    private String indictmentJudge;

    @ColumnDefault("NULL")
    @Column(name = "ADD_ACID_INDICT", length = 8)
    private String addAcidIndict;

    @ColumnDefault("NULL")
    @Column(name = "ADD_DATE_INDICT")
    private LocalDate addDateIndict;

    @ColumnDefault("NULL")
    @Column(name = "CHANGE_ACID_INDICT", length = 8)
    private String changeAcidIndict;

    @ColumnDefault("NULL")
    @Column(name = "CHANGE_DATE_INDICT")
    private LocalDate changeDateIndict;

    @ColumnDefault("NULL")
    @Column(name = "ADD_OCN_ACID", length = 8)
    private String addOcnAcid;

    @ColumnDefault("NULL")
    @Column(name = "CHANGE_OCN_ACID", length = 8)
    private String changeOcnAcid;

    @ColumnDefault("NULL")
    @Column(name = "ADD_OCN_DATE")
    private LocalDate addOcnDate;

    @ColumnDefault("NULL")
    @Column(name = "CHANGE_OCN_DATE")
    private LocalDate changeOcnDate;

    @ColumnDefault("NULL")
    @Column(name = "EXPUNGE_FLAG")
    private Character expungeFlag;

}