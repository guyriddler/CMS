package gov.circuitcourt.CMS.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "bscrtraf", schema = "cms", indexes = {
        @Index(name = "CASENO", columnList = "CASENO")
})
public class Bscrtraf {
    @Id
    @Column(name = "ID", nullable = false)
    private Integer id;

    @ColumnDefault("NULL")
    @Column(name = "CASENO", length = 12)
    private String caseno;

    @ColumnDefault("NULL")
    @Column(name = "OFFICER_DSN", length = 4)
    private String officerDsn;

    @ColumnDefault("NULL")
    @Column(name = "OFFICER_NAME", length = 28)
    private String officerName;

    @ColumnDefault("NULL")
    @Column(name = "OFFICER_PRECINCT", length = 2)
    private String officerPrecinct;

    @ColumnDefault("NULL")
    @Column(name = "ACCIDENT")
    private Character accident;

    @ColumnDefault("NULL")
    @Column(name = "VEHICLE_LICNO", length = 8)
    private String vehicleLicno;

    @ColumnDefault("NULL")
    @Column(name = "VEHICLE_LICSTATE", length = 2)
    private String vehicleLicstate;

    @ColumnDefault("NULL")
    @Column(name = "VEHICLE_LICTYPE", length = 2)
    private String vehicleLictype;

    @ColumnDefault("NULL")
    @Column(name = "VEHICLE_LICYEAR", length = 2)
    private String vehicleLicyear;

    @ColumnDefault("NULL")
    @Column(name = "VEHICLE_MAKE", length = 4)
    private String vehicleMake;

    @ColumnDefault("NULL")
    @Column(name = "VEHICLE_TYPE")
    private Character vehicleType;

    @ColumnDefault("NULL")
    @Column(name = "VEHICLE_YEAR", length = 2)
    private String vehicleYear;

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
    @Column(name = "DEFT_RESIDENCE_ORI", length = 9)
    private String deftResidenceOri;

    @ColumnDefault("NULL")
    @Column(name = "COMM_VEH_VIOL", length = 4)
    private String commVehViol;

    @ColumnDefault("NULL")
    @Column(name = "COMM_DRIVER_LIC")
    private Character commDriverLic;

    @ColumnDefault("NULL")
    @Column(name = "FATAL_ACCIDENT")
    private Character fatalAccident;

    @ColumnDefault("NULL")
    @Column(name = "DWI_BAC_RELATED")
    private Character dwiBacRelated;

}