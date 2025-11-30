
package com.mycompany.poo;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class GenerarExcel {
    public static void generarExcelPeliculas(List<Pelicula> peliculas, String rutaArchivo) throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Películas");

        // Crear estilo para el encabezado
        CellStyle headerStyle = workbook.createCellStyle();
        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerFont.setFontHeightInPoints((short) 12);
        headerStyle.setFont(headerFont);
        headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        headerStyle.setBorderBottom(BorderStyle.THIN);
        headerStyle.setBorderTop(BorderStyle.THIN);
        headerStyle.setBorderLeft(BorderStyle.THIN);
        headerStyle.setBorderRight(BorderStyle.THIN);

        // Crear estilo para las celdas de datos
        CellStyle dataStyle = workbook.createCellStyle();
        dataStyle.setBorderBottom(BorderStyle.THIN);
        dataStyle.setBorderTop(BorderStyle.THIN);
        dataStyle.setBorderLeft(BorderStyle.THIN);
        dataStyle.setBorderRight(BorderStyle.THIN);

        // Crear fila de encabezado
        Row headerRow = sheet.createRow(0);
        String[] columnas = { "ID", "Titulo", "DuracionEnMinutos", "Genero", "Estudio", "Protagonista", "Plataforma", "Visualizaciones", "ParteTemporada" };

        for (int i = 0; i < columnas.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(columnas[i]);
            cell.setCellStyle(headerStyle);
        }

        // Llenar datos de las películas
        int rowNum = 1;
        for (Pelicula pelicula : peliculas) {
            Row row = sheet.createRow(rowNum++);

            Cell cell0 = row.createCell(0);
            cell0.setCellValue(pelicula.getId());
            cell0.setCellStyle(dataStyle);

            Cell cell1 = row.createCell(1);
            cell1.setCellValue(pelicula.getTitulo());
            cell1.setCellStyle(dataStyle);

            Cell cell2 = row.createCell(2);
            cell2.setCellValue(pelicula.getDuracionEnMinutos());
            cell2.setCellStyle(dataStyle);

            Cell cell3 = row.createCell(3);
            cell3.setCellValue(pelicula.getGenero());
            cell3.setCellStyle(dataStyle);

            Cell cell4 = row.createCell(4);
            cell4.setCellValue(pelicula.getEstudio());
            cell4.setCellStyle(dataStyle);

            Cell cell5 = row.createCell(5);
            cell5.setCellValue(pelicula.getProtagonista());
            cell5.setCellStyle(dataStyle);

            Cell cell6 = row.createCell(6);
            cell6.setCellValue(pelicula.getPlataforma());
            cell6.setCellStyle(dataStyle);

            Cell cell7 = row.createCell(7);
            cell7.setCellValue(pelicula.getVisualizaciones());
            cell7.setCellStyle(dataStyle);

            Cell cell8 = row.createCell(8);
            cell8.setCellValue(pelicula.getParteTemporada());
            cell8.setCellStyle(dataStyle);
        }

        // Ajustar ancho de columnas automáticamente
        for (int i = 0; i < columnas.length; i++) {
            sheet.autoSizeColumn(i);
        }

        // Escribir el archivo
        try (FileOutputStream fileOut = new FileOutputStream(rutaArchivo)) {
            workbook.write(fileOut);
        } finally {
            workbook.close();
        }

        System.out.println("Excel generado exitosamente en: " + rutaArchivo);
    }

    /**
     * Sobrecarga del método para generar Excel con nombre de archivo por defecto
     */
    public static void generarExcelPeliculas(List<Pelicula> peliculas) throws IOException {
        generarExcelPeliculas(peliculas, "peliculas.xlsx");
    }
}

/**
 * ///Contenido audiovisual
 * private static int contar = 0;
 * private String titulo;
 * private int duracionEnMinutos;
 * private String genero; // Animación, Comedia, Drama, etc.
 * private int id;
 * 
 * // Pelicula
 * private String protagonista;
 * private String Plataforma;
 * private int Visualizaciones;
 * 
 * 
 * 
 * 
 */
