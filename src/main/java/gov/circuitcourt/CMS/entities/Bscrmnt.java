package gov.circuitcourt.CMS.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "bscrmnts", schema = "cms", indexes = {
        @Index(name = "Casno", columnList = "CASENO")
})
public class Bscrmnt {
    @Id
    @Column(name = "ID", nullable = false)
    private Integer id;

    @ColumnDefault("NULL")
    @Column(name = "COURT_ID", length = 2)
    private String courtId;

    @ColumnDefault("NULL")
    @Column(name = "CASENO", length = 12)
    private String caseno;

    @ColumnDefault("NULL")
    @Column(name = "CYCLE", length = 2)
    private String cycle;

    @ColumnDefault("NULL")
    @Column(name = "\"DATE\"")
    private LocalDate date;

    @ColumnDefault("NULL")
    @Column(name = "DATE_SEQ", length = 2)
    private String dateSeq;

    @ColumnDefault("NULL")
    @Column(name = "LINE_NUMBER", length = 2)
    private String lineNumber;

    @ColumnDefault("NULL")
    @Column(name = "SOURCE", length = 4)
    private String source;

    @ColumnDefault("NULL")
    @Column(name = "SOURCE_SEQ", length = 2)
    private String sourceSeq;

    @ColumnDefault("NULL")
    @Column(name = "OUT_SEQ_IND")
    private Character outSeqInd;

    @ColumnDefault("NULL")
    @Column(name = "MINUTE_CODE", length = 6)
    private String minuteCode;

    @ColumnDefault("NULL")
    @Column(name = "MIN_LINE_COUNT")
    private Character minLineCount;

    @ColumnDefault("NULL")
    @Column(name = "TEXT", length = 55)
    private String text;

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