package com.eyaro.morphology;

import java.util.ArrayList;
import java.util.Hashtable;

import com.eyaro.morphology.bean.Name;
import com.eyaro.morphology.bean.PresentVerb;
import com.eyaro.morphology.bean.StopWord;
import com.eyaro.morphology.bean.PastVerb;
import com.eyaro.morphology.bean.Word;
import com.eyaro.morphology.bean.mo3gam.Mo3gamName;
import com.eyaro.morphology.bean.moshtak.MoshtakName;
import com.eyaro.morphology.bean.moshtak.MoshtakaVerb;
import com.eyaro.morphology.bean.tasreef.TasreefPastVerb;
import com.eyaro.morphology.bean.tasreef.TasreefPresentVerb;
import com.eyaro.morphology.util.CharacterUtil;
import com.eyaro.morphology.util.ExcelLoader;

public class Analyzer
{

	public static ArrayList<Word> release(Word word, ExcelLoader excel)
	{
		ArrayList<Word> variations = new ArrayList<Word>();

		Hashtable<String, Hashtable<String, ArrayList<String>>> htPrefixSuffix = excel.getHtPrefixSuffix();
		String wordString = word.getWord();
		// 1. Add the main word.
		variations.add(word);
		if (word.getWord().lastIndexOf("ت") == word.getWord().length() - 1)
		{
			Word newWord = new Word(word.getWord().substring(0, word.getWord().length() - 1) + "ة", word.getPrefix(), word.getSuffix(),
					word.getType());
			variations.add(newWord);
		}
		// 2. Check Prefixes
		ArrayList<String> possiblePrefix = new ArrayList<String>();
		String prefix = "";
		String suffix = "0";

		int countStart = 0;
		for (String ch : word.getChars())
		{
			prefix += ch;

			if (prefix.length() >= word.getChars().size() || !htPrefixSuffix.containsKey(prefix))
			{
				countStart++;
				continue;
			}
			Hashtable<String, ArrayList<String>> ps = htPrefixSuffix.get(prefix);

			for (String p : ps.keySet())
			{
				ArrayList<String> suffixes = ps.get(p);
				for (String s : suffixes)
				{
					String[] split = s.split(";");
					s = split[0];
					String type = split[1];
					String s2 = s.replaceAll("[^\\p{L}\\p{N}]", "");
					if (suffix.trim().equals(s2.trim()))
					{
						Word ww = new Word(wordString.substring(countStart + 1), p, suffix, type);
						variations.add(ww);
						// here
						if (ww.getWord().lastIndexOf("ت") == ww.getWord().length() - 1)
						{
							Word marbotaWord = new Word(ww.getWord().substring(0, ww.getWord().length() - 1) + "ة", ww.getPrefix(), ww.getSuffix(),
									ww.getType());
							variations.add(marbotaWord);
						}

					}
				}
			}
			possiblePrefix.add(prefix);
			countStart++;
		}

		// 3. Check Suffixes
		ArrayList<String> zeroSuffixes = htPrefixSuffix.get("0").get("0");
		suffix = "";
		ArrayList<String> revChars = word.getReverseChars();
		int countEnd = revChars.size() - 1;
		for (String revChar : revChars)
		{

			suffix = revChar + suffix;
			if (suffix.length() >= word.getChars().size())
			{
				break;
			}
			// check if the suffix can be existed with prefix 0 and if so get
			// its type and put it in the variations list
			for (String s : zeroSuffixes)
			{
				String[] split = s.split(";");
				s = split[0];
				String type = split[1];
				String s2 = s.replaceAll("[^\\p{L}\\p{N}]", "");
				if (suffix.trim().equals(s2.trim()))
				{
					String newWord = wordString.substring(0, wordString.length() - suffix.length());
					Word ww = new Word(newWord, "0", s, type);
					variations.add(ww);
					// here
					if (ww.getWord().lastIndexOf("ت") == ww.getWord().length() - 1)
					{
						Word marbotaWord = new Word(ww.getWord().substring(0, ww.getWord().length() - 1) + "ة", ww.getPrefix(), ww.getSuffix(),
								ww.getType());
						variations.add(marbotaWord);
					}
				}
			}
			// check if the suffix matches the possible prefixes obtained from
			// this word
			for (String pref : possiblePrefix)
			{
				if (pref.length() + suffix.length() >= wordString.length()) break;

				String newWord = wordString.substring(pref.length(), wordString.length() - suffix.length());

				Hashtable<String, ArrayList<String>> ps = htPrefixSuffix.get(pref);

				for (String p : ps.keySet())
				{
					ArrayList<String> suffixes = ps.get(p);
					for (String s : suffixes)
					{
						String[] split = s.split(";");
						s = split[0];
						String type = split[1];
						String s2 = s.replaceAll("[^\\p{L}\\p{N}]", "");
						if (suffix.trim().equals(s2.trim()))
						{
							Word ww = new Word(newWord, p, s, type);
							variations.add(ww);
							// here
							if (ww.getWord().lastIndexOf("ت") == ww.getWord().length() - 1)
							{
								Word marbotaWord = new Word(ww.getWord().substring(0, ww.getWord().length() - 1) + "ة", ww.getPrefix(),
										ww.getSuffix(), ww.getType());
								variations.add(marbotaWord);
							}
						}
					}
				}
			}
			countEnd--;
		}
		return variations;

	}

	public static ArrayList<Mo3gamName> searchInMo3gamNames(ArrayList<Word> filteredNames, ExcelLoader excel)
	{
		Hashtable<String, ArrayList<Mo3gamName>> htMo3gamNames = excel.getHtMo3gamNames();

		ArrayList<Mo3gamName> mo3gamNames = new ArrayList<Mo3gamName>();

		for (Word w : filteredNames)
		{
			if (w.getType().equals("0"))
			{
				continue;
			}
			String name = w.getWord().trim();
			if (htMo3gamNames.containsKey(name))
			{
				ArrayList<Mo3gamName> names = htMo3gamNames.get(name);
				for (Mo3gamName mo3 : names)
				{
					mo3.setBaseWord(w);
				}

				mo3gamNames.addAll(names);
			}
			for (String mn : htMo3gamNames.keySet())
			{
				ArrayList<Mo3gamName> mNames = htMo3gamNames.get(mn);
				for (Mo3gamName mname : mNames)
				{
					String gm = mname.getgM();
					gm = gm.replaceAll("[^\\p{L}\\p{N}]", "");
					if (name.trim().equals(gm))
					{
						mname.setBaseWord(w);
						mo3gamNames.add(mname);
					}
					
					String nasab = mname.getNasab_Mozakar_Marfoo3();
					nasab = nasab.replaceAll("[^\\p{L}\\p{N}]", "");
					if (name.trim().equals(nasab))
					{
						mname.setBaseWord(w);
						mo3gamNames.add(mname);
					}
					
					nasab = mname.getNasab_Mozakar_Magroor();
					nasab = nasab.replaceAll("[^\\p{L}\\p{N}]", "");
					if (name.trim().equals(nasab))
					{
						mname.setBaseWord(w);
						mo3gamNames.add(mname);
					}
					
					nasab = mname.getNasab_Mozakar_Mansoob();
					nasab = nasab.replaceAll("[^\\p{L}\\p{N}]", "");
					if (name.trim().equals(nasab))
					{
						mname.setBaseWord(w);
						mo3gamNames.add(mname);
					}
					
					nasab = mname.getNasab_Mozakar_Marfoo3_without_Tanween();
					nasab = nasab.replaceAll("[^\\p{L}\\p{N}]", "");
					if (name.trim().equals(nasab))
					{
						mname.setBaseWord(w);
						mo3gamNames.add(mname);
					}
					
					nasab = mname.getNasab_Mozakar_Magroor_without_Tanween();
					nasab = nasab.replaceAll("[^\\p{L}\\p{N}]", "");
					if (name.trim().equals(nasab))
					{
						mname.setBaseWord(w);
						mo3gamNames.add(mname);
					}
					
					nasab = mname.getNasab_Mozakar_Mansoob_without_Tanween();
					nasab = nasab.replaceAll("[^\\p{L}\\p{N}]", "");
					if (name.trim().equals(nasab))
					{
						mname.setBaseWord(w);
						mo3gamNames.add(mname);
					}
					
					nasab = mname.getNasab_Moaanath_Marfoo3();
					nasab = nasab.replaceAll("[^\\p{L}\\p{N}]", "");
					if (name.trim().equals(nasab))
					{
						mname.setBaseWord(w);
						mo3gamNames.add(mname);
					}
					
					nasab = mname.getNasab_Moaanath_Magroor();
					nasab = nasab.replaceAll("[^\\p{L}\\p{N}]", "");
					if (name.trim().equals(nasab))
					{
						mname.setBaseWord(w);
						mo3gamNames.add(mname);
					}
					
					nasab = mname.getNasab_Moaanath_Mansoob();
					nasab = nasab.replaceAll("[^\\p{L}\\p{N}]", "");
					if (name.trim().equals(nasab))
					{
						mname.setBaseWord(w);
						mo3gamNames.add(mname);
					}
					
					nasab = mname.getNasab_Moaanath_Marfoo3_without_Tanween();
					nasab = nasab.replaceAll("[^\\p{L}\\p{N}]", "");
					if (name.trim().equals(nasab))
					{
						mname.setBaseWord(w);
						mo3gamNames.add(mname);
					}
					
					nasab = mname.getNasab_Moaanath_Magroor_without_Tanween();
					nasab = nasab.replaceAll("[^\\p{L}\\p{N}]", "");
					if (name.trim().equals(nasab))
					{
						mname.setBaseWord(w);
						mo3gamNames.add(mname);
					}
					
					nasab = mname.getNasab_Moaanath_Mansoob_without_Tanween();
					nasab = nasab.replaceAll("[^\\p{L}\\p{N}]", "");
					if (name.trim().equals(nasab))
					{
						mname.setBaseWord(w);
						mo3gamNames.add(mname);
					}
					
					
					
				}
			}
		}
		return mo3gamNames;
	}

	public static ArrayList<StopWord> searchInStopWords(ArrayList<Word> filteredNames, ExcelLoader excel)
	{
		ArrayList<StopWord> stopWords = new ArrayList<StopWord>();
		Hashtable<String, ArrayList<StopWord>> htStopWords = excel.getHtStopWord();

		for (Word w : filteredNames)
		{
			String name = w.getWord().trim();
			if (htStopWords.containsKey(name))
			{
				ArrayList<StopWord> sWords = htStopWords.get(name);

				for (StopWord sw : sWords)
				{
					sw.setBaseWord(w);
				}
				stopWords.addAll(sWords);
			}
		}

		return stopWords;
	}

	public static ArrayList<Name> searchInNames(ArrayList<Word> words, ExcelLoader excel)
	{
		ArrayList<Name> names = new ArrayList<Name>();
		Hashtable<String, ArrayList<MoshtakName>> htMoshtakaNames = excel.getHtMoshtakaNames();
		Hashtable<String, ArrayList<MoshtakaVerb>> htMoshtakaVerbs = excel.getHtMoshtakaVerbs();

		for (Word w : words)
		{
			if ("1".equals(w.getType()) || "2".equals(w.getType()))
			{
				for (String wazn : w.getWazn())
				{
					if (htMoshtakaNames.containsKey(wazn))
					{
						ArrayList<MoshtakName> moshtakaNames = htMoshtakaNames.get(wazn);

						for (MoshtakName mName : moshtakaNames)
						{
							// String wSarf = mName.getWaznSarfy().trim();
							String wSarf = mName.getRule().trim();
							String wSaw = mName.getWaznSawty().trim();
							// String key = wSarf.replaceAll("[^\\p{L}\\p{N}]",
							// "") + " " + wSaw.replaceAll("[^\\p{L}\\p{N}]",
							// "");
							String key = wSarf + " " + wSaw;
							if (htMoshtakaVerbs.containsKey(key))
							{
								ArrayList<MoshtakaVerb> moshtakaVerbs = htMoshtakaVerbs.get(key);
								for (MoshtakaVerb mVerb : moshtakaVerbs)
								{
									String tarkeebName = tarkeeb(mVerb.getRoot(), wazn);
									if (w.getWord().equals(tarkeebName))
									{
										if (w.getPrefix().equals("الْ"))
										{
											if (mName.getWazn().indexOf("ٌ") > 0 || mName.getWazn().indexOf("ٍ") > 0)
											{
												break;
											}
										}
										Name name = new Name(tarkeeb(mVerb.getRoot(), mName.getWazn()), w.getPrefix(), w.getSuffix(), mVerb.getRoot());
										name.setmName(mName);
										name.setmVerb(mVerb);
										name.setBaseWord(w);
										names.add(name);
									}
								}

							}
						}

					}
				}
			}

		}

		return names;
	}

	public static ArrayList<PastVerb> searchInPastVerbs(ArrayList<Word> words, ExcelLoader excel)
	{
		ArrayList<PastVerb> verbs = new ArrayList<PastVerb>();
		Hashtable<String, ArrayList<TasreefPastVerb>> htTasreefPastVerbs = excel.getHtTasreefVerbsPast();
		Hashtable<String, ArrayList<MoshtakaVerb>> htMoshtakaVerbs = excel.getHtMoshtakaVerbs();

		for (Word w : words)
		{
			if ("0".equals(w.getType()) || "2".equals(w.getType()))
			{
				for (String wazn : w.getWazn())
				{
					if (htTasreefPastVerbs.containsKey(wazn))
					{
						ArrayList<TasreefPastVerb> pastVerbs = htTasreefPastVerbs.get(wazn);

						for (TasreefPastVerb pVerb : pastVerbs)
						{
							String[] prefixes = pVerb.getPrefix().split("-|–");
							String[] suffixes = pVerb.getSuffix().split("-|–");

							if (!matchPrefixSuffix(w.getPrefix(), w.getSuffix(), prefixes, suffixes))
							{
								continue;
							}

							String wSarf = pVerb.getWaznSarfy().trim();
							String wSaw = pVerb.getWaznSawty().trim();
							//String key = wSarf.replaceAll("[^\\p{L}\\p{N}]", "") + " " + wSaw.replaceAll("[^\\p{L}\\p{N}]", "");
							String key = wSarf + " " + wSaw;

							if (htMoshtakaVerbs.containsKey(key))
							{
								ArrayList<MoshtakaVerb> moshtakaVerbs = htMoshtakaVerbs.get(key);
								for (MoshtakaVerb mVerb : moshtakaVerbs)
								{
									String tarkeebName = tarkeeb(mVerb.getRoot(), wazn);
									if (w.getWord().equals(tarkeebName))
									{
										PastVerb verb = new PastVerb(tarkeeb(mVerb.getRoot(), pVerb.getWazn()), w.getPrefix(), w.getSuffix(),
												mVerb.getRoot());
										verb.setpVerb(pVerb);
										verb.setmVerb(mVerb);
										verb.setBaseWord(w);
										verbs.add(verb);
									}
								}

							}
						}

					}
				}
			}

		}

		return verbs;
	}

	public static ArrayList<PresentVerb> searchInPresentVerbs(ArrayList<Word> words, ExcelLoader excel)
	{
		return searchInPresentCommandVerbs(words, excel.getHtTasreefVerbsPresent(), excel);
	}

	public static ArrayList<PresentVerb> searchInCommandVerbs(ArrayList<Word> words, ExcelLoader excel)
	{
		return searchInPresentCommandVerbs(words, excel.getHtTasreefVerbsCommand(), excel);
	}
	
	private  static ArrayList<PresentVerb> searchInPresentCommandVerbs(ArrayList<Word> words, Hashtable<String, ArrayList<TasreefPresentVerb>> htTasreefVerbs, ExcelLoader excel)
	{
		ArrayList<PresentVerb> verbs = new ArrayList<PresentVerb>();
		Hashtable<String, ArrayList<MoshtakaVerb>> htMoshtakaVerbs = excel.getHtMoshtakaVerbs();

		for (Word w : words)
		{
			if ("0".equals(w.getType()) || "2".equals(w.getType()))
			{
				for (String wazn : w.getWazn())
				{
					if (htTasreefVerbs.containsKey(wazn))
					{
						ArrayList<TasreefPresentVerb> pastVerbs = htTasreefVerbs.get(wazn);

						for (TasreefPresentVerb pVerb : pastVerbs)
						{
							String[] prefixes = pVerb.getPrefix().split("-|–");
							String[] suffixes = pVerb.getSuffix().split("-|–");
							// TODO: Mohammed will check it in the data and update it.
//							if(wazn.startsWith("و") || Character.toString(wazn.charAt(1)).equals("و") || Character.toString(wazn.charAt(1)).equals("ي") || wazn.length() == 2 )
//							{
//								prefixes = new String[] {prefixes, "0"};
//							}
							
							if (!matchPrefixSuffix(w.getPrefix(), w.getSuffix(), prefixes, suffixes))
							{
								continue;
							}

							String wSarf = pVerb.getWaznSarfy().trim();
							String wSaw = pVerb.getWaznSawty().trim();
							//String key = wSarf.replaceAll("[^\\p{L}\\p{N}]", "") + " " + wSaw.replaceAll("[^\\p{L}\\p{N}]", "");
							 String key = wSarf + " " + wSaw;

							if (htMoshtakaVerbs.containsKey(key))
							{
								ArrayList<MoshtakaVerb> moshtakaVerbs = htMoshtakaVerbs.get(key);
								for (MoshtakaVerb mVerb : moshtakaVerbs)
								{
									String tarkeebName = tarkeeb(mVerb.getRoot(), wazn);
									if (w.getWord().equals(tarkeebName))
									{
										PresentVerb verb = new PresentVerb(tarkeeb(mVerb.getRoot(), pVerb.getWazn()), w.getPrefix(), w.getSuffix(),
												mVerb.getRoot());
										verb.setpVerb(pVerb);
										verb.setmVerb(mVerb);
										verb.setBaseWord(w);
										verbs.add(verb);
									}
								}

							}
						}

					}
				}
			}

		}

		return verbs;
		
	}
	
	private static boolean matchPrefixSuffix(String prefix, String suffix, String[] prefixes, String[] suffixes)
	{
		boolean prefixFound = false;
		boolean suffixFound = false;
		
		for(String p : prefixes)
		{
			//p = p.replaceAll("[^\\p{L}\\p{N}]", "");
			if(p.trim().equals(prefix.trim()))
			{
				prefixFound = true;
				break;
			}
		}
		
		for(String s : suffixes)
		{
			//s = s.replaceAll("[^\\p{L}\\p{N}]", "");
			if(s.trim().equals(suffix.trim()))
			{
				suffixFound = true;
				break;
			}
		}
		return prefixFound && suffixFound;
	}

	private static String tarkeeb(String root, String wazn)
	{
		if (CharacterUtil.getInstance().getWaznsHamazat().containsKey(wazn))
		{
			wazn = CharacterUtil.getInstance().getWaznsHamazat().get(wazn);
		}

		String tarkeebResult = "";
		String r1 = Character.toString(root.charAt(0));
		String r2 = Character.toString(root.charAt(1));
		String r3 = Character.toString(root.charAt(2));
		String r4 = r3;
		if (root.length() > 3)
		{
			r4 = Character.toString(root.charAt(3));
		}

		boolean lam = false;
		for (int i = 0; i < wazn.length(); i++)
		{
			String ch = Character.toString(wazn.charAt(i));

			if ("ف".equals(ch))
			{
				tarkeebResult += r1;
			}
			else if ("ع".equals(ch))
			{
				tarkeebResult += r2;
			}
			else if ("ل".equals(ch))
			{
				if (!lam)
				{
					tarkeebResult += r3;
					lam = true;
				}
				else
				{
					tarkeebResult += r4;
				}
			}
			else
			{
				tarkeebResult += ch;
			}
		}
		return tarkeebResult;
	}

}
