package com.eyaro.morphology.util;

import java.util.ArrayList;

public class PrefixSuffix {
	private String prefix;
	private String suffix;
	private String type;
	
	public PrefixSuffix(String prefix, String suffix, String type) {
		this.prefix = prefix;
		this.suffix = suffix;
		this.type = type;
	}
	
	public static ArrayList<PrefixSuffix> load(ArrayList<String> rows)
	{
		ArrayList<PrefixSuffix> data = new ArrayList<PrefixSuffix>();
		for(String row : rows)
		{
			String[] items = row.split(";");
			PrefixSuffix ps = new PrefixSuffix(items[0], items[1], items[2]);
			data.add(ps);
		}
		return data;
	}

	

	public String getPrefix() {
		return prefix;
	}

	public void setPrefix(String prefix) {
		this.prefix = prefix;
	}

	public String getSuffix() {
		return suffix;
	}

	public void setSuffix(String suffix) {
		this.suffix = suffix;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public static boolean isMatch(String prefix, String suffix)
	{
		return true;
	}
	
	public static boolean isPrefix(String prefix)
	{
		return true;
	}
	
	public static boolean isSuffix(String suffix)
	{
		return true;
	}
}
