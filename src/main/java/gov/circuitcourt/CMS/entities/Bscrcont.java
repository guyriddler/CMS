package gov.circuitcourt.CMS.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "bscrcont", schema = "cms", indexes = {
        @Index(name = "CaseNo", columnList = "CASENO")
})
public class Bscrcont {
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
    @Column(name = "MINUTE_DATE")
    private LocalDate minuteDate;

    @ColumnDefault("NULL")
    @Column(name = "GRANT_DIV", length = 2)
    private String grantDiv;

    @ColumnDefault("NULL")
    @Column(name = "GRANT_TEAM")
    private Character grantTeam;

    @ColumnDefault("NULL")
    @Column(name = "GRANT_JUDGE", length = 5)
    private String grantJudge;

    @ColumnDefault("NULL")
    @Column(name = "CONT_CODE", length = 4)
    private String contCode;

    @ColumnDefault("NULL")
    @Column(name = "CONT_PARTY", length = 3)
    private String contParty;

    @ColumnDefault("NULL")
    @Column(name = "NEXT_DKTDATE")
    private LocalDate nextDktdate;

    @ColumnDefault("NULL")
    @Column(name = "NEXT_DKTSCHED", length = 3)
    private String nextDktsched;

    @ColumnDefault("NULL")
    @Column(name = "NEXT_DIV", length = 2)
    private String nextDiv;

    @ColumnDefault("NULL")
    @Column(name = "NEXT_TEAM")
    private Character nextTeam;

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