import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.eyaro.morphology.Analyzer;
import com.eyaro.morphology.bean.Name;
import com.eyaro.morphology.bean.PresentVerb;
import com.eyaro.morphology.bean.StopWord;
import com.eyaro.morphology.bean.PastVerb;
import com.eyaro.morphology.bean.Word;
import com.eyaro.morphology.bean.mo3gam.Mo3gamName;
import com.eyaro.morphology.bean.tasreef.TasreefPastVerb;
import com.eyaro.morphology.util.ExcelLoader;

/**
 * Servlet implementation class AnalyzerServlet
 */
public class AnalyzerServlet extends HttpServlet
{
	private static final long serialVersionUID = 1L;

	/**
	 * Default constructor.
	 */
	public AnalyzerServlet()
	{
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		String wordString = request.getParameter("word");
		//String workingDirectory = getServletContext().getRealPath("/WEB-INF") + "\\" + "MorphFiles\\";
		String workingDirectory = getServletContext().getRealPath("/WEB-INF") + "//" + "MorphFiles//";
		ExcelLoader excel = ExcelLoader.getInstance(workingDirectory);
		
		// 1. Release word and get variations
		ArrayList<Word> words = new ArrayList<Word>();
		Word newWord = new Word(wordString);
		words = Analyzer.release(newWord, excel);
		
		if (newWord.getWord().indexOf("آ") >= 0)
		{
			Word word1 = new Word(wordString);
			Word word2 = new Word(wordString);
			
			word1.setWord(word1.getWord().replaceAll("آ", "أأ"));
			words.addAll(Analyzer.release(word1, excel));

			word2.setWord(word2.getWord().replaceAll("آ", "أا"));
			words.addAll(Analyzer.release(word2, excel));
		}
		
		words = executeRules(words);
		
		request.setAttribute("Variations", words);
		
		
		// 2. Search in Mo3gam Names
		ArrayList<Mo3gamName> mo3gamNames = Analyzer.searchInMo3gamNames(words, excel);
		request.setAttribute("Mo3gamNames", mo3gamNames);
		
		// 3. Search In Stop Words
		ArrayList<StopWord> stopWords = Analyzer.searchInStopWords(words, excel);
		request.setAttribute("StopWords", stopWords);
		
		// 4. Search In Moshtaka Names
		ArrayList<Name> names = Analyzer.searchInNames(words, excel);
		request.setAttribute("Names", names);
		
		// 4.1 Search In Moshtaka Verbs (Past)
		ArrayList<PastVerb> pastVerbs = Analyzer.searchInPastVerbs(words, excel);
		request.setAttribute("PastVerbs", pastVerbs);
		
		// 4.2 Search In Moshtaka Verbs (Present)
		ArrayList<PresentVerb> presentVerbs = Analyzer.searchInPresentVerbs(words, excel);
		request.setAttribute("PresentVerbs", presentVerbs);
		
		// 4.3 Search In Moshtaka Verbs (Order)
		ArrayList<PresentVerb> commandVerbs = Analyzer.searchInCommandVerbs(words, excel);
		request.setAttribute("CommandVerbs", commandVerbs);

		RequestDispatcher view = request.getRequestDispatcher("analyzer.jsp");
		view.forward(request, response);
	}

	private ArrayList<Word> executeRules(ArrayList<Word> words)
	{
		String HAMZA = "ء";
		String HAMZA_ALEF = "أ";
		String HAMZA_WAW = "ؤ";
		String HAMZA_YAA = "ئ";
		String HAMZA_MAD = "آ";
		
		String ALEF = "ا";
		String ALEF_LAYENA = "ى";
		
		String YAA = "ي";
		String YAA_FAT7A = "يَ";
		String YAA_SHADA_FAT7a = "يَّ";
		String YAA_SHADA_KASRA= "يِّ";
		String YAA_SHADA_DMMA="يُّ";
		String YAA_SHADA_TANWEEN_DAMMA = "يٌّ";
		String YAA_SHADA_TANWEEN_FAT7A = "يًّا";
		String YAA_SHADA_TANWEEN_KASRA = "يٍّ";
		//==============================================
		
		String YAA_THEN_HAMZA = "يء";
		String ALEF_THEN_HAMZA = "اء";
		String ALEF_THEN_HAMZA_WAW = "اؤ";
		String ALEF_THEN_HAMZA_YAA = "ائ";
		
		ArrayList<Word> newWords = new ArrayList<Word>();
		
		for (Word w : words)
		{
			boolean suffix_starts_with_yaa_shada = w.getSuffix().startsWith(YAA_SHADA_DMMA) || w.getSuffix().startsWith(YAA_SHADA_KASRA) || w.getSuffix().startsWith(YAA_SHADA_FAT7a); 
			
			boolean suffix_equals_yaa = w.getSuffix().equals(YAA_SHADA_FAT7a) || w.getSuffix().equals(YAA_SHADA_KASRA) || w.getSuffix().equals(YAA_SHADA_DMMA)
					|| 	w.getSuffix().equals(YAA) || w.getSuffix().equals(YAA_FAT7A)  || w.getSuffix().equals(YAA_SHADA_TANWEEN_DAMMA) || w.getSuffix().equals(YAA_SHADA_TANWEEN_FAT7A) || w.getSuffix().equals(YAA_SHADA_TANWEEN_KASRA);					
			boolean suffix_equals_zero = w.getSuffix().equals("0");
			
			// Rule #2
			if (w.getWord().endsWith(YAA_THEN_HAMZA) && !suffix_equals_zero)
			{
				w.setWord(w.getWord().substring(0, w.getWord().length() - 1) + HAMZA_YAA);
				newWords.add(w);
			}
			// Rule #3
			else if ((w.getWord().endsWith(ALEF_THEN_HAMZA_WAW) || w.getWord().endsWith(ALEF_THEN_HAMZA) || w.getWord().endsWith(ALEF_THEN_HAMZA_YAA)) && !suffix_equals_zero && !suffix_equals_yaa && !suffix_starts_with_yaa_shada)
			{
				w.setWord(w.getWord().substring(0, w.getWord().length() - 1) + HAMZA);
				newWords.add(w);
			}
			else if((w.getWord().endsWith(ALEF_THEN_HAMZA_WAW) || w.getWord().endsWith(ALEF_THEN_HAMZA_YAA)) && suffix_equals_zero )
			{
				//don't Analyze
				continue;
			}
			else if(w.getWord().endsWith(ALEF_THEN_HAMZA_YAA) && suffix_equals_yaa && suffix_starts_with_yaa_shada)
			{
				w.setWord(w.getWord().substring(0, w.getWord().length() - 1) + HAMZA);
				newWords.add(w);
			}
			else if(w.getWord().endsWith(ALEF_THEN_HAMZA) || w.getWord().endsWith(ALEF_THEN_HAMZA_WAW) || w.getWord().endsWith(ALEF_THEN_HAMZA_YAA))
			{
				// don't analyze
				continue;
			}
			// Rule #4
			
			// Rule #6
			else if(w.getWord().endsWith(HAMZA_WAW) && suffix_equals_yaa && suffix_starts_with_yaa_shada) 
			{
				w.setWord(w.getWord().substring(0, w.getWord().length() - 1) + HAMZA_YAA);
				newWords.add(w);
			}
			else
			{
				newWords.add(w);
			}
		}

		return newWords;
	}

}
