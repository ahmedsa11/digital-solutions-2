package com.eyaro.morphology.bean.tasreef;

public class TasreefPastVerb
{
	private String wazn;

	private String prefix;

	private String suffix;

	private String verbType;

	private String waznSarfy;

	private String waznSawty;

	private String verbState;

	public TasreefPastVerb(String wazn, String prefix, String suffix, String verbType, String waznSarfy, String waznSawty, String verbState)
	{
		super();
		this.wazn = wazn;
		this.prefix = prefix;
		this.suffix = suffix;
		this.verbType = verbType;
		this.waznSarfy = waznSarfy;
		this.waznSawty = waznSawty;
		this.verbState = verbState;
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

	public String getVerbType()
	{
		return verbType;
	}

	public void setVerbType(String verbType)
	{
		this.verbType = verbType;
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

	public String getVerbState()
	{
		return verbState;
	}

	public void setVerbState(String verbState)
	{
		this.verbState = verbState;
	}

	public String getWazn()
	{
		return wazn;
	}

	public void setWazn(String wazn)
	{
		this.wazn = wazn;
	}

}
