package org.example;

import action.InputData;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;
import java.util.Map;

import static utils.ExcelUtils.readExcelData;

public class Main {

    public static final String EXCEL_PATH = "data.xlsx";
    public static final String SHEET_NAME = "Sheet1";
    public static final String REQUEST_URL = "https://saucelabs.com/request-demo";

    public static final String COL_EMAIL = "Business Email";
    public static final String COL_FIRSTNAME = "First Name";
    public static final String COL_LASTNAME = "Last Name";
    public static final String COL_COMPANY = "Company";
    public static final String COL_PHONENUMBER = "Phone Number";
    public static final String COL_COUNTRY = "Country";
    public static final String COL_INTEREST = "Interest";
    public static final String COL_COMMENTS = "Comments";

    public static void main(String[] args) {

        List<Map<String, String>> excelData = readExcelData(EXCEL_PATH, SHEET_NAME);

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            for (Map<String, String> row : excelData) {
                driver.get(REQUEST_URL);
                InputData.input(driver, row.get(COL_EMAIL), row.get(COL_FIRSTNAME), row.get(COL_LASTNAME), row.get(COL_COMPANY), row.get(COL_PHONENUMBER), row.get(COL_COMMENTS));
                InputData.selectDropdown(driver, By.id("Country"), row.get(COL_COUNTRY));
                InputData.selectDropdown(driver, By.id("Solution_Interest__c"), row.get(COL_INTEREST));
                InputData.click(driver);
                System.out.println("Đã submit: " + row.get(COL_EMAIL));
            }
        } finally {
            driver.quit();
        }
    }
}