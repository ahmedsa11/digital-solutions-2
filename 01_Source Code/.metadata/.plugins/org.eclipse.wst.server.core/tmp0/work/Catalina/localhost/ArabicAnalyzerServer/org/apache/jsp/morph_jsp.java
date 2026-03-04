package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import com.eyaro.morphology.Result;
import com.eyaro.morphology.bean.PresentVerb;
import com.eyaro.morphology.bean.PastVerb;
import com.eyaro.morphology.bean.Name;
import com.eyaro.morphology.bean.StopWord;
import com.eyaro.morphology.bean.mo3gam.Mo3gamName;
import java.util.ArrayList;
import java.lang.String;
import com.eyaro.morphology.bean.Word;

public final class morph_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List _jspx_dependants;

  private javax.el.ExpressionFactory _el_expressionfactory;
  private org.apache.AnnotationProcessor _jsp_annotationprocessor;

  public Object getDependants() {
    return _jspx_dependants;
  }

  public void _jspInit() {
    _el_expressionfactory = _jspxFactory.getJspApplicationContext(getServletConfig().getServletContext()).getExpressionFactory();
    _jsp_annotationprocessor = (org.apache.AnnotationProcessor) getServletConfig().getServletContext().getAttribute(org.apache.AnnotationProcessor.class.getName());
  }

  public void _jspDestroy() {
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;


    try {
      response.setContentType("text/html; charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;

      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("\r\n");
      out.write("<!DOCTYPE html PUBLIC \"-//W3C//DTD HTML 4.01 Transitional//EN\" \"http://www.w3.org/TR/html4/loose.dtd\">\r\n");
      out.write("<html dir=\"rtl\">\r\n");
      out.write("<head>\r\n");
      out.write("<meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">\r\n");
      out.write("\r\n");
      out.write("<title>Morphological Analyzer</title>\r\n");
      out.write("\r\n");
      out.write("<script language=\"JavaScript\">\r\n");
      out.write("counter = 0;\r\n");
      out.write("function VerifyData() {\r\n");
      out.write("\tcounter++;\r\n");
      out.write("\t//prevent multiple submission\r\n");
      out.write("\tif (counter > 1)\r\n");
      out.write("\t\treturn false;\t\r\n");
      out.write("\t// validate proteins_paste\r\n");
      out.write("\tif (document.analyzerForm.word.value.trim() == \"\" && document.analyzerForm.word.value == \"\")\r\n");
      out.write("\t{\r\n");
      out.write("\t\talert(\"من فضلك أدخل الكلمة...\");\r\n");
      out.write("\t\tcounter = 0;\r\n");
      out.write("\t\treturn false;\r\n");
      out.write("\t}\r\n");
      out.write("\treturn true;\r\n");
      out.write("}\r\n");
      out.write("</script>\r\n");
      out.write("</head>\r\n");
      out.write("<body>\r\n");
      out.write("\r\n");
      out.write("\t<DIV id=titlebar>\r\n");
      out.write("\t\t<H1>Morphological Analyzer...</H1>\r\n");
      out.write("\t</DIV>\r\n");
      out.write("\t<TABLE id=main cellSpacing=0>\r\n");
      out.write("\t\t<TBODY>\r\n");
      out.write("\t\t\t<TR>\r\n");
      out.write("\t\t\t\t<TD id=b2>\r\n");
      out.write("\t\t\t\t\t<DIV class=maintext>\r\n");
      out.write("\t\t\t\t\t\t<P>\r\n");
      out.write("\t\t\t\t\t\t<form name=\"analyzerForm\" action=\"Morph.do\"\tmethod=\"post\">\r\n");
      out.write("\t\t\t\t\t\t\t<b>أدخل الكلمة</b> <br>\r\n");
      out.write("\t\t\t\t\t\t\t<input size=\"64\" type=\"text\" name=\"word\" id=\"word\" autofocus>\t\t\t\t\t\t\t\t\r\n");
      out.write("\t\t\t\t\t\t\t<input type=\"submit\" name=\"submit\" tabindex=\"1\" value=\"Submit query\"\r\n");
      out.write("\t\t\t\t\t\t\t\t\t\t\t\tonClick=\"return VerifyData()\"> \r\n");
      out.write("\t\t\t\t\t\t\t <INPUT\tTYPE=\"reset\" VALUE=\"Reset fields\">\r\n");
      out.write("\t\t\t\t\t\t</form>\r\n");
      out.write("\t\t\t\t\t</DIV>\r\n");
      out.write("\t\t\t\t</TD>\r\n");
      out.write("\t\t\t\t<!-- INSERT CONTACT INFO: UNIT, PHONE, E-MAIL  -->\r\n");
      out.write("\t\t\t</TR>\r\n");
      out.write("\r\n");
      out.write("\t\t</TBODY>\r\n");
      out.write("\t</TABLE>\r\n");
      out.write("\t\r\n");
      out.write("\t<BR><BR>\r\n");
      out.write("\t<H1> نتيجة البحث</H1>\r\n");
      out.write("\t\t\r\n");
      out.write("\t");
 ArrayList<Result> words = (ArrayList<Result>) request.getAttribute("Results");
      out.write('\r');
      out.write('\n');
      out.write('	');
if(words != null){ 
      out.write("\r\n");
      out.write("\r\n");
      out.write("\t\r\n");
      out.write("\t<span id=\"LbLOutPut\" style=\"display: inline-block; font-size:xx-large; width: 100%;\">\r\n");
      out.write("\t\t<TABLE\talign=center id=MorphoTable border=4 cellPadding=0 cellSpacing=0 width=100% borderColor=\"#084888\">\r\n");
      out.write("\t\t\t<th>\r\n");
      out.write("\t\t\t\t<td><p align=center class=address><B>مسلسل</B></p></td>\r\n");
      out.write("\t\t\t\t<td><p align=center class=address><B>الكلمة</B></p></td>\r\n");
      out.write("\t\t\t\t<td><p align=center class=address><B>الجذر</B></p></td>\r\n");
      out.write("\t\t\t\t<td><p align=center class=address><B>السابقة</B></p></td>\r\n");
      out.write("\t\t\t\t<td><p align=center class=address><B>المشتق</B></p></td>\r\n");
      out.write("\t\t\t\t<td><p align=center class=address><B>اللاحقة</B></p></td>\r\n");
      out.write("\t\t\t\t<td><p align=center class=address><B>النوع</B></p></td>\r\n");
      out.write("\t\t\t\t<td><p align=center class=address><B>الوزن الصرفى</B></p></td>\r\n");
      out.write("\t\t\t\t<td><p align=center class=address><B>الوزن الصوتى</B></p></td>\r\n");
      out.write("\t\t\t</th>\r\n");
      out.write("\t\t\t");
for(Result r : words) { 
      out.write("\t\t\r\n");
      out.write("\t\t\t<tr>\r\n");
      out.write("\t\t\t\t<td></td>\r\n");
      out.write("\t\t\t\t<td><p align=center> <Label class=tableText NAME=Text6>");
      out.print(r.getNum());
      out.write("</Label></p></td>\r\n");
      out.write("\t\t\t\t<td><p align=center> <Label class=tableText NAME=Text6>");
      out.print(r.getWord());
      out.write("</Label></p></td>\r\n");
      out.write("\t\t\t\t<td><p align=center> <Label class=tableText NAME=Text6>");
      out.print(r.getRoot());
      out.write("</Label></p></td>\r\n");
      out.write("\t\t\t\t<td><p align=center> <Label class=tableText NAME=Text6>");
      out.print(r.getPrefix());
      out.write("</Label></p></td>\r\n");
      out.write("\t\t\t\t<td><p align=center> <Label class=tableText NAME=Text6>");
      out.print(r.getMoshtak());
      out.write("</Label></p></td>\r\n");
      out.write("\t\t\t\t<td><p align=center> <Label class=tableText NAME=Text6>");
      out.print(r.getSuffix());
      out.write("</Label></p></td>\r\n");
      out.write("\t\t\t\t<td><p align=center> <Label class=tableText NAME=Text6>");
      out.print(r.getType());
      out.write("</Label></p></td>\r\n");
      out.write("\t\t\t\t<td><p align=center> <Label class=tableText NAME=Text6>");
      out.print(r.getWaznSarfy());
      out.write("</Label></p></td>\r\n");
      out.write("\t\t\t\t<td><p align=center> <Label class=tableText NAME=Text6>");
      out.print(r.getWaznSawty());
      out.write("</Label></p></td>\r\n");
      out.write("\t\t\t</tr>\r\n");
      out.write("\t\t\t");
}
      out.write("\t\t\t\r\n");
      out.write("\t\t</table>\r\n");
      out.write("\t</span>\r\n");
      out.write("\r\n");
      out.write("\t");
} 
      out.write("\r\n");
      out.write("</body>\r\n");
      out.write("</html>");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          try { out.clearBuffer(); } catch (java.io.IOException e) {}
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else log(t.getMessage(), t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
