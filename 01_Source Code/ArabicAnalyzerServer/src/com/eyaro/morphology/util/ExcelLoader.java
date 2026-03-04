package com.eyaro.morphology.util;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Hashtable;

import jxl.Cell;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

import com.eyaro.morphology.bean.StopWord;
import com.eyaro.morphology.bean.mo3gam.Mo3gamName;
import com.eyaro.morphology.bean.mo3gam.Number;
import com.eyaro.morphology.bean.mo3gam.OtherState;
import com.eyaro.morphology.bean.mo3gam.Type;
import com.eyaro.morphology.bean.moshtak.MoshtakName;
import com.eyaro.morphology.bean.moshtak.MoshtakaVerb;
import com.eyaro.morphology.bean.tasreef.TasreefPastVerb;
import com.eyaro.morphology.bean.tasreef.TasreefPresentVerb;
import com.eyaro.morphology.common.Constants;

public class ExcelLoader
{
	private static ExcelLoader readExcel;

	private String workingDirectory;

	private Hashtable<String, Hashtable<String, ArrayList<String>>> htPrefixSuffix;

	private Hashtable<String, ArrayList<Mo3gamName>> htMo3gamNames;

	private Hashtable<String, ArrayList<StopWord>> htStopWord;

	private Hashtable<String, ArrayList<MoshtakName>> htMoshtakaNames;

	private Hashtable<String, ArrayList<MoshtakaVerb>> htMoshtakaVerbs;
	
	private Hashtable<String, ArrayList<TasreefPastVerb>> htTasreefVerbsPast;
	
	private Hashtable<String, ArrayList<TasreefPresentVerb>> htTasreefVerbsPresent;
	
	private Hashtable<String, ArrayList<TasreefPresentVerb>> htTasreefVerbsCommand; 

	
	public static ExcelLoader getInstance(String workingDirectory)
	{
		if (readExcel == null)
		{
			readExcel = new ExcelLoader(workingDirectory);
		}
		return readExcel;
	}

	private ExcelLoader(String workingDirectory)
	{
		this.workingDirectory = workingDirectory;
		loadData();
	}

	private void loadData()
	{
		this.htPrefixSuffix = readPrefixSuffix();
		this.htMo3gamNames = readMo3gamNames();
		this.htStopWord = readStopWords();
		this.htMoshtakaVerbs = readMoshtakaVerbs();
		this.htMoshtakaNames = readMoshtakaNames();
		
		this.htTasreefVerbsPast = readTasreefVerbsPast();
		this.htTasreefVerbsPresent = readTasreefVerbsPresent();
		this.htTasreefVerbsCommand = readTasreefVerbsCommand();
		
	}


	public void setWorkingDirectory(String workingDirectory)
	{
		this.workingDirectory = workingDirectory;
	}

	public String getWorkingDirectory()
	{
		return workingDirectory;
	}

	public Workbook readExcelWorkBook(String fileName)
	{
		File inputWorkbook = new File(fileName);
		Workbook w = null;
		try
		{
			w = Workbook.getWorkbook(inputWorkbook);
		}
		catch (BiffException e)
		{
			e.printStackTrace();
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
		return w;
	}

	private Hashtable<String, Hashtable<String, ArrayList<String>>> readPrefixSuffix()
	{
		Hashtable<String, Hashtable<String, ArrayList<String>>> htPrefixSuffix = new Hashtable<String, Hashtable<String, ArrayList<String>>>();
		String inputFile = workingDirectory + Constants.FILE_PREFIX_SUFFIX;
		Workbook prefixSufficWB = readExcelWorkBook(inputFile); // provide accessors to all cells in excell file
		for (Sheet sheet : prefixSufficWB.getSheets())
		{
			for (int i = 1; i < sheet.getRows(); i++)
			{
				String prefix = "0";
				String suffix = "0";
				String type = "2";

				prefix = sheet.getCell(0, i).getContents().trim();
				suffix = sheet.getCell(1, i).getContents().trim();
				type = sheet.getCell(2, i).getContents().trim();
				// ========================================================
				String prefix2 = prefix;
				prefix2 = prefix2.replaceAll("[^\\p{L}\\p{N}]", "");

				if (htPrefixSuffix.containsKey(prefix2))
				{
					Hashtable<String, ArrayList<String>> ps = htPrefixSuffix.get(prefix2);

					if (ps.containsKey(prefix))
					{
						ArrayList<String> suffixes = ps.get(prefix);
						if (!suffixes.contains(suffix))
						{
							suffixes.add(suffix + ";" + type);
						}
					}
					else
					{
						ArrayList<String> suffixes = new ArrayList<String>();
						suffixes.add(suffix + ";" + type);
						ps.put(prefix, suffixes);
					}
				}
				else
				{
					Hashtable<String, ArrayList<String>> ps = new Hashtable<String, ArrayList<String>>();
					ArrayList<String> suffixes = new ArrayList<String>();
					suffixes.add(suffix + ";" + type);
					ps.put(prefix, suffixes);
					htPrefixSuffix.put(prefix2, ps);

				}
			}
		}

		return htPrefixSuffix;
	}

	private Hashtable<String, ArrayList<Mo3gamName>> readMo3gamNames()
	{
		Hashtable<String, ArrayList<Mo3gamName>> htMo3gamNames = new Hashtable<String, ArrayList<Mo3gamName>>();

		String inputFile = this.getWorkingDirectory() + Constants.FILE_MO3GAM_NAMES;
		Workbook wb = readExcelWorkBook(inputFile);
		Sheet sheet = wb.getSheet(0);
		for (int i = 2; i < sheet.getRows(); i++)
		{
			String name = sheet.getCell(2, i).getContents();
			String name2 = name;
			name2 = name2.replaceAll("[^\\p{L}\\p{N}]", "");
			Mo3gamName mo3gam = new Mo3gamName(name, sheet.getCell(1, i).getContents(), sheet.getCell(3, i).getContents(), sheet.getCell(4, i)
					.getContents(), new Type(getBoolean(sheet.getCell(5, i).getContents()), getBoolean(sheet.getCell(6, i).getContents()),
					getBoolean(sheet.getCell(7, i).getContents()), getBoolean(sheet.getCell(8, i).getContents()), getBoolean(sheet.getCell(9, i)
							.getContents()), getBoolean(sheet.getCell(10, i).getContents())), new OtherState(getBoolean(sheet.getCell(11, i)
					.getContents()), getBoolean(sheet.getCell(12, i).getContents()), getBoolean(sheet.getCell(13, i).getContents())), new Number(
					getBoolean(sheet.getCell(14, i).getContents()), getBoolean(sheet.getCell(15, i).getContents()), getBoolean(sheet.getCell(16, i)
							.getContents()), getBoolean(sheet.getCell(17, i).getContents()), getBoolean(sheet.getCell(18, i).getContents()),
					getBoolean(sheet.getCell(19, i).getContents())), sheet.getCell(20, i).getContents(), sheet.getCell(21, i).getContents(), sheet
					.getCell(22, i).getContents(), sheet.getCell(23, i).getContents(), sheet.getCell(24, i).getContents(), sheet.getCell(25, i)
					.getContents(), sheet.getCell(26, i).getContents(), sheet.getCell(27, i).getContents(), sheet.getCell(28, i).getContents(), sheet
					.getCell(29, i).getContents(), sheet.getCell(30, i).getContents(), sheet.getCell(31, i).getContents(), sheet.getCell(32, i)
					.getContents(), sheet.getCell(33, i).getContents(), sheet.getCell(34, i).getContents(), sheet.getCell(35, i).getContents(), sheet
					.getCell(36, i).getContents(), sheet.getCell(37, i).getContents(), sheet.getCell(38, i).getContents(), sheet.getCell(39, i)
					.getContents(), sheet.getCell(40, i).getContents(), sheet.getCell(41, i).getContents(), sheet.getCell(42, i).getContents(), sheet
					.getCell(43, i).getContents(), sheet.getCell(44, i).getContents(), sheet.getCell(45, i).getContents());
			// ====================================================
			if (htMo3gamNames.containsKey(name2))
			{
				ArrayList<Mo3gamName> mo3gamNamesList = htMo3gamNames.get(name2);
				mo3gamNamesList.add(mo3gam);
			}
			else
			{
				ArrayList<Mo3gamName> mo3gamNamesList = new ArrayList<Mo3gamName>();
				mo3gamNamesList.add(mo3gam);
				htMo3gamNames.put(name2, mo3gamNamesList);
			}
		}
		/// Read Mo3gam Nasab/////////////////
		inputFile = this.getWorkingDirectory() + Constants.FILE_MO3GAM_NAMES_NASAB;
		wb = readExcelWorkBook(inputFile);
		sheet = wb.getSheet(0);
		for (int i = 2; i < sheet.getRows(); i++)
		{
			String name = sheet.getCell(1, i).getContents();
			String name2 = name;
			name2 = name2.replaceAll("[^\\p{L}\\p{N}]", "");
			
			if (htMo3gamNames.containsKey(name2))
			{
				ArrayList<Mo3gamName> mo3gamNamesList = htMo3gamNames.get(name2);
				for(Mo3gamName mname : mo3gamNamesList)
				{
					mname.setNasab_Mozakar_Marfoo3(sheet.getCell(4, i).getContents());
					mname.setNasab_Mozakar_Magroor(sheet.getCell(5, i).getContents());
					mname.setNasab_Mozakar_Mansoob(sheet.getCell(6, i).getContents());
					mname.setNasab_Mozakar_Marfoo3_without_Tanween(sheet.getCell(7, i).getContents());
					mname.setNasab_Mozakar_Magroor_without_Tanween(sheet.getCell(8, i).getContents());
					mname.setNasab_Mozakar_Mansoob_without_Tanween(sheet.getCell(9, i).getContents());
					
					mname.setNasab_Moaanath_Marfoo3(sheet.getCell(10, i).getContents());
					mname.setNasab_Moaanath_Magroor(sheet.getCell(11, i).getContents());
					mname.setNasab_Moaanath_Mansoob(sheet.getCell(12, i).getContents());
					mname.setNasab_Moaanath_Marfoo3_without_Tanween(sheet.getCell(13, i).getContents());
					mname.setNasab_Moaanath_Magroor_without_Tanween(sheet.getCell(14, i).getContents());
					mname.setNasab_Moaanath_Mansoob_without_Tanween(sheet.getCell(15, i).getContents());
				}
			}
		}
		
		return htMo3gamNames;
	}

	private Hashtable<String, ArrayList<StopWord>> readStopWords()
	{
		Hashtable<String, ArrayList<StopWord>> stopWords = new Hashtable<String, ArrayList<StopWord>>();
		String inputFile = this.getWorkingDirectory() + Constants.FILE_STOP_WORDS;
		Workbook wb = readExcelWorkBook(inputFile);
		Sheet sheet = wb.getSheet(0);
		for (int i = 1; i < sheet.getRows(); i++)
		{
			String name = sheet.getCell(0, i).getContents();
			String name2 = name;
			name2 = name2.replaceAll("[^\\p{L}\\p{N}]", "");

			StopWord w = new StopWord(name, sheet.getCell(1, i).getContents(), sheet.getCell(2, i).getContents());
			if (stopWords.containsKey(name2))
			{
				ArrayList<StopWord> sWordsList = stopWords.get(name2);
				sWordsList.add(w);
			}
			else
			{
				ArrayList<StopWord> sWordsList = new ArrayList<StopWord>();
				sWordsList.add(w);
				stopWords.put(name2, sWordsList);
			}
		}
		return stopWords;
	}

	private Hashtable<String, ArrayList<MoshtakName>> readMoshtakaNames()
	{
		Hashtable<String, ArrayList<MoshtakName>> htMoshtakaNames = new Hashtable<String, ArrayList<MoshtakName>>();

		String inputFile = this.getWorkingDirectory() + Constants.FILE_MOSHTAKA_NAMES;
		Workbook wb = readExcelWorkBook(inputFile);
		for (Sheet sheet : wb.getSheets())
		{
			int babsarfy = 5;
			for (int j = 6; j < sheet.getColumns(); j++)
			{
				for (int i = 2; i < sheet.getRows(); i++)
				{
					if (j == (babsarfy + 7))
					{
						babsarfy = babsarfy + 7;
						break;
					}
					String wazn = sheet.getCell(j, i).getContents().trim();
					if ("0".equals(wazn))
					{
						continue;
					}

					
					String[] splitWazn = wazn.split("-");
					if(splitWazn == null || splitWazn.length == 0)
					{
						splitWazn = new String[] {wazn};
					}
					
					for(String w : splitWazn)
					{
						String wazn2 = w;
						wazn2 = wazn2.replaceAll("[^\\p{L}\\p{N}]", "");

						MoshtakName mName = new MoshtakName(w, sheet.getName(), sheet.getCell(babsarfy, 0).getContents(), sheet.getCell(j, 1)
								.getContents(), sheet.getCell(babsarfy, i).getContents(), sheet.getCell(3, i).getContents(), sheet.getCell(4, i)
								.getContents(), sheet.getCell(2, i).getContents());

						if (htMoshtakaNames.containsKey(wazn2))
						{
							ArrayList<MoshtakName> sWordsList = htMoshtakaNames.get(wazn2);
							sWordsList.add(mName);
						}
						else
						{
							ArrayList<MoshtakName> mNamesList = new ArrayList<MoshtakName>();
							mNamesList.add(mName);
							htMoshtakaNames.put(wazn2, mNamesList);
						}
					}
				}
			}
		}

		return htMoshtakaNames;
	}

	private Hashtable<String, ArrayList<TasreefPastVerb>> readTasreefVerbsPast()
	{
		Hashtable<String, ArrayList<TasreefPastVerb>> htTasreefVerbsPast = new Hashtable<String, ArrayList<TasreefPastVerb>>();

		String inputFile = this.getWorkingDirectory() + Constants.FILE_TASREEF_VERBS_PAST;
		Workbook wb = readExcelWorkBook(inputFile);
		for (Sheet sheet : wb.getSheets())
		{
			for (int j = 3; j < sheet.getColumns(); j++)
			{
				for (int i = 3; i < sheet.getRows(); i++)
				{
					String wazn = sheet.getCell(j, i).getContents().trim();
					if ("0".equals(wazn))
					{
						continue;
					}

					String[] splitWazn = wazn.split("-");
					if (splitWazn == null || splitWazn.length == 0)
					{
						splitWazn = new String[]
						{ wazn };
					}

					for (String w : splitWazn)
					{
						String wazn2 = w;
						wazn2 = wazn2.replaceAll("[^\\p{L}\\p{N}]", "");

						TasreefPastVerb pVerb = new TasreefPastVerb(w, sheet.getCell(j, 0).getContents(), sheet.getCell(j, 1).getContents(), sheet.getCell(0, i)
								.getContents(), sheet.getCell(1, i).getContents(), sheet.getCell(2, i).getContents(), sheet.getName());
						if (htTasreefVerbsPast.containsKey(wazn2))
						{
							ArrayList<TasreefPastVerb> sWordsList = htTasreefVerbsPast.get(wazn2);
							sWordsList.add(pVerb);
						}
						else
						{
							ArrayList<TasreefPastVerb> mVerbList = new ArrayList<TasreefPastVerb>();
							mVerbList.add(pVerb);
							htTasreefVerbsPast.put(wazn2, mVerbList);
						}
					}
				}
			}
		}

		return htTasreefVerbsPast;
	}
	
	private Hashtable<String, ArrayList<TasreefPresentVerb>> readTasreefVerbsPresent()
	{
		Hashtable<String, ArrayList<TasreefPresentVerb>> htTasreefVerbsPresent = new Hashtable<String, ArrayList<TasreefPresentVerb>>();

		String inputFile = this.getWorkingDirectory() + Constants.FILE_TASREEF_VERBS_PRESENT;
		Workbook wb = readExcelWorkBook(inputFile);
		for (Sheet sheet : wb.getSheets())
		{
			int colIndex = 0; // for merget cells in wazn sarfy and sawty
			for (int j = 10; j < sheet.getColumns(); j++)
			{
				int waznSIndex = j-colIndex;
				colIndex ++;
				if(colIndex > 4)
				{
					colIndex = 0;
				}
				for (int i = 6; i < sheet.getRows(); i++)
				{
					String wazn = sheet.getCell(j, i).getContents().trim();
					if ("0".equals(wazn))
					{
						continue;
					}
					if("".equals(wazn.trim()))
					{
						break;
					}

					String[] splitWazn = wazn.split("-");
					if (splitWazn == null || splitWazn.length == 0)
					{
						splitWazn = new String[]
						{ wazn };
					}
					int harakacolumn = 5;
					String waznSarfy = sheet.getCell(waznSIndex, 0).getContents();
					String waznSawty = sheet.getCell(waznSIndex, 2).getContents();
					String haraka = sheet.getCell(j, 3).getContents();
					String dameer1 = sheet.getCell(1, i).getContents();
					String dameer2 = sheet.getCell(2, i).getContents();
					String dameer3 = sheet.getCell(3, i).getContents();
					String prefix = sheet.getCell(4, i).getContents();
					
					if(haraka.indexOf("رفع")>=0)
					{
						harakacolumn = 5;
					}
					else if(haraka.indexOf("نصب")>=0)
					{
						harakacolumn = 6;
					}
					else if(haraka.indexOf("جزم")>=0)
					{
						harakacolumn = 7;
					}
					else if(haraka.indexOf("توكيد")>=0)
					{
						String haraka2 = sheet.getCell(j, 5).getContents();
						if(haraka2.indexOf("ثقيلة")>=0)
						{
							harakacolumn = 8;
						}
						else if(haraka2.indexOf("خفيفة")>=0)
						{
							harakacolumn = 9;
						}
						haraka = haraka + "  " + haraka2;
					}
					
					String suffix = sheet.getCell(harakacolumn, i).getContents();
					//String verbType = sheet.getName().substring(0, sheet.getName().length()-1);
					String verbType = sheet.getName();
					
					for (String w : splitWazn)
					{
						String wazn2 = w;
						wazn2 = wazn2.replaceAll("[^\\p{L}\\p{N}]", "");
						
						
						TasreefPresentVerb pVerb = new TasreefPresentVerb(w, prefix, suffix, haraka, verbType, waznSarfy, waznSawty, dameer1,
								dameer2, dameer3);
						if (htTasreefVerbsPresent.containsKey(wazn2))
						{
							ArrayList<TasreefPresentVerb> sWordsList = htTasreefVerbsPresent.get(wazn2);
							sWordsList.add(pVerb);
						}
						else
						{
							ArrayList<TasreefPresentVerb> mVerbList = new ArrayList<TasreefPresentVerb>();
							mVerbList.add(pVerb);
							htTasreefVerbsPresent.put(wazn2, mVerbList);
						}
					}
				}
			}
		}

		return htTasreefVerbsPresent;
	}
	private Hashtable<String, ArrayList<TasreefPresentVerb>> readTasreefVerbsCommand()
	{
		Hashtable<String, ArrayList<TasreefPresentVerb>> htTasreefVerbsCommand = new Hashtable<String, ArrayList<TasreefPresentVerb>>();

		String inputFile = this.getWorkingDirectory() + Constants.FILE_TASREEF_VERBS_COMMAND;
		Workbook wb = readExcelWorkBook(inputFile);
		for (Sheet sheet : wb.getSheets())
		{
			int colIndex = 0; // for merget cells in wazn sarfy and sawty
			for (int j = 8; j < sheet.getColumns(); j++)
			{
				int waznSIndex = j-colIndex;
				colIndex ++;
				if(colIndex > 2)
				{
					colIndex = 0;
				}
				for (int i = 5; i < sheet.getRows(); i++)
				{
					String wazn = sheet.getCell(j, i).getContents().trim();
					if ("0".equals(wazn))
					{
						continue;
					}
					if("".equals(wazn.trim()))
					{
						break;
					}

					String[] splitWazn = wazn.split("-");
					if (splitWazn == null || splitWazn.length == 0)
					{
						splitWazn = new String[]
						{ wazn };
					}
					int harakacolumn = 5;
					String waznSarfy = sheet.getCell(waznSIndex, 0).getContents();
					String waznSawty = sheet.getCell(waznSIndex, 1).getContents();
					String haraka = sheet.getCell(j, 2).getContents();
					String dameer1 = sheet.getCell(1, 5).getContents();
					String dameer2 = sheet.getCell(2, i).getContents();
					String dameer3 = sheet.getCell(3, i).getContents();
					String prefix = sheet.getCell(4, i).getContents();
					
					if(haraka.indexOf("جزم")>=0)
					{
						harakacolumn = 5;
					}
					else if(haraka.indexOf("توكيد")>=0)
					{
						String haraka2 = sheet.getCell(j, 4).getContents();
						if(haraka2.indexOf("ثقيلة")>=0)
						{
							harakacolumn = 6;
						}
						else if(haraka2.indexOf("خفيفة")>=0)
						{
							harakacolumn = 7;
						}
						haraka = haraka + "  " + haraka2;
					}
					
					String suffix = sheet.getCell(harakacolumn, i).getContents();
					//String verbType = sheet.getName().substring(0, sheet.getName().length()-1);
					String verbType = sheet.getName();
					
					for (String w : splitWazn)
					{
						String wazn2 = w;
						wazn2 = wazn2.replaceAll("[^\\p{L}\\p{N}]", "");
						
						
						TasreefPresentVerb pVerb = new TasreefPresentVerb(w, prefix, suffix, haraka, verbType, waznSarfy, waznSawty, dameer1,
								dameer2, dameer3);
						if (htTasreefVerbsCommand.containsKey(wazn2))
						{
							ArrayList<TasreefPresentVerb> sWordsList = htTasreefVerbsCommand.get(wazn2);
							sWordsList.add(pVerb);
						}
						else
						{
							ArrayList<TasreefPresentVerb> mVerbList = new ArrayList<TasreefPresentVerb>();
							mVerbList.add(pVerb);
							htTasreefVerbsCommand.put(wazn2, mVerbList);
						}
					}
				}
			}
		}

		return htTasreefVerbsCommand;
	}
	private Hashtable<String, ArrayList<MoshtakaVerb>> readMoshtakaVerbs()
	{
		Hashtable<String, ArrayList<MoshtakaVerb>> htMoshtakaVerbs = new Hashtable<String, ArrayList<MoshtakaVerb>>();
		String inputFile = this.getWorkingDirectory() + Constants.FILE_MOSHTAKA_VERBS;
		Workbook wb = readExcelWorkBook(inputFile);
		Sheet sheet = wb.getSheet(0);
		for (int i = 1; i < sheet.getRows(); i++)
		{
		
//			String babSarfy = sheet.getCell(1, i).getContents().trim().replaceAll("[^\\p{L}\\p{N}]", "");
//			String babSawty = sheet.getCell(2, i).getContents().trim().replaceAll("[^\\p{L}\\p{N}]", "");
			String babSarfy = sheet.getCell(1, i).getContents().trim();
			String babSawty = sheet.getCell(2, i).getContents().trim();
//			
			String key = babSarfy + " " + babSawty;
			
			MoshtakaVerb mv = new MoshtakaVerb(sheet.getCell(0, i).getContents(), babSarfy, babSawty, sheet.getCell(3, i).getContents(), sheet
					.getCell(4, i).getContents(), sheet.getCell(5, i).getContents(), sheet.getCell(6, i).getContents(), sheet.getCell(7, i)
					.getContents(), sheet.getCell(8, i).getContents(), sheet.getCell(9, i).getContents());

			if (htMoshtakaVerbs.containsKey(key))
			{
				ArrayList<MoshtakaVerb> mVerbsList = htMoshtakaVerbs.get(key);
				mVerbsList.add(mv);
			}
			else
			{
				ArrayList<MoshtakaVerb> mVerbsList = new ArrayList<MoshtakaVerb>();
				mVerbsList.add(mv);
				htMoshtakaVerbs.put(key, mVerbsList);
			}

		}
		return htMoshtakaVerbs;
	}
 
	
	private boolean getBoolean(String number)
	{
		boolean isBoolean = false;
		if ("1".equals(number))
		{
			isBoolean = true;
		}

		return isBoolean;
	}

	public ArrayList<String> read()
	{
		String inputFile = "";
		File inputWorkbook = new File(inputFile);
		Workbook w;
		try
		{
			w = Workbook.getWorkbook(inputWorkbook);
			// Get the first sheet
			Sheet sheet = w.getSheet(0);
			// Loop over first 10 column and lines
			ArrayList<String> rows = new ArrayList<String>();

			for (int i = 0; i < sheet.getRows(); i++)
			{
				String row = "";
				for (int j = 0; j < sheet.getColumns(); j++)
				{
					Cell cell = sheet.getCell(j, i);
					row += cell.getContents() + ";";

				}
				rows.add(row);
			}
			return rows;
		}
		catch (BiffException e)
		{
			e.printStackTrace();
		}
		catch (IOException e)
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

	public Hashtable<String, Hashtable<String, ArrayList<String>>> getHtPrefixSuffix()
	{
		return htPrefixSuffix;
	}

	public Hashtable<String, ArrayList<Mo3gamName>> getHtMo3gamNames()
	{
		return htMo3gamNames;
	}

	public Hashtable<String, ArrayList<StopWord>> getHtStopWord()
	{
		return htStopWord;
	}

	public Hashtable<String, ArrayList<MoshtakName>> getHtMoshtakaNames()
	{
		return htMoshtakaNames;
	}

	public Hashtable<String, ArrayList<MoshtakaVerb>> getHtMoshtakaVerbs()
	{
		return htMoshtakaVerbs;
	}

	public Hashtable<String, ArrayList<TasreefPastVerb>> getHtTasreefVerbsPast()
	{
		return htTasreefVerbsPast;
	}

	public Hashtable<String, ArrayList<TasreefPresentVerb>> getHtTasreefVerbsPresent()
	{
		return htTasreefVerbsPresent;
	}

	public Hashtable<String, ArrayList<TasreefPresentVerb>> getHtTasreefVerbsCommand()
	{
		return htTasreefVerbsCommand;
	}

	public static void main(String[] args)
	{
		ExcelLoader excel = ExcelLoader
				.getInstance("C:\\Computer\\Work\\EYARO\\Arabic\\workspace\\ArabicAnalyzerServer\\WebContent\\WEB-INF\\MorphFiles\\");
		excel.getHtTasreefVerbsPast();
	}
}
