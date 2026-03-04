package com.eyaro.morphology.bean.tasreef;

public class TasreefPresentVerb
{
	private String wazn;

	private String prefix;

	private String suffix;

	private String haraka;

	private String verbType;

	private String waznSarfy;

	private String waznSawty;

	private String dameer1;

	private String dameer2;

	private String dameer3;

	public TasreefPresentVerb(String wazn, String prefix, String suffix, String haraka, String verbType, String waznSarfy, String waznSawty,
			String dameer1, String dameer2, String dameer3)
	{
		super();
		this.wazn = wazn;
		this.prefix = prefix;
		this.suffix = suffix;
		this.haraka = haraka;
		this.verbType = verbType;
		this.waznSarfy = waznSarfy;
		this.waznSawty = waznSawty;
		this.dameer1 = dameer1;
		this.dameer2 = dameer2;
		this.dameer3 = dameer3;
	}

	public String getWazn()
	{
		return wazn;
	}

	public void setWazn(String wazn)
	{
		this.wazn = wazn;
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

	public String getHaraka()
	{
		return haraka;
	}

	public void setHaraka(String haraka)
	{
		this.haraka = haraka;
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

	public String getDameer1()
	{
		return dameer1;
	}

	public void setDameer1(String dameer1)
	{
		this.dameer1 = dameer1;
	}

	public String getDameer2()
	{
		return dameer2;
	}

	public void setDameer2(String dameer2)
	{
		this.dameer2 = dameer2;
	}

	public String getDameer3()
	{
		return dameer3;
	}

	public void setDameer3(String dameer3)
	{
		this.dameer3 = dameer3;
	}

}
