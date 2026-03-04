package com.eyaro.morphology.bean.mo3gam;

import java.util.ArrayList;

import com.eyaro.morphology.common.Constants;

public class Type 
{
	private boolean mozakar;
	private boolean th_K;
	private boolean th_G;
	private boolean name_gam3;
	private boolean gens_G;
	private boolean gens_F;
	
	
	
	public Type(boolean mozakar, boolean th_K, boolean th_G, boolean name_gam3,
			boolean gens_G, boolean gens_F) 
	{
		super();
		this.mozakar = mozakar;
		this.th_K = th_K;
		this.th_G = th_G;
		this.name_gam3 = name_gam3;
		this.gens_G = gens_G;
		this.gens_F = gens_F;
	}
	
	public ArrayList<String> getType()
	{
		ArrayList<String> types = new ArrayList<String>();
		if(isMozakar())
		{
			types.add(Constants.MO3GAM_TYPE_MOZAKAR);
		}
		if(isTh_K())
		{
			types.add(Constants.MO3GAM_TYPE_TH_K);
		}
		if(isTh_G())
		{
			types.add(Constants.MO3GAM_TYPE_TH_G);
		}
		if(isName_gam3())
		{
			types.add(Constants.MO3GAM_TYPE_NAME_GAM3);
		}
		if(isGens_G())
		{
			types.add(Constants.MO3GAM_TYPE_GENS_G);
		}
		if(isGens_F())
		{
			types.add(Constants.MO3GAM_TYPE_GENS_F);
		}
		return types;
	}
	
	public boolean isMozakar() {
		return mozakar;
	}
	public void setMozakar(boolean mozakar) {
		this.mozakar = mozakar;
	}
	public boolean isTh_K() {
		return th_K;
	}
	public void setTh_K(boolean th_K) {
		this.th_K = th_K;
	}
	public boolean isTh_G() {
		return th_G;
	}
	public void setTh_G(boolean th_G) {
		this.th_G = th_G;
	}
	public boolean isName_gam3() {
		return name_gam3;
	}
	public void setName_gam3(boolean name_gam3) {
		this.name_gam3 = name_gam3;
	}
	public boolean isGens_G() {
		return gens_G;
	}
	public void setGens_G(boolean gens_G) {
		this.gens_G = gens_G;
	}
	public boolean isGens_F() {
		return gens_F;
	}
	public void setGens_F(boolean gens_F) {
		this.gens_F = gens_F;
	}
	
	

}
