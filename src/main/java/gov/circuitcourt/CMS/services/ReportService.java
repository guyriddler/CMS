package gov.circuitcourt.CMS.services;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.util.JRLoader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

@Service
public class ReportService {

    @Autowired
    private DataSource dataSource; // Spring-managed DataSource

    //ResourceLoader resourceLoader;

    public byte[] generateReport(String clientID) throws JRException, IOException, SQLException {

       //Resource resource = resourceLoader.getResource("/resources/reports/CMS_RPT.jrxml");

        // Load the report template
        InputStream reportStream = getClass().getResourceAsStream("/reports/CMS_RPT.jasper");

        // Compile the report template
        //JasperReport jasperReport = JasperCompileManager.compileReport(reportTemplate);
        // Load compiled JasperReport object
        JasperReport jasperReport = (JasperReport) JRLoader.loadObject(reportStream);
        // Prepare parameters
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("NAME_ID", clientID);
        parameters.put("SUBREPORT_DIR",
                getClass().getResource("/reports/").toString());

        // Create a data source from the database
        Connection connection = DataSourceUtils.getConnection(dataSource);

        try {
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, connection);
            // Export the report
            return JasperExportManager.exportReportToPdf(jasperPrint);
        } finally {
            DataSourceUtils.releaseConnection(connection, dataSource);
        }

    }
}
