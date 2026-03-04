package com.eyaro.morphology.bean.moshtak;

public class MoshtakName
{
	private String wazn;

	private String state; // مفرد مذكر

	private String type; // اسْمُ الْفَاعِل

	private String haraka; // مرفوع

	private String babSarfy;

	private String waznSarfy;

	private String waznSawty;
	
	private String rule;

	public MoshtakName(String wazn, String state, String type, String haraka, String babSarfy, String waznSarfy, String waznSawty, String rule)
	{
		super();
		this.wazn = wazn;
		this.state = state;
		this.type = type;
		this.haraka = haraka;
		this.babSarfy = babSarfy;
		this.waznSarfy = waznSarfy;
		this.waznSawty = waznSawty;
		this.rule = rule;
	}

	public String getWazn()
	{
		return wazn;
	}

	public void setWazn(String wazn)
	{
		this.wazn = wazn;
	}

	public String getState()
	{
		return state;
	}

	public void setState(String state)
	{
		this.state = state;
	}

	public String getType()
	{
		return type;
	}

	public void setType(String type)
	{
		this.type = type;
	}

	public String getHaraka()
	{
		return haraka;
	}

	public void setHaraka(String haraka)
	{
		this.haraka = haraka;
	}

	public String getBabSarfy()
	{
		return babSarfy;
	}

	public void setBabSarfy(String babSarfy)
	{
		this.babSarfy = babSarfy;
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

	public String getRule()
	{
		return rule;
	}

	public void setRule(String rule)
	{
		this.rule = rule;
	}

}
