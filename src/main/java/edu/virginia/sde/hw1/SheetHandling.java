package edu.virginia.sde.hw1;

// CSV Imports
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

// XLSX Imports
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

public class SheetHandling {
    // TO DO: import Apache POI library for handling Excel (.xlsx) files, create method to handle XLSX files inputs
    public static ArrayList<State> readCSV(String filename) {
        // reads a CSV file and returns an ArrayList of states
        String delimiter = ",";
        String line = "";
        ArrayList<State> states = new ArrayList<>();
        try {
            BufferedReader file_reader = new BufferedReader(new FileReader(filename));
            if ((line =  file_reader.readLine()) != null) {
                String[] headings = line.split(delimiter);
                if (headings.length < 2) {
                    throw new RuntimeException();
                }
                int population_headings = -1;
                int name_headings = -1;
                // this assumes that the names of the columns are "population" and "state"
                // that might not be correct
                for (int i = 0; i < headings.length; i++) {
                    headings[i] = headings[i].trim();
                    headings[i] = headings[i].toLowerCase();
                    if (headings[i].equals("population")) population_headings = i;
                    if (headings[i].equals("state")) name_headings = i;
                }
                if (population_headings == -1 || name_headings == -1) {
                    throw new RuntimeException();
                }
                while ((line = file_reader.readLine()) != null) {
                    String[] row = line.split(delimiter);
                    try {
                        // adds each state as a State object with its name and population
                        int population = Integer.parseInt(row[population_headings]);
                        String name = row[name_headings];
                        State state = new State(name, population);
                        states.add(state);
                        // to do: update print statements when lines are skipped, specify for each exception
                    } catch (NumberFormatException e) {
                        System.out.println("Bad Number");
                    } catch (ArrayIndexOutOfBoundsException e) {
                        System.out.println("Bad Line");
                    } catch (Exception e) {
                        System.out.println("Something went wrong, but IDK what happened");
                    }
                }
            }
// for custom error statements, not yet implemented, to do: throw our own exceptions, catch different types of exceptions
        } catch (IOException e) {
            e.printStackTrace();
        } catch (NumberFormatException e){
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        };
        return states;
    }

    // Carrying out the to do here by adding a way to read xlsx files.
    public static ArrayList<State> readXLSX(String filename) {
        ArrayList<State> states = new ArrayList<>();

        try {
            FileInputStream fis = new FileInputStream(filename);
            Workbook workbook = new XSSFWorkbook(fis);

            Sheet sheet = workbook.getSheetAt(0); // first sheet
            int stateColumn = -1;
            int populationColumn = -1;

            Row header = sheet.getRow(0);
            for (Cell cell : header) {
                String value = cell.getStringCellValue().trim().toLowerCase();
                if (value.equals("state")) stateColumn = cell.getColumnIndex();
                if (value.equals("population")) populationColumn = cell.getColumnIndex();
            }

            if (stateColumn == -1 || populationColumn == -1) {
                throw new RuntimeException("Missing required headers: state or population");
            }

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                try {
                    String name = row.getCell(stateColumn).getStringCellValue();
                    int population = (int) row.getCell(populationColumn).getNumericCellValue();
                    states.add(new State(name, population));
                } catch (Exception e) {
                    System.out.println("Skipping bad row " + i);
                }
            }
        } catch (IOException e) {
            e.printStackTrace(); // TO Do: Improve error handling
        }

        return states;
    }

//    public static ArrayList<State> compileData(int pop, int state) throws RuntimeException {
//        ArrayList<State> states = new ArrayList<>();
//        return states;
//    }
}
