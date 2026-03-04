package com.eyaro.morphology.bean;

public class StopWord
{
	private String word;

	private String root;

	private String mohmal;
	
	private Word baseWord;

	public StopWord(String word, String root, String mohmal)
	{
		super();
		this.word = word;
		this.root = root;
		this.mohmal = mohmal;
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

	public String getMohmal()
	{
		return mohmal;
	}

	public void setMohmal(String mohmal)
	{
		this.mohmal = mohmal;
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
