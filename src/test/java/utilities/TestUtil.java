package utilities;

import java.lang.reflect.Method;

import org.testng.annotations.DataProvider;

import base.BaseTest;

public class TestUtil extends BaseTest{

	@DataProvider(name="dp")
	public static Object[][] getData(Method m) {


		String sheetName = m.getName(); //loginTest
		System.out.println("Sheet Name is : "+sheetName);
		int rowNum = excel.getRowCount(sheetName);
		int colNum = excel.getColumnCount(sheetName);


		Object[][] data = new Object[rowNum - 1][colNum];

		for (int rows = 2; rows <= rowNum; rows++) {

			for (int cols = 0; cols < colNum; cols++) {

				data[rows - 2][cols] = excel.getCellData(sheetName, cols, rows);

			}

		}

		return data;

	}

}
