package com.eyaro.morphology.bean.mo3gam;

import java.util.ArrayList;

import com.eyaro.morphology.common.Constants;

public class OtherState 
{
	private boolean maksoor;
	private boolean mankoos;
	private boolean mamdood;
	
	
	
	public OtherState(boolean maksoor, boolean mankoos, boolean mamdood) {
		super();
		this.maksoor = maksoor;
		this.mankoos = mankoos;
		this.mamdood = mamdood;
	}
	public boolean isMaksoor() {
		return maksoor;
	}
	public void setMaksoor(boolean maksoor) {
		this.maksoor = maksoor;
	}
	public boolean isMankoos() {
		return mankoos;
	}
	public void setMankoos(boolean mankoos) {
		this.mankoos = mankoos;
	}
	public boolean isMamdood() {
		return mamdood;
	}
	public void setMamdood(boolean mamdood) {
		this.mamdood = mamdood;
	}
	public ArrayList<String> getOtherStates()
	{
		ArrayList<String> types = new ArrayList<String>();
		if(isMaksoor())
		{
			types.add(Constants.MO3GAM_OTHER_STATE_MAKSOR);
		}
		if(isMamdood())
		{
			types.add(Constants.MO3GAM_OTHER_STATE_MAMDOD);
		}
		if(isMankoos())
		{
			types.add(Constants.MO3GAM_OTHER_STATE_MANKOS);
		}
		
		return types;
	}
	

}
