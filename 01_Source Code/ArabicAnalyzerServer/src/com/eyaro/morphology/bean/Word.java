package com.eyaro.morphology.bean;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;

import com.eyaro.morphology.util.CharacterUtil;

public class Word
{
	private String word;

	private String root;

	private String prefix = "0";

	private String suffix = "0";

	private ArrayList<String> wazn = new ArrayList<String>();

	private String type = "2"; // 0--> Verbs Only 1--> Names Only 2--> Both

	public Word(String word)
	{
		try
		{
			byte ptext[] = word.getBytes("ISO-8859-1");
			String value = new String(ptext, "UTF-8");

			String resultString = value.replaceAll("[^\\p{L}\\p{N}]", "");

			this.word = resultString;

			this.wazn = generateWazn();

		}
		catch (UnsupportedEncodingException e)
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	private ArrayList<String> generateWazn()
	{
		ArrayList<String> wazns = new ArrayList<String>();
		CharacterUtil util = CharacterUtil.getInstance();
		
		if ("".equals(this.word) || this.word == null) { return null; }

		if (this.word.length() == 1)
		{
			wazns.add("ف");
			wazns.add("ع");
			wazns.add("ل");
		}
		else if (this.word.length() == 2)
		{
			String firstChar = Character.toString(this.word.charAt(0));
			String secondChar = Character.toString(this.word.charAt(1));
			
			wazns.add(firstChar + secondChar);
			
			wazns.add(firstChar + "ف");
			wazns.add(firstChar + "ع");
			wazns.add(firstChar + "ل");
			
			wazns.add("ف" + secondChar);
			wazns.add("ع" + secondChar);
			
			
			
			wazns.add("فع");
			wazns.add("عل");
			wazns.add("فل");
				
		}
		else
		// more than 2 characters
		{
			for (int i = 0; i < this.word.length(); i++)
			{
				ArrayList<String> awzan = new ArrayList<String>();
				String baseWazn = "";
				// تنزيل ما قبل فعل
				for (int y = 0; y < i; y++)
				{
					String ch = Character.toString(word.charAt(y));
					baseWazn += ch;
				}
				// مقابلة فعل
				
				// 1. 3ella
				int fa3alIndex = 0;
				String wazn2 = baseWazn;
				for (int j = i; fa3alIndex < 3 && j < word.length(); j++)
				{
					String ch = Character.toString(word.charAt(j));
					if (util.getAl3elaChars().contains(ch))
					{
						wazn2 = wazn2 + ch;
					}
					else
					{
						wazn2 = wazn2 + util.getFa3al()[fa3alIndex];
						fa3alIndex++;
					}
				}
				awzan.add(wazn2);
				fa3alIndex = 0;
				wazn2 = baseWazn;
				for (int j = i; fa3alIndex < 3 && j < word.length(); j++)
				{
					String ch = Character.toString(word.charAt(j));
					if (util.getAl3elaChars().contains(ch))
					{
						wazn2 = wazn2 + ch;
						fa3alIndex++;
					}
					else
					{
						wazn2 = wazn2 + util.getFa3al()[fa3alIndex];
						fa3alIndex++;
					}
				}
				awzan.add(wazn2);

				// 2. Hamza
				fa3alIndex = 0;
				wazn2 = baseWazn;
				for (int j = i; fa3alIndex < 3 && j < word.length(); j++)
				{
					String ch = Character.toString(word.charAt(j));
					if (util.getHamazat().contains(ch))
					{
						wazn2 = wazn2 + ch;
					}
					else
					{
						wazn2 = wazn2 + util.getFa3al()[fa3alIndex];
						fa3alIndex++;
					}
				}
				awzan.add(wazn2);
				
				fa3alIndex = 0;
				wazn2 = baseWazn;
				for (int j = i; fa3alIndex < 3 && j < word.length(); j++)
				{
					String ch = Character.toString(word.charAt(j));
					if (util.getHamazat().contains(ch))
					{
						wazn2 = wazn2 + ch;
						fa3alIndex++;
					}
					else
					{
						wazn2 = wazn2 + util.getFa3al()[fa3alIndex];
						fa3alIndex++;
					}
				}
				awzan.add(wazn2);
				
				// 3. Okay 
				fa3alIndex = 0;
				wazn2 = baseWazn;
				for (int j = i; fa3alIndex < 3 && j < word.length(); j++)
				{
					String ch = Character.toString(word.charAt(j));
					if (util.getOkayChars().contains(ch))
					{
						wazn2 = wazn2 + ch;
					}
					else
					{
						wazn2 = wazn2 + util.getFa3al()[fa3alIndex];
						fa3alIndex++;
					}
				}
				awzan.add(wazn2);
				
				fa3alIndex = 0;
				wazn2 = baseWazn;
				for (int j = i; fa3alIndex < 3 && j < word.length(); j++)
				{
					String ch = Character.toString(word.charAt(j));
					if (util.getOkayChars().contains(ch))
					{
						wazn2 = wazn2 + ch;
						fa3alIndex++;
					}
					else
					{
						wazn2 = wazn2 + util.getFa3al()[fa3alIndex];
						fa3alIndex++;
					}
				}
				awzan.add(wazn2);
				
				// 4. nothing
				ArrayList<Integer> al3ella_Index = new ArrayList<Integer>();
				ArrayList<Integer> hamazat_Index = new ArrayList<Integer>();
				ArrayList<Integer> okay_Index =  new ArrayList<Integer>();;
				fa3alIndex = 0;
				wazn2 = baseWazn;
				for (int j = i; fa3alIndex < 3 && j < word.length(); j++)
				{
					String ch = Character.toString(word.charAt(j));
					if(util.getAl3elaChars().contains(ch))
					{
						al3ella_Index.add(new Integer(j));
					}
					else if(util.getHamazat().contains(ch))
					{
						hamazat_Index.add(new Integer(j));
					}
					else if(util.getOkayChars().contains(ch))
					{
						okay_Index.add(new Integer(j));
					}
						
					wazn2 = wazn2 + util.getFa3al()[fa3alIndex];
					fa3alIndex++;

				}
				awzan.add(wazn2);
				
				// here!!!
				
				for(Integer index : al3ella_Index)
				{
					String wazn3ella = wazn2.substring(0, index);
					// TODO: implement for all
					String wazn3ella2 = wazn2.substring(0, index);
					String wazn3ella3 = wazn2.substring(0, index);
					String wazn3ella4 = wazn2.substring(0, index);
					
					String ch =  Character.toString(word.charAt(index));
					wazn3ella+=ch;
					wazn3ella += wazn2.substring(index, wazn2.length()-1);
					awzan.add(wazn3ella);
					
					wazn3ella2+=ch; // variations with wazn 3ella TODO: implement for all variations
					wazn3ella3+=ch;
					wazn3ella4+=ch;
					for (int n = index+1; n < wazn2.length(); n++)
					{
						String ch2 = Character.toString(word.charAt(n));
						if(util.getHamazat().contains(ch2))
						{
							wazn3ella2 += ch2;
							wazn3ella3 += Character.toString(wazn2.charAt(n));
							wazn3ella4 += Character.toString(wazn2.charAt(n));
						}
						else if(util.getAl3elaChars().contains(ch2))
						{
							wazn3ella2 += Character.toString(wazn2.charAt(n));
							wazn3ella3 += ch2;
							wazn3ella4 += Character.toString(wazn2.charAt(n));
						}
						else if(util.getOkayChars().contains(ch2))
						{
							wazn3ella2 += Character.toString(wazn2.charAt(n));
							wazn3ella3 += Character.toString(wazn2.charAt(n));
							wazn3ella4 += ch2;
						}
						else
						{
							wazn3ella2 += Character.toString(wazn2.charAt(n));
							wazn3ella3 += Character.toString(wazn2.charAt(n));
							wazn3ella4 += Character.toString(wazn2.charAt(n));
						}
					}
					awzan.add(wazn3ella2);
					awzan.add(wazn3ella3);
					awzan.add(wazn3ella4);
				}
				/////////////////////////////////////////////////
				for(Integer index : hamazat_Index)
				{
					String waznHamza = wazn2.substring(0, index);
					
					String waznHamza2 = wazn2.substring(0, index);
					String waznHamza3 = wazn2.substring(0, index);
					String waznHamza4 = wazn2.substring(0, index);
					
					String ch =  Character.toString(word.charAt(index));
					waznHamza+=ch;
					waznHamza += wazn2.substring(index, wazn2.length()-1);
					
					awzan.add(waznHamza);
					
					waznHamza2+=ch; // variations with wazn 3ella TODO: implement for all variations
					waznHamza3+=ch;
					waznHamza4+=ch;
					
					for (int n = index+1; n < wazn2.length(); n++)
					{
						String ch2 = Character.toString(word.charAt(n));
						if(util.getHamazat().contains(ch2))
						{
							waznHamza2 += ch2;
							waznHamza3 += Character.toString(wazn2.charAt(n));
							waznHamza4 += Character.toString(wazn2.charAt(n));
						}
						else if(util.getAl3elaChars().contains(ch2))
						{
							waznHamza2 += Character.toString(wazn2.charAt(n));
							waznHamza3 += ch2;
							waznHamza4 += Character.toString(wazn2.charAt(n));
						}
						else if(util.getOkayChars().contains(ch2))
						{
							waznHamza2 += Character.toString(wazn2.charAt(n));
							waznHamza3 += Character.toString(wazn2.charAt(n));
							waznHamza4 += ch2;
						}
						else
						{
							waznHamza2 += Character.toString(wazn2.charAt(n));
							waznHamza3 += Character.toString(wazn2.charAt(n));
							waznHamza4 += Character.toString(wazn2.charAt(n));
						}
					}
					awzan.add(waznHamza2);
					awzan.add(waznHamza3);
					awzan.add(waznHamza4);
				}
				/////////////////////////////////////////////////////////////////
				// okay
				for(Integer index : okay_Index)
				{
					String waznOkay = wazn2.substring(0, index);
					
					String waznOkay2 = wazn2.substring(0, index);
					String waznOkay3 = wazn2.substring(0, index);
					String waznOkay4 = wazn2.substring(0, index);
					
					String ch =  Character.toString(word.charAt(index));
					waznOkay+=ch;
					waznOkay += wazn2.substring(index, wazn2.length()-1);
					
					awzan.add(waznOkay);
					
					waznOkay2+=ch; // variations with wazn 3ella TODO: implement for all variations
					waznOkay3+=ch;
					waznOkay4+=ch;
					
					for (int n = index+1; n < wazn2.length(); n++)
					{
						String ch2 = Character.toString(word.charAt(n));
						if(util.getHamazat().contains(ch2))
						{
							waznOkay2 += ch2;
							waznOkay3 += Character.toString(wazn2.charAt(n));
							waznOkay4 += Character.toString(wazn2.charAt(n));
						}
						else if(util.getAl3elaChars().contains(ch2))
						{
							waznOkay2 += Character.toString(wazn2.charAt(n));
							waznOkay3 += ch2;
							waznOkay4 += Character.toString(wazn2.charAt(n));
						}
						else if(util.getOkayChars().contains(ch2))
						{
							waznOkay2 += Character.toString(wazn2.charAt(n));
							waznOkay3 += Character.toString(wazn2.charAt(n));
							waznOkay4 += ch2;
						}
						else
						{
							waznOkay2 += Character.toString(wazn2.charAt(n));
							waznOkay3 += Character.toString(wazn2.charAt(n));
							waznOkay3 += Character.toString(wazn2.charAt(n));
						}
					}
					awzan.add(waznOkay2);
					awzan.add(waznOkay3);
					awzan.add(waznOkay4);
				}
				
				// 5. all
				fa3alIndex = 0;
				wazn2 = baseWazn;
				for (int j = i; fa3alIndex < 3 && j < word.length(); j++)
				{
					String ch = Character.toString(word.charAt(j));
					if (util.getHamazat().contains(ch) || util.getAl3elaChars().contains(ch) || util.getOkayChars().contains(ch))
					{
						wazn2 = wazn2 + ch;
					}
					else
					{
						wazn2 = wazn2 + util.getFa3al()[fa3alIndex];
						fa3alIndex++;
					}
				}
				awzan.add(wazn2);
				
				fa3alIndex = 0;
				wazn2 = baseWazn;
				for (int j = i; fa3alIndex < 3 && j < word.length(); j++)
				{
					String ch = Character.toString(word.charAt(j));
					if (util.getHamazat().contains(ch) || util.getAl3elaChars().contains(ch) || util.getOkayChars().contains(ch))
					{
						wazn2 = wazn2 + ch;
						fa3alIndex++;
					}
					else
					{
						wazn2 = wazn2 + util.getFa3al()[fa3alIndex];
						fa3alIndex++;
					}
				}
				awzan.add(wazn2);
				
				
				// تنزيل ما بعد فعل
				for (int k = 0; k < awzan.size(); k++)
				{
					String w = awzan.get(k);
					String w2 = w;
					String w3 = w;
					for (int x = (w.length()); x < this.word.length(); x++)
					{
						String ch = Character.toString(word.charAt(x));
						w2 += ch;
						w3 += "ل";
						if (util.getAl3elaChars().contains(ch) || util.getHamazat().contains(ch) || util.getOkayChars().contains(ch))
						{
							w += ch;
						}
						else
						{
							w += "ل";
						}
						awzan.set(k, w);
						awzan.add(w2);
						awzan.add(w3);
					}
				}
				for (String wzn : awzan)
				{
					if (!wazns.contains(wzn))
					{
						if(util.getHamazatWazns().containsKey(wzn))
						{
							wzn = util.getHamazatWazns().get(wzn);
						}
						wazns.add(wzn);
					}
				}

			}
		}
		return wazns;
	}

	public Word(String word, String prefix, String suffix, String type)
	{

		this.word = word;

		this.prefix = prefix;

		this.suffix = suffix;

		this.type = type;

		this.wazn = generateWazn();

	}

	public Word(String word, String prefix, String suffix, ArrayList<String> wazns)
	{

		this.word = word;

		this.prefix = prefix;

		this.suffix = suffix;

		this.wazn = wazns;

	}

	@Override
	public String toString()
	{
		return "Root: " + this.word + "; Prefix:" + this.prefix + "; Suffix:" + this.suffix;
	}

	public String getWord()
	{
		return word;
	}

	public void setWord(String word)
	{
		this.word = word;
		this.wazn = generateWazn();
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

	public ArrayList<String> getChars()
	{
		ArrayList<String> chars = new ArrayList<String>();

		for (int i = 0; i < this.word.length(); i++)
		{
			chars.add(Character.toString(this.word.charAt(i)));
		}
		return chars;

	}

	public ArrayList<String> getReverseChars()
	{
		ArrayList<String> chars = new ArrayList<String>();

		for (int i = this.word.length() - 1; i >= 0; i--)
		{
			chars.add(Character.toString(this.word.charAt(i)));
		}
		return chars;

	}

	public ArrayList<String> getWazn()
	{
		return wazn;
	}

	public String getType()
	{
		return type;
	}

	public void setType(String type)
	{
		this.type = type;
	}

}
