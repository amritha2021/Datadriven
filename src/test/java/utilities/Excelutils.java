package utilities;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.ss.usermodel.CellType;
import java.io.FileInputStream;

public class Excelutils {
	public static int getRowCount(String xl, String Sheet) {
        try {
            FileInputStream fi = new FileInputStream(xl); // to open a file path
            
            XSSFWorkbook wb = new XSSFWorkbook(fi); // to open sheet

            return wb.getSheet(Sheet).getLastRowNum(); // to count no of rows and return back the value
        } 
        catch (Exception e) {
            return 0; // return a default value (zero) when an error occurs.
        }
    }

    public static String getCellValString(String xl, String Sheet, int r, int c) {
        try {
            FileInputStream fi = new FileInputStream(xl);
            XSSFWorkbook wb = new XSSFWorkbook(fi);
            XSSFCell cell = wb.getSheet(Sheet).getRow(r).getCell(c); // locate cell

            if (cell.getCellType() == CellType.STRING) {
                return cell.getStringCellValue();
            } else {
                return cell.getRawValue();

                // double v = cell.getNumericCellValue();
                // int val = (int) v;
                // return String.valueOf(val);
            }
        } 
        catch (Exception e) {
            return "";
        }
    }

}
