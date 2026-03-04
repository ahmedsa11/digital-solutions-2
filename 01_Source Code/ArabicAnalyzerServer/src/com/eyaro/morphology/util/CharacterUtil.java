package com.eyaro.morphology.util;

import java.util.ArrayList;
import java.util.Hashtable;

public class CharacterUtil
{
	private ArrayList<String> okayChars = new ArrayList<String>();

	private ArrayList<String> al3elaChars = new ArrayList<String>();

	private ArrayList<String> hamazat = new ArrayList<String>();
	
	private Hashtable<String, String> hamazatWazns = new Hashtable<String, String>();
	
	private Hashtable<String, String> waznsHamazat = new Hashtable<String, String>();
	
	private String[] fa3al = new String[] {"ف", "ع", "ل"};

	private static CharacterUtil util;

	public static CharacterUtil getInstance()
	{
		if (util == null)
		{
			util = new CharacterUtil();
		}
		return util;
	}

	private CharacterUtil()
	{
		hamazat.add("ء");
		hamazat.add("أ");
		hamazat.add("إ");
		hamazat.add("ئ");
		hamazat.add("ؤ");
		hamazat.add("آ");
		
		// Al3ela
		al3elaChars.add("و");
		al3elaChars.add("ا");
		al3elaChars.add("ى");
		al3elaChars.add("ي");
		
		okayChars.add("س");
		okayChars.add("ل");
		okayChars.add("ت");
		okayChars.add("ة");
		okayChars.add("م");
		okayChars.add("ن");
		okayChars.add("ه");
		
		hamazatWazns.put("فءو", "فئو");
		hamazatWazns.put("فءوء", "فئو");
		hamazatWazns.put("فووء", "فئول");
		hamazatWazns.put("فءول","فئول");
		hamazatWazns.put("مفءو","مفئو");
		hamazatWazns.put("مفءول","مفئول");
		
		waznsHamazat.put("فئو", "فءو");
		waznsHamazat.put("فئو", "فءوء");
		waznsHamazat.put("فئول", "فووء");
		waznsHamazat.put("فئول", "فءول");
		waznsHamazat.put("مفئو", "مفءو");
		waznsHamazat.put("مفئول", "مفءول");
		
	
	}

	public ArrayList<String> getOkayChars()
	{
		return okayChars;
	}

	public ArrayList<String> getAl3elaChars()
	{
		return al3elaChars;
	}

	public ArrayList<String> getHamazat()
	{
		return hamazat;
	}

	public String[] getFa3al()
	{
		return fa3al;
	}

	public Hashtable<String, String> getHamazatWazns()
	{
		return hamazatWazns;
	}

	public Hashtable<String, String> getWaznsHamazat()
	{
		return waznsHamazat;
	}
	
}
