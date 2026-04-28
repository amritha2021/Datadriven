package testpkg;

import org.testng.annotations.Test;

import basepkg.Baseclass;
import pagepkg.Swaglogin;
import utilities.Excelutils;

public class Swaglogintest extends Baseclass
{

    @Test
    public void datadrivenmthd()
    {
        Swaglogin obj = new Swaglogin(driver);
        //obj.setvalues("Amrita", "aaa");
        // Reading the data from excel file by the specified path
        String xl = "C:\\Users\\acer\\Downloads\\selniumexcel.xlsx";
        String Sheet = "Sheet1";

        int rowCount = Excelutils.getRowCount(xl, Sheet); // calling Excelutils cls getRowCount mthd (static mthd)
        System.out.println(rowCount);
        for (int i = 1; i <= rowCount; i++)
        {
            String UserName = Excelutils.getCellValString(xl, Sheet, i, 0); // (Excel,sheet,row,column) 1st row 0th column
            System.out.println("username---" + UserName);

            String Pwd = Excelutils.getCellValString(xl, Sheet, i, 1); // (Excel,sheet,row,column) 1st row 1st column
            System.out.println("password---" + Pwd);

            driver.get("https://www.saucedemo.com/");

            // Passing Username and password as parameters (loginpage cls mthd)
            obj.setvalues(UserName, Pwd);

            // Submitting the data by clicking on login button pl.clickLoginBtn();
            obj.login();

            // Login Validation
            String expectedurl = "https://www.saucedemo.com/inventory.html";
            String actualurl = driver.getCurrentUrl();

            if (actualurl.equals(expectedurl)) {
                System.out.println("login successful");
            }
            else
            {
            	System.out.println("login failed");
            }
        }
    }
}
