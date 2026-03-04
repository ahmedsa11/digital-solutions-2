package com.eyaro.morphology.bean;

import com.eyaro.morphology.bean.moshtak.MoshtakaVerb;
import com.eyaro.morphology.bean.tasreef.TasreefPresentVerb;

public class PresentVerb
{

	private String verb;

	private String prefix;

	private String suffix;

	private String root;
	
	private MoshtakaVerb mVerb;
	
	private TasreefPresentVerb pVerb;
	
	private Word baseWord;

	
	
	public PresentVerb(String verb, String prefix, String suffix, String root)
	{
		super();
		this.verb = verb;
		this.prefix = prefix;
		this.suffix = suffix;
		this.root = root;
	}

	public String getVerb()
	{
		return verb;
	}

	public void setVerb(String verb)
	{
		this.verb = verb;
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

	public TasreefPresentVerb getpVerb()
	{
		return pVerb;
	}

	public void setpVerb(TasreefPresentVerb pVerb)
	{
		this.pVerb = pVerb;
	}

	public Word getBaseWord()
	{
		return baseWord;
	}

	public void setBaseWord(Word baseWord)
	{
		this.baseWord = baseWord;
	}
	
	
}
