package gov.circuitcourt.CMS.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "bscrprnt", schema = "cms", indexes = {
        @Index(name = "CASENO", columnList = "CASENO")
})
public class Bscrprnt {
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
    @Column(name = "SERVE_REQUEST", length = 4)
    private String serveRequest;

    @ColumnDefault("NULL")
    @Column(name = "MINUTE_DATE")
    private LocalDate minuteDate;

    @ColumnDefault("NULL")
    @Column(name = "DOCKET_DATE")
    private LocalDate docketDate;

    @ColumnDefault("NULL")
    @Column(name = "PRINT_DATE")
    private LocalDate printDate;

    @ColumnDefault("NULL")
    @Column(name = "JUDGE", length = 5)
    private String judge;

    @ColumnDefault("NULL")
    @Column(name = "TEAM")
    private Character team;

    @ColumnDefault("NULL")
    @Column(name = "DIVISION", length = 2)
    private String division;

    @ColumnDefault("NULL")
    @Column(name = "DEST", length = 8)
    private String dest;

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