
package com.mycompany.poo;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LeerExcel {
    public static List<Pelicula> leerExcelPeliculas(String rutaArchivo) throws IOException {
        List<Pelicula> listaPeliculas = new ArrayList<>();
        FileInputStream file = null;
        Workbook workbook = null;

        try {
            file = new FileInputStream(new File(rutaArchivo));
            workbook = new XSSFWorkbook(file);
            Sheet sheet = workbook.getSheetAt(0);

            Row headerRow = sheet.getRow(0);

            int tituloIndex = -1;
            int duracionEnMinutosIndex = -1;
            int generoIndex = -1;
            int estudioIndex = -1;
            int protagonistaIndex = -1;
            int plataformaIndex = -1;
            int visualizacionesIndex = -1;
            int parteTemporadaIndex = -1;

            for (Cell cell : headerRow) {
                String headerValue = cell.getStringCellValue().trim();
                if (headerValue.equalsIgnoreCase("ParteTemporada")) {
                    parteTemporadaIndex = cell.getColumnIndex();
                } else if (headerValue.equalsIgnoreCase("Titulo")) {
                    tituloIndex = cell.getColumnIndex();
                } else if (headerValue.equalsIgnoreCase("DuracionEnMinutos")) {
                    duracionEnMinutosIndex = cell.getColumnIndex();
                } else if (headerValue.equalsIgnoreCase("Genero")) {
                    generoIndex = cell.getColumnIndex();
                } else if (headerValue.equalsIgnoreCase("Estudio")) {
                    estudioIndex = cell.getColumnIndex();
                } else if (headerValue.equalsIgnoreCase("Protagonista")) {
                    protagonistaIndex = cell.getColumnIndex();
                } else if (headerValue.equalsIgnoreCase("Plataforma")) {
                    plataformaIndex = cell.getColumnIndex();
                } else if (headerValue.equalsIgnoreCase("Visualizaciones")) {
                    visualizacionesIndex = cell.getColumnIndex();
                }
            }

            if (tituloIndex == -1 || duracionEnMinutosIndex == -1 || generoIndex == -1 || estudioIndex == -1
                    || protagonistaIndex == -1 || plataformaIndex == -1 || visualizacionesIndex == -1
                    || parteTemporadaIndex == -1) {
                throw new IllegalArgumentException(
                        "No se encontraron las columnas 'Titulo', 'DuracionEnMinutos', 'Genero', 'Estudio', 'Protagonista', 'Plataforma', 'Visualizaciones' o 'ParteTemporada'");
            }

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row != null) {
                    Cell tituloCell = row.getCell(tituloIndex);
                    Cell duracionEnMinutosCell = row.getCell(duracionEnMinutosIndex);
                    Cell generoCell = row.getCell(generoIndex);
                    Cell estudioCell = row.getCell(estudioIndex);
                    Cell protagonistaCell = row.getCell(protagonistaIndex);
                    Cell plataformaCell = row.getCell(plataformaIndex);
                    Cell visualizacionesCell = row.getCell(visualizacionesIndex);
                    Cell parteTemporadaCell = row.getCell(parteTemporadaIndex);
                    if (!getCellValueAsString(generoCell).isEmpty() || !getCellValueAsString(tituloCell).isEmpty()
                            || !getCellValueAsString(estudioCell).isEmpty()
                            || !getCellValueAsString(duracionEnMinutosCell).isEmpty()) {
                        String titulo = getCellValueAsString(tituloCell);
                        int duracion = parseInt(getCellValueAsString(duracionEnMinutosCell));
                        String genero = getCellValueAsString(generoCell);
                        String estudio = getCellValueAsString(estudioCell);
                        String protagonista = getCellValueAsString(protagonistaCell);
                        String plataforma = getCellValueAsString(plataformaCell);
                        int visualizaciones = parseInt(getCellValueAsString(visualizacionesCell));
                        String parteTemporada = getCellValueAsString(parteTemporadaCell);

                        listaPeliculas.add(new Pelicula(titulo,
                                duracion,
                                genero,
                                estudio,
                                protagonista,
                                plataforma,
                                visualizaciones,
                                parteTemporada));
                    }
                }
            }
        } finally {
            if (workbook != null) {
                workbook.close();
            }
            if (file != null) {
                file.close();
            }
        }

        return listaPeliculas;
    }

    private static String getCellValueAsString(Cell cell) {
        if (cell == null) {
            return "";
        }

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue().trim();
            case NUMERIC:
                return String.valueOf((int) cell.getNumericCellValue());
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            default:
                return "";
        }
    }

    private static int parseInt(String s) {
        if (s == null) return 0;
        String t = s.trim();
        if (t.isEmpty()) return 0;
        try { return (int) Math.round(Double.parseDouble(t)); } catch (NumberFormatException e) { return 0; }
    }
}
