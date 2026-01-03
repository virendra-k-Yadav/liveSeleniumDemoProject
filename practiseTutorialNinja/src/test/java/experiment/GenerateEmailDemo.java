package experiment;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

import java.util.Date;

public class GenerateEmailDemo {
    public static void main(String[] args) {

        Date date = new Date();
        String dateString = date.toString();
       String  noSpaceDateString = dateString.replace("\\s", "");
      String noSpaceAndColon= noSpaceDateString.replace("\\:","");
     String email= noSpaceAndColon+"@gmail.com";

    }
}
