package dev.cheloti.coordinatesconverter.utilities.printer;

import dev.cheloti.coordinatesconverter.csvBuilder.CSVBuilder;
import dev.cheloti.coordinatesconverter.domains.UTMCoordinates;
import dev.cheloti.coordinatesconverter.domains.WGS84Coordinates;
import dev.cheloti.coordinatesconverter.exceptions.CSVPrinterException;
import lombok.RequiredArgsConstructor;
import org.apache.commons.csv.CSVPrinter;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.List;
@RequiredArgsConstructor
@Component
public class FilePrinter implements CSVFilePrinter<byte[]> {

    private final CSVBuilder csvBuilder;

    @Override
    public byte[] toUTMCSVFile(List<UTMCoordinates> coords) {

        var outPut = new ByteArrayOutputStream();
       try(CSVPrinter printer = new CSVPrinter(new OutputStreamWriter(outPut),csvBuilder.getUTMFormat())){

           for (UTMCoordinates coord : coords) {

               printer.printRecord(
                       coord.getId(),
                       coord.getEasting(),
                       coord.getNorthing()
               );
           }
           printer.flush();
           return outPut.toByteArray();




       } catch (IOException e){
           throw new CSVPrinterException("Error while trying to write to file");
       }


    }

    @Override
    public byte[] toWGS84CSVFile(List<WGS84Coordinates> coords) {
        var outPut = new ByteArrayOutputStream();

        try(CSVPrinter printer = new CSVPrinter(
                new OutputStreamWriter(outPut),
                csvBuilder.getWGS84Format())){

            for (WGS84Coordinates coord : coords) {
                printer.printRecord(

                        coord.getId(),
                        coord.getLatitude(),
                        coord.getLongitude()
                );
            }
            printer.flush();
            return outPut.toByteArray();

        } catch (IOException e){
            throw new CSVPrinterException("Error while trying to write to file");
        }
    }
}
