package it.RayBoxData.CSV;

import java.io.BufferedReader;
import java.util.HashMap;
import java.io.FileReader;
import java.io.IOException;
import java.io.File;
import java.util.Arrays;
import java.util.Comparator;
import java.io.BufferedWriter;
import java.io.FileWriter;

import com.opencsv.CSVParser;
import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvException;

import java.util.List;

import it.RayBoxData.Device.device;

public class CSV_Device implements device {
	private String CSVPath = "";
	private int updateTime = 100;
	private HashMap<String, String> CSVTags = new HashMap<String, String>();
	private HashMap<String, CSVTag> Tags = new HashMap<String, CSVTag>();
	private String tagsAr[] = new String[100];
	private boolean isConnect = false;
	private File folder = null;
	private String lastCSVFile;
	
	public CSV_Device( Object[] conData ) {
		
		CSVPath    = (String) conData[0];
		updateTime = (int)  conData[1];
		
	}

	@Override
	public void defineTags(HashMap<String, String> tags) {
		
		CSVTags = tags;
		
	}

	@Override
	public void connect() {
		String KeyTmp = "";
		String ValTmp = "";

		for (var tag : CSVTags.entrySet()) {
			CSVTag tmpTag = new CSVTag();
			
			KeyTmp = tag.getKey();
			ValTmp = tag.getValue();
			 
			tmpTag.coll = ( ValTmp != null && ValTmp.split( "\\." )[1] != null ) ? Integer.parseInt( ValTmp.split( "\\." )[1] ) : 0;
			tmpTag.tagName = KeyTmp;
			
			Tags.put( KeyTmp, tmpTag );
			
		}
		
		isConnect = true;
		
	}

	@Override
	public boolean isConnect() {

		return isConnect;
		
	}

	@Override
	public void dispense() {
		String KeyTmp = "";
		String[] line = null;
        int rowIndex = 0;
        boolean rowFind = false;
		
        //lastCSVFile = "";
		folder = new File( CSVPath );

		// Viene letto 
        if ( folder.exists() && folder.isDirectory() ) {

            File[] files = folder.listFiles();

            Arrays.sort( files, Comparator.comparingLong( File::lastModified).reversed() );
            
            for (int i = 0; i < files.length; i++) {

                File lastModifiedFile = files[i];
                
                if ( lastModifiedFile.isFile() ) {
                	
                	lastCSVFile = lastModifiedFile.getName();
                	
                    try {
                    	
                    	CSVParser parser = new CSVParserBuilder()
                    		    .withSeparator(';')
                    		    .withIgnoreQuotations(true)
                    		    .withEscapeChar( '|' )
                    		    .build();

                    	CSVReader reader = new CSVReaderBuilder( new FileReader( folder + "\\" + lastCSVFile ) )
                    		    .withSkipLines(0)
                    		    .withCSVParser(parser)
                    		    .build();

                        String[] nextLine;
                        
                        while ((nextLine = reader.readNext()) != null) {
                        	int index = 1;

                            for (String field : nextLine) {
                            	
                            	if ( index >= 99 )
                            		break;
                            	
                            	tagsAr[index] = field;
                                
                            	index++;
                            	
                            }
                            
                        }

                        reader.close();
                        
                        if ( tagsAr[8] == null || !tagsAr[8].equals( "OK" ) ) {
                        	
                        	rowFind = true;
                        	break;
                        	
                        }
                            
                    } catch (IOException e) {
                    	
                        e.printStackTrace();
                        
                    } catch (CsvException e) {

            			e.printStackTrace();
            			
            		}
                	
                }

            }

        }

        //if ( lastCSVFile != null && !lastCSVFile.equals( "" ) ) {
        	
	        for ( var tag : Tags.entrySet() ) {

				KeyTmp = tag.getKey();
				tag.getValue().value = tagsAr[tag.getValue().coll];

	        }
	        
        //}
        
    }

	@Override
	public int getUpdateTime() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public Object getTagValue(String TagName) {
		Object val = null;
		
		if ( Tags.get( TagName ) != null && Tags.get( TagName ).value != null ) {
			
			val = Tags.get( TagName ).value;
			
		}

		return val;
		
	}

	@Override
	public void setTagValue(String TagName, Object value) {
        int rowIndex = 0;
        int columnIndex = Tags.get( TagName ).coll - 1;
        String filePath = folder + "\\" + lastCSVFile;
        String[] line = null;
		
        try {
        	
        	CSVParser parser = new CSVParserBuilder()
        		    .withSeparator(';')
        		    .withIgnoreQuotations(true)
        		    .withEscapeChar( '|' )
        		    .build();

        	CSVReader reader = new CSVReaderBuilder( new FileReader( filePath ) )
        		    .withSkipLines(0)
        		    .withCSVParser(parser)
        		    .build();
            
            List<String[]> lines = reader.readAll();
            
            rowIndex =  lines.size() - 1;

            line = lines.get(rowIndex);
            
            if ( rowIndex >= 0 && rowIndex < lines.size()) {
            	
                if (columnIndex >= 0 && columnIndex < line.length) {
                	
                    line[columnIndex] = (String) value;
                    
                } else {
                	
                    String[] newLine = new String[line.length + 1];
                    System.arraycopy(line, 0, newLine, 0, line.length);
                    newLine[line.length] = (String) value;
                    line = newLine;
                    
                }
            } else {
            	
                String[] newLine = new String[line.length + 1];
                System.arraycopy(line, 0, newLine, 0, line.length);
                newLine[line.length] = (String) value;
                line = newLine;
                
            }

            CSVWriter writer = new CSVWriter( new FileWriter( filePath ),
                    ';',
                    CSVWriter.NO_QUOTE_CHARACTER,
                    CSVWriter.DEFAULT_ESCAPE_CHARACTER,
                    CSVWriter.DEFAULT_LINE_END );
            writer.writeAll(lines);
            writer.close();

            System.out.println("Valore sostituito con successo. " + filePath + " ; " + TagName + " ; " + value );

        } catch (IOException e) {
        	
            e.printStackTrace();
            
        } catch (CsvException e) {

			e.printStackTrace();
			
		}
		
	}

	@Override
	public void setParams(Object params) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void activateDevice() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deactivateDevice() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean getErrorStatus() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public int getErrorCode() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public String getErrorMsg() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean getDispenseDone() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean isActive() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void close() {
		// TODO Auto-generated method stub
		
	}

}
