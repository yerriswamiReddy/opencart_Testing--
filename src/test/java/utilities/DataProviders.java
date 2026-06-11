package utilities;

import java.io.IOException;
import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "LoginData")
    public String[][] getData() throws IOException {

        String path =".\\TestData\\logindataxlsx";
        ExcelUtilities xl = new ExcelUtilities(path);

        // ✅ Fix 2 - subtract 1 to exclude header row
        int totalRows = xl.getRowCount("Sheet1") - 1;

        // ✅ Fix 3 - use row 0 (header) for column count
        int totalCols = xl.getCellCount("Sheet1", 0);

        String data[][] = new String[totalRows][totalCols];

        for (int i = 1; i <= totalRows; i++) {   // skip header row 0
            for (int j = 0; j < totalCols; j++) {
                data[i - 1][j] = xl.getCellData("Sheet1", i, j);
            }
        }
        return data;
    }
}