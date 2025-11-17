package com.chemia.formulation.constants;

import java.nio.file.Paths;

public class Constants {

	/* Use this class for constants like paths for files, reports etc */
	public Constants() {
	}

	// public static final String Proparties_file =
	// Paths.get("Properties/config.properties").toAbsolutePath().toString();

	public static final String Proparties_file = System.getProperty("user.dir") + "/Properties/config.properties";

	public static final String Upload_Excel_File = "./Files/Excel_File.xlsx";

	public static final String Upload_PDF_File = System.getProperty("user.dir") + "/Files/PDF_File.pdf";

	public static final String Upload_Imeage_File = System.getProperty("user.dir") + "/Files/Image_File.jpg";

	public static final String UPload_Word_File = System.getProperty("user.dir") + "/Files/Word_File.docx";

	public static final String Reports_Folder = System.getProperty("user.dir") + "/Reports";

	public static final String ScreenShort_Foldar = System.getProperty("user.dir") + "/Screenshots";

	public static final String FRDTestData_File = System.getProperty("user.dir") + "/TestData/FRDTestData.xlsx";

	public static final String TestData_1File = System.getProperty("user.dir") + "/TestData1.xlsx";

//	public static final String Upload_Excel_File = Paths.get("Files/Excel_File.xlsx").toAbsolutePath().toString();
//
//	public static final String Upload_PDF_File = Paths.get("Files/PDF_File.pdf").toAbsolutePath().toString();
//
//	public static final String Upload_Imeage_File = Paths.get("Files/Image_File.jpg").toAbsolutePath().toString();
//
//	public static final String UPload_Word_File = Paths.get("Files/Word_File.docx").toAbsolutePath().toString();
//
//	public static final String Reports_Folder = Paths.get("Reports").toAbsolutePath().toString();
//	
//	public static final String ScreenShort_Foldar = Paths.get("Screenshots").toAbsolutePath().toString();
//	
//	public static final String FRDTestData_File = Paths.get("TestData/FRDTestData.xlsx").toAbsolutePath().toString();
//
//	public static final String TestData_1File = Paths.get("TestData1.xlsx").toAbsolutePath().toString();

}
