package gov.circuitcourt.CMS.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@Entity
@Table(name = "bscrdock", schema = "cms", indexes = {
        @Index(name = "CASENO", columnList = "CASENO")
})
public class Bscrdock {
    @Id
    @Column(name = "ID", nullable = false)
    private Integer id;

    @ColumnDefault("NULL")
    @Column(name = "DOCKET_DATE")
    private LocalDate docketDate;

    @ColumnDefault("NULL")
    @Column(name = "DOCKET_TIME")
    private LocalTime docketTime;

    @ColumnDefault("NULL")
    @Column(name = "SCHEDULE", length = 3)
    private String schedule;

    @ColumnDefault("NULL")
    @Column(name = "DIVISION", length = 2)
    private String division;

    @ColumnDefault("NULL")
    @Column(name = "TEAM")
    private Character team;

    @ColumnDefault("NULL")
    @Column(name = "\"LINENO\"", length = 3)
    private String lineno;

    @ColumnDefault("NULL")
    @Column(name = "SEQNO", length = 2)
    private String seqno;

    @ColumnDefault("NULL")
    @Column(name = "LEAD_CASENO", length = 12)
    private String leadCaseno;

    @ColumnDefault("NULL")
    @Column(name = "CASENO", length = 12)
    private String caseno;

    @ColumnDefault("NULL")
    @Column(name = "CYCLE", length = 2)
    private String cycle;

}