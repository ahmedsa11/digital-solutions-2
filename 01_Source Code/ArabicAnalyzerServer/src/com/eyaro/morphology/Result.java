package com.eyaro.morphology;

public class Result
{
	private int num;
	private String word;
	private String root;
	private String prefix;
	private String suffix;
	private String moshtak;
	private String type;
	private String waznSarfy;
	private String waznSawty;
	public int getNum()
	{
		return num;
	}
	public void setNum(int num)
	{
		this.num = num;
	}
	public String getWord()
	{
		return word;
	}
	public void setWord(String word)
	{
		this.word = word;
	}
	public String getRoot()
	{
		return root;
	}
	public void setRoot(String root)
	{
		this.root = root;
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
	public String getMoshtak()
	{
		return moshtak;
	}
	public void setMoshtak(String moshtak)
	{
		this.moshtak = moshtak;
	}
	public String getType()
	{
		return type;
	}
	public void setType(String type)
	{
		this.type = type;
	}
	public String getWaznSarfy()
	{
		return waznSarfy;
	}
	public void setWaznSarfy(String waznSarfy)
	{
		this.waznSarfy = waznSarfy;
	}
	public String getWaznSawty()
	{
		return waznSawty;
	}
	public void setWaznSawty(String waznSawty)
	{
		this.waznSawty = waznSawty;
	}
	public Result(int num, String word, String root, String prefix, String suffix, String moshtak, String type, String waznSarfy, String waznSawty)
	{
		super();
		this.num = num;
		this.word = word;
		this.root = root;
		this.prefix = prefix;
		this.suffix = suffix;
		this.moshtak = moshtak;
		this.type = type;
		this.waznSarfy = waznSarfy;
		this.waznSawty = waznSawty;
	}
	
	@Override
	public boolean equals(Object obj)
	{
		Result objResult = (Result) obj;
		return (this.word.equals(objResult.getWord()) && this.root.equals(objResult.getRoot()) && this.prefix.equals(objResult.getPrefix())
				&& this.suffix.equals(objResult.getSuffix()) && this.moshtak.equals(objResult.getMoshtak()) && this.type.equals(objResult.getType()));
		
	}

}
