package it.RayBoxData.Utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class readWriteExcel {
	private MyProperties fileP = new MyProperties( "config/File.properties" );
	private String pathFile = "";
	
	public readWriteExcel() {
		
		pathFile = fileP.getString( "fileExcel" );
		
	}
	
	public int findCell( String txtToFind ) {
		int nCell = -1;
		

        try (FileInputStream fis = new FileInputStream( pathFile );
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0); // Ottieni il primo foglio
            int numRighe = sheet.getLastRowNum() + 1; // Numero totale di righe nel foglio

            for (int i = 0; i < numRighe; i++) {
                Row row = sheet.getRow(i);
                Cell cell = row.getCell(0); // Prima colonna (indice 0)

                if (cell != null) {
                    CellType cellType = cell.getCellType();

                    if (cellType == CellType.STRING) {
                        String valoreCella = cell.getStringCellValue();
                        System.out.println("Valore cella: " + valoreCella);
                        
                        if ( valoreCella.equals( txtToFind ) ) {
                        	
                        	nCell = i;
                        	break;
                        	
                        }
                        
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
		
		return nCell;
    
	}
	
	public void writeCell( int rowN, int colN, String val ) {
		
        try (FileInputStream fis = new FileInputStream( pathFile );
                Workbook workbook = new XSSFWorkbook(fis);
                FileOutputStream fos = new FileOutputStream( pathFile )) {

               Sheet sheet = workbook.getSheetAt(0); // Ottieni il primo foglio
               Row row = sheet.getRow(rowN); // Ottieni la riga specificata
               Cell cell = row.getCell(colN, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK); // Ottieni la cella specificata (crea una nuova cella se mancante)

               cell.setCellValue(val); // Sovrascrivi il valore della cella con il testo

               workbook.write(fos); // Salva le modifiche sul file Excel

               System.out.println("Il testo è stato sovrascritto correttamente nella cella.");
           } catch (IOException e) {
               e.printStackTrace();
           }
		
	}

}
