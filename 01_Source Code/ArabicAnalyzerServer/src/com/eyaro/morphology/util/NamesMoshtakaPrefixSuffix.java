package com.eyaro.morphology.util;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Hashtable;

import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

import com.eyaro.morphology.common.Constants;

public class NamesMoshtakaPrefixSuffix 
{
	private static NamesMoshtakaPrefixSuffix object;
	
	private Hashtable<String, Hashtable<String, ArrayList<String>>> htMarfo3;
	private Hashtable<String, Hashtable<String, ArrayList<String>>> htMagroor;
	private Hashtable<String, Hashtable<String, ArrayList<String>>> htMansoob;
	private Hashtable<String, Hashtable<String, ArrayList<String>>> htMarfo3NoTanween;
	private Hashtable<String, Hashtable<String, ArrayList<String>>> htMagroorNoTanween;
	private Hashtable<String, Hashtable<String, ArrayList<String>>> htMansoobNoTanween;
	private Hashtable<String, Hashtable<String, ArrayList<String>>> htTa3agob;

	private ArrayList<Integer> MARFOO3_COLS = new ArrayList<Integer>(); 

	
	public ArrayList<Integer> getMARFOO3_COLS() {
		return MARFOO3_COLS;
	}

	public static NamesMoshtakaPrefixSuffix getInstance(String workingDirectory)
	{
		if(object == null)
		{
			object = new NamesMoshtakaPrefixSuffix();
			object.load(workingDirectory);
			
		}
		return object;
	}

	private void load(String workingDirectory) 
	{
		ExcelLoader excel = ExcelLoader.getInstance(workingDirectory);
		String inputFile = workingDirectory + Constants.FILE_NAME_MOSHTAKA_PREFIX_SUFFIX;
		File inputWorkbook = new File(inputFile);
		Workbook w;
		try {
			w = Workbook.getWorkbook(inputWorkbook);
//			this.htMarfo3 = excel.readPrefixSuffix(w.getSheet(0));
//			this.htMagroor = excel.readPrefixSuffix(w.getSheet(1));
//			this.htMansoob = excel.readPrefixSuffix(w.getSheet(2));
//			this.htMarfo3NoTanween = excel.readPrefixSuffix(w.getSheet(3));
//			this.htMagroorNoTanween = excel.readPrefixSuffix(w.getSheet(4));
//			this.htMansoobNoTanween = excel.readPrefixSuffix(w.getSheet(5));
//			this.htTa3agob = excel.readPrefixSuffix(w.getSheet(6));
			
			
		} catch (BiffException e) {
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
	}

	

	public static NamesMoshtakaPrefixSuffix getObject() {
		return object;
	}

	public Hashtable<String, Hashtable<String, ArrayList<String>>> getHtMarfo3() {
		return htMarfo3;
	}

	public Hashtable<String, Hashtable<String, ArrayList<String>>> getHtMagroor() {
		return htMagroor;
	}

	public Hashtable<String, Hashtable<String, ArrayList<String>>> getHtMansoob() {
		return htMansoob;
	}

	public Hashtable<String, Hashtable<String, ArrayList<String>>> getHtMarfo3NoTanween() {
		return htMarfo3NoTanween;
	}

	public Hashtable<String, Hashtable<String, ArrayList<String>>> getHtMagroorNoTanween() {
		return htMagroorNoTanween;
	}

	public Hashtable<String, Hashtable<String, ArrayList<String>>> getHtMansoobNoTanween() {
		return htMansoobNoTanween;
	}

	public Hashtable<String, Hashtable<String, ArrayList<String>>> getHtTa3agob() {
		return htTa3agob;
	}
	
}
