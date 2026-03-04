package com.eyaro.morphology.util;

import java.io.File;
import java.io.IOException;
import java.util.Hashtable;

import com.eyaro.morphology.common.Constants;

import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

public class StartPrefixEndSuffix 
{
	private static StartPrefixEndSuffix spes;
	private Hashtable<String, Integer> startPrefix;
	private Hashtable<String, Integer> endSuffix;

	private void load(String filePath)
	{
		File inputWorkbook = new File(filePath);
		Workbook w;
		try {
			w = Workbook.getWorkbook(inputWorkbook);
			// Get the first sheet
			Sheet sheet = w.getSheet(0);
			
			startPrefix = new Hashtable<String, Integer>();
			endSuffix = new Hashtable<String, Integer>();
			
			for (int i = 0; i < sheet.getRows(); i++) 
			{
				String sp = sheet.getCell(0, i).getContents();
				if(!"".equals(sp))
				{
					startPrefix.put(sp.trim(), Integer.parseInt(sheet.getCell(1, i).getContents()));
				}
				String ss = sheet.getCell(2, i).getContents();
				if(!"".equals(ss))
				{
					endSuffix.put(ss.trim(), Integer.parseInt(sheet.getCell(3, i).getContents()));
				}
				
			}
		} catch (BiffException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}

	public Hashtable<String, Integer> getStartPrefix() {
		return startPrefix;
	}

	public Hashtable<String, Integer> getEndSuffix() {
		return endSuffix;
	}
	
	public static StartPrefixEndSuffix getInstance(String filePath)
	{
		if(spes == null)
		{
			spes = new StartPrefixEndSuffix();
			filePath += Constants.FILE_START_PREFIX_END_SUFFIX;
			spes.load(filePath);
		}
		return spes;
	}
	
	
	
}
