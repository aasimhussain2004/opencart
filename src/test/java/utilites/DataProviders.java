package utilites;

import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name="LoginData")
    public String[][] getLoginData() {
        try {
            String path = System.getProperty("user.dir") + "\\testData\\Opencart_LoginData.xlsx";
            
            // --- STEP 1: Get the REAL Sheet Name dynamically ---
            FileInputStream fi = new FileInputStream(path);
            XSSFWorkbook workbook = new XSSFWorkbook(fi);
            
            // This grabs the name of the first sheet (Index 0) automatically
            // No matter if it is "Sheet1", "sheet1", or "Sheet1 " (with space)
            String sheetName = workbook.getSheetName(0); 
            
            workbook.close();
            fi.close();
            // ----------------------------------------------------

            // --- STEP 2: Use that dynamic name to read data ---
            ExcelUtility excel = new ExcelUtility(path);
            
            // We use variable 'sheetName' instead of "Sheet1"
            int rowcount = excel.getRowCount(sheetName); 
            int cellcount = excel.getCellCount(sheetName, 1);

            String[][] logindata = new String[rowcount][cellcount];

            for (int i = 1; i <= rowcount; i++) {
                for (int j = 0; j < cellcount; j++) {
                    logindata[i - 1][j] = excel.getCellData(sheetName, i, j);
                }
            }
            return logindata;

        } catch (Exception e) {
            System.out.println("!!!!! CRASH IN DATA PROVIDER !!!!!");
            e.printStackTrace();
            return null;
        }
    }
}