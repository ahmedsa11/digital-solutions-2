package com.eyaro.morphology.bean.mo3gam;

import java.util.ArrayList;

import com.eyaro.morphology.common.Constants;

public class Number 
{
	private boolean mofrad;
	private boolean mothana;
	private boolean g_Mozakar;
	private boolean mol7ak_G_Mozakar;
	private boolean g_Moaanath;
	private boolean g_Takseer;
	public Number(boolean mofrad, boolean mothana, boolean g_Mozakar,
			boolean mol7ak_G_Mozakar, boolean g_Moaanath, boolean g_Takseer) {
		super();
		this.mofrad = mofrad;
		this.mothana = mothana;
		this.g_Mozakar = g_Mozakar;
		this.mol7ak_G_Mozakar = mol7ak_G_Mozakar;
		this.g_Moaanath = g_Moaanath;
		this.g_Takseer = g_Takseer;
	}
	public boolean isMofrad() {
		return mofrad;
	}
	public void setMofrad(boolean mofrad) {
		this.mofrad = mofrad;
	}
	public boolean isMothana() {
		return mothana;
	}
	public void setMothana(boolean mothana) {
		this.mothana = mothana;
	}
	public boolean isG_Mozakar() {
		return g_Mozakar;
	}
	public void setG_Mozakar(boolean g_Mozakar) {
		this.g_Mozakar = g_Mozakar;
	}
	public boolean isMol7ak_G_Mozakar() {
		return mol7ak_G_Mozakar;
	}
	public void setMol7ak_G_Mozakar(boolean mol7ak_G_Mozakar) {
		this.mol7ak_G_Mozakar = mol7ak_G_Mozakar;
	}
	public boolean isG_Moaanath() {
		return g_Moaanath;
	}
	public void setG_Moaanath(boolean g_Moaanath) {
		this.g_Moaanath = g_Moaanath;
	}
	public boolean isG_Takseer() {
		return g_Takseer;
	}
	public void setG_Takseer(boolean g_Takseer) {
		this.g_Takseer = g_Takseer;
	}
	
	public ArrayList<String> getNumber()
	{
		ArrayList<String> numbers = new ArrayList<String>();
		
		if(isMofrad())
		{
			numbers.add(Constants.MO3GAM_NUMBER_MOFRAD);
		}
		if(isMothana())
		{
			numbers.add(Constants.MO3GAM_NUMBER_MOTHANA);
		}
		if(isG_Mozakar())
		{
			numbers.add(Constants.MO3GAM_NUMBER_G_MOZAKAR);
		}
		if(isMol7ak_G_Mozakar())
		{
			numbers.add(Constants.MO3GAM_NUMBER_MOL7AK_G_MOZAKAR);
		}
		if(isG_Moaanath())
		{
			numbers.add(Constants.MO3GAM_NUMBER_G_MOAANATH);
		}
		if(isG_Takseer())
		{
			numbers.add(Constants.MO3GAM_NUMBER_G_TAKSEER);
		}
		
		return numbers;
	}

}

