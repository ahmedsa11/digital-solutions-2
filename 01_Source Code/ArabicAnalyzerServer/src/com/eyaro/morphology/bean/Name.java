package com.eyaro.morphology.bean;

import com.eyaro.morphology.bean.moshtak.MoshtakName;
import com.eyaro.morphology.bean.moshtak.MoshtakaVerb;

/**
 * @author hassankh
 *
 */
public class Name
{
	private String name;

	private String prefix;

	private String suffix;

	private String root;
	
	private MoshtakaVerb mVerb;
	
	private MoshtakName mName;

	private Word baseWord;
	
	public String getName()
	{
		return name;
	}

	public void setName(String name)
	{
		this.name = name;
	}

	public String getPrefix()
	{
		return prefix;
	}

	public void setPrefix(String prefix)
	{
		this.prefix = prefix;
	}

	public String getSuffix()
	{
		return suffix;
	}

	public void setSuffix(String suffix)
	{
		this.suffix = suffix;
	}

	public String getRoot()
	{
		return root;
	}

	public void setRoot(String root)
	{
		this.root = root;
	}
	
	public MoshtakaVerb getmVerb()
	{
		return mVerb;
	}

	public void setmVerb(MoshtakaVerb mVerb)
	{
		this.mVerb = mVerb;
	}

	public MoshtakName getmName()
	{
		return mName;
	}

	public void setmName(MoshtakName mName)
	{
		this.mName = mName;
	}

	
	public Word getBaseWord()
	{
		return baseWord;
	}

	public void setBaseWord(Word baseWord)
	{
		this.baseWord = baseWord;
	}

	public Name(String name, String prefix, String suffix, String root)
	{
		super();
		this.name = name;
		this.prefix = prefix;
		this.suffix = suffix;
		this.root = root;
	}

}
