package gov.circuitcourt.CMS.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "bscrmotn", schema = "cms", indexes = {
        @Index(name = "CASENO", columnList = "CASENO")
})
public class Bscrmotn {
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
    @Column(name = "SEQNO", length = 2)
    private String seqno;

    @ColumnDefault("NULL")
    @Column(name = "DATE_FILED")
    private LocalDate dateFiled;

    @ColumnDefault("NULL")
    @Column(name = "MOTION_TYPE", length = 4)
    private String motionType;

    @ColumnDefault("NULL")
    @Column(name = "PARTY_FILING", length = 3)
    private String partyFiling;

    @ColumnDefault("NULL")
    @Column(name = "SUB_DATE")
    private LocalDate subDate;

    @ColumnDefault("NULL")
    @Column(name = "MOTION_DISP_DATE")
    private LocalDate motionDispDate;

    @ColumnDefault("NULL")
    @Column(name = "MOTION_DISP", length = 4)
    private String motionDisp;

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
    @Column(name = "TESTIMONY")
    private Character testimony;

    @ColumnDefault("NULL")
    @Column(name = "REPORTER_ID", length = 5)
    private String reporterId;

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
    @Column(name = "REMARKS", length = 180)
    private String remarks;

    @ColumnDefault("NULL")
    @Column(name = "SUB_DIVISION", length = 2)
    private String subDivision;

    @ColumnDefault("NULL")
    @Column(name = "SUB_TEAM")
    private Character subTeam;

    @ColumnDefault("NULL")
    @Column(name = "SUB_JUDGE", length = 5)
    private String subJudge;

    @ColumnDefault("NULL")
    @Column(name = "SUB_REPORTER_ID", length = 5)
    private String subReporterId;

}