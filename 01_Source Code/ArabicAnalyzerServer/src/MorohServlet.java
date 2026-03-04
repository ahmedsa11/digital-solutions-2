

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.eyaro.morphology.Analyzer;
import com.eyaro.morphology.Result;
import com.eyaro.morphology.bean.Name;
import com.eyaro.morphology.bean.PastVerb;
import com.eyaro.morphology.bean.PresentVerb;
import com.eyaro.morphology.bean.StopWord;
import com.eyaro.morphology.bean.Word;
import com.eyaro.morphology.bean.mo3gam.Mo3gamName;
import com.eyaro.morphology.util.ExcelLoader;

/**
 * Servlet implementation class MorohServlet
 */
public class MorohServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public MorohServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		String wordString = request.getParameter("word");
		// String workingDirectory = getServletContext().getRealPath("/WEB-INF")
		// + "\\" + "MorphFiles\\";
		String workingDirectory = getServletContext().getRealPath("/WEB-INF") + "//" + "MorphFiles//";
		ExcelLoader excel = ExcelLoader.getInstance(workingDirectory);

		ArrayList<Result> results = new ArrayList<Result>();
		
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

		// 2. Search in Mo3gam Names
		ArrayList<Mo3gamName> mo3gamNames = Analyzer.searchInMo3gamNames(words, excel);
		int index = 1;
		for(Mo3gamName m : mo3gamNames)
		{
			Result r = new Result(index, m.getBaseWord().getWord(), m.getRoot(), m.getBaseWord().getPrefix(), m.getBaseWord().getSuffix(),
					m.getName(), "اسم معجم", m.getWazn_Sarfy(), m.getWazn_Sawty());
			
			if(!results.contains(r))
			{
				results.add(r);
				index++;
			}
		}
		mo3gamNames = null;
		// 3. Search In Stop Words
		ArrayList<StopWord> stopWords = Analyzer.searchInStopWords(words, excel);
		for(StopWord s : stopWords)
		{
			Result r = new Result(index, s.getBaseWord().getWord(), s.getRoot(), s.getBaseWord().getPrefix(), s.getBaseWord().getSuffix(),
					s.getWord(), "اسم مهمل", "", "" );
			
			if(!results.contains(r))
			{
				results.add(r);
				index++;
			}
		}
		stopWords = null;
		// 4. Search In Moshtaka Names
		ArrayList<Name> names = Analyzer.searchInNames(words, excel);
		for(Name n : names)
		{
			Result r = new Result(index, n.getBaseWord().getWord(), n.getRoot(), n.getBaseWord().getPrefix(), n.getBaseWord().getSuffix(),
					n.getName(), "اسم <br>"+ n.getmName().getState() + "   " + n.getmName().getType(), n.getmName().getWaznSarfy(), n.getmName().getWaznSawty());
			
			if(!results.contains(r))
			{
				results.add(r);
				index++;
			}
		}
		names = null;
		// 4.1 Search In Moshtaka Verbs (Past)
		ArrayList<PastVerb> pastVerbs = Analyzer.searchInPastVerbs(words, excel);
		for(PastVerb pv : pastVerbs)
		{
			Result r = new Result(index, pv.getBaseWord().getWord(), pv.getRoot(), pv.getBaseWord().getPrefix(), pv.getBaseWord().getSuffix(),
					pv.getVerb(), "فعل ماضى<br>"+ pv.getpVerb().getVerbState() + "   " + pv.getpVerb().getVerbType(), pv.getpVerb().getWaznSarfy(), pv.getpVerb().getWaznSawty());
			
			if(!results.contains(r))
			{
				results.add(r);
				index++;
			}
		}
		pastVerbs = null;
		// 4.2 Search In Moshtaka Verbs (Present)
		ArrayList<PresentVerb> presentVerbs = Analyzer.searchInPresentVerbs(words, excel);
		for(PresentVerb presV : presentVerbs)
		{
			Result r = new Result(index, presV.getBaseWord().getWord(), presV.getRoot(), presV.getBaseWord().getPrefix(), presV.getBaseWord().getSuffix(),
					presV.getVerb(), "فعل مضارع<br>"+ presV.getpVerb().getVerbType(), presV.getpVerb().getWaznSarfy(), presV.getpVerb().getWaznSawty());
			
			if(!results.contains(r))
			{
				results.add(r);
				index++;
			}
		}
		presentVerbs = null;
		// 4.3 Search In Moshtaka Verbs (Order)
		ArrayList<PresentVerb> commandVerbs = Analyzer.searchInCommandVerbs(words, excel);
		for(PresentVerb cv : commandVerbs)
		{
			Result r = new Result(index, cv.getBaseWord().getWord(), cv.getRoot(), cv.getBaseWord().getPrefix(), cv.getBaseWord().getSuffix(),
					cv.getVerb(), "فعل أمر<br>"+ cv.getpVerb().getVerbType(), cv.getpVerb().getWaznSarfy(), cv.getpVerb().getWaznSawty());
			
			if(!results.contains(r))
			{
				results.add(r);
				index++;
			}
		}
		commandVerbs = null;
		request.setAttribute("Results", results);
		RequestDispatcher view = request.getRequestDispatcher("morph.jsp");
		view.forward(request, response);

		
	}

}
