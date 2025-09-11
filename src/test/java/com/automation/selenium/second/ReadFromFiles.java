/*
 * package com.automation.selenium.second;
 * 
 * import java.io.File; import java.io.FileInputStream; import
 * java.io.IOException;
 * 
 * import org.apache.poi.xssf.usermodel.XSSFCell; import
 * org.apache.poi.xssf.usermodel.XSSFRow; import
 * org.apache.poi.xssf.usermodel.XSSFSheet; import
 * org.apache.poi.xssf.usermodel.XSSFWorkbook;
 * 
 * public class ReadFromFiles {
 * 
 * public static void main(String[] args) throws IOException {
 * 
 * FileInputStream input = new FileInputStream(System.getProperty("user.dir") +
 * "\\Files\\Sheet.xlsx");
 * 
 * XSSFWorkbook workbook = new XSSFWorkbook(input);
 * 
 * XSSFSheet sheet_name = workbook.getSheet("Sheet1");
 * 
 * int row = sheet_name.getLastRowNum();
 * 
 * int cells = sheet_name.getRow(1).getLastCellNum();
 * 
 * System.out.println("Total rows" + row);
 * 
 * System.out.println("Total cells" + cells); for(int r=0;r<=row;r++){
 * System.out.println("value of r "+r); XSSFRow curr_row = sheet_name.getRow(r);
 * 
 * for (int c=0;c<cells;c++) { System.out.println("Value of c "+c); XSSFCell
 * curr_cell = curr_row.getCell(c); System.out.println(curr_cell.toString() +
 * "\t"); } System.out.println(); } workbook.close(); input.close(); }
 * 
 * }
 */