package com.chemia.formulation.flows;

import java.io.IOException;
import java.util.Map;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.chemia.formulation.base.BaseTest;
import com.chemia.formulation.constants.Constants;
import com.chemia.formulation.utils.ExcelUtilitys;
import com.chemia.formulation.utils.ExtentReportListeners;

public class dummyflow extends BaseTest {

	@Test
	public void logintoapp() throws Exception {
		
		
		ExtentTest parentNode1 = Extentreport.test.get().createNode("Login");
		login("hod");
		Map<String, Object> data =ExcelUtils.prepareRowData(cons.FRDTestData_File, "ProjectData", 1);
		
		System.out.println(data.get("Soild Dosage Form Name"));
	}

	public static void main(String[] args) throws IOException {

		ExcelUtilitys excel = new ExcelUtilitys();

		Map<String, Object> data = excel.prepareRowData(Constants.FRDTestData_File, "ProjectData", 0);

		System.out.println(data.get("InnovatorDosageForm"));

		
		
		
		
		

	}

}
