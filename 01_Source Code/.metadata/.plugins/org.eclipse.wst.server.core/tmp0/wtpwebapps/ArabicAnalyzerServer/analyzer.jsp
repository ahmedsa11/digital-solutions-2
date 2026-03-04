<%@page import="com.eyaro.morphology.bean.PresentVerb"%>
<%@page import="com.eyaro.morphology.bean.PastVerb"%>
<%@page import="com.eyaro.morphology.bean.Name"%>
<%@page import="com.eyaro.morphology.bean.StopWord"%>
<%@page import="com.eyaro.morphology.bean.mo3gam.Mo3gamName"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.lang.String"%>
<%@page import="com.eyaro.morphology.bean.Word"%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html dir="rtl">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">

<title>Morphological Analyzer</title>

<script language="JavaScript">
counter = 0;
function VerifyData() {
	counter++;
	//prevent multiple submission
	if (counter > 1)
		return false;	
	// validate proteins_paste
	if (document.analyzerForm.word.value.trim() == "" && document.analyzerForm.word.value == "")
	{
		alert("من فضلك أدخل الكلمة...");
		counter = 0;
		return false;
	}
	return true;
}
</script>
</head>
<body>

	<DIV id=titlebar>
		<H1>Morphological Analyzer...</H1>
	</DIV>
	<TABLE id=main cellSpacing=0>
		<TBODY>
			<TR>
				<TD id=b2>
					<DIV class=maintext>
						<P>
						<form name="analyzerForm" action="Analyzer.do"	method="post">
							<b>أدخل الكلمة</b> <br>
							<input size="64" type="text" name="word" id="word">								
							<input type="submit" name="submit" tabindex="1" value="Submit query"
												onClick="return VerifyData()"> 
							 <INPUT	TYPE="reset" VALUE="Reset fields">
						</form>
					</DIV>
				</TD>
				<!-- INSERT CONTACT INFO: UNIT, PHONE, E-MAIL  -->
			</TR>

		</TBODY>
	</TABLE>
	
	<BR><BR>
	<H1> المرحلة الأولى: تجريد الكلمة من السوابق و اللواحق الممكنة</H1>
		
	<% ArrayList<Word> words = (ArrayList<Word>) request.getAttribute("Variations");%>
	<%if(words != null){ %>

	
	<span id="LbLOutPut" style="display: inline-block; font-size: Large; width: 100%;">
		<TABLE	align=center id=MorphoTable border=2 cellPadding=0 cellSpacing=0 width=100% borderColor="#084888">
			<th>
				<td><p align=center class=address><B>السابقة</B></p></td>
				<td><p align=center class=address><B>الكلمة</B></p></td>
				<td><p align=center class=address><B>الوزن</B></p></td>
				<td><p align=center class=address><B>اللاحقة</B></p></td>
				<td><p align=center class=address><B>النوع</B></p></td>
			</th>
			<%for(Word word : words) { %>		
			<%if(word == null || word.getWord() == null || "".equals(word.getWord()) || word.getWazn() == null) 
				{
					continue;	
				}
			%>
			<tr>
				<td></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=word.getPrefix()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=word.getWord()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6>
					<% for(String w : word.getWazn()) { %>
					<%=w%> <BR>
					<%} %>
				</Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=word.getSuffix()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=word.getType()%></Label></p></td>
						
			</tr>
			<%}%>			
		</table>
	</span>

	<%} %>
	
	<H1>المرحلة الثانية: البحث فى الأسماء المعجمية</H1>
	<% ArrayList<Mo3gamName> mo3gamNames = (ArrayList<Mo3gamName>) request.getAttribute("Mo3gamNames");%>
	<%if (mo3gamNames != null) { %>
	
	<span id="LbLOutPut" style="display: inline-block; font-size: Large; width: 100%;">
		<TABLE	align=center id=MorphoTable border=2 cellPadding=0 cellSpacing=0 width=100% borderColor="#084888">
			<th>
				<td><p align=center class=address><B>السابقة</B></p></td>
				<td><p align=center class=address><B>الاسم</B></p></td>
				<td><p align=center class=address><B>اللاحقة</B></p></td>
				
				<td><p align=center class=address><B>الجذر</B></p></td>
				<td><p align=center class=address><B>الوزن الصرفي</B></p></td>
				<td><p align=center class=address><B>الوزن الصوتي</B></p></td>
				
				<td><p align=center class=address><B>النوع</B></p></td>
				<td><p align=center class=address><B>حالة الآخر</B></p></td>
				<td><p align=center class=address><B>العدد</B></p></td>
				<td><p align=center class=address><B>جمع المعجم الوسيط</B></p></td>
				<td><p align=center class=address><B>الوزن الصرفي</B></p></td>
				<td><p align=center class=address><B>الوزن الصوتي</B></p></td>
				<td><p align=center class=address><B>جمع الجمع</B></p></td>
				<td><p align=center class=address><B>الوزن الصرفي لجمع الجمع</B></p></td>
				<td><p align=center class=address><B>الوزن الصوتي لجمع الجمع</B></p></td>
				
				<td><p align=center class=address><B>النسب المذكر المرفوع</B></p></td>
				<td><p align=center class=address><B>النسب المذكر المجرور</B></p></td>
				<td><p align=center class=address><B>النسب المذكر المنصوب</B></p></td>
				<td><p align=center class=address><B>النسب المذكر المرفوع بلا تنوين</B></p></td>
				<td><p align=center class=address><B>النسب المذكر المجرور بلا تنوين</B></p></td>
				<td><p align=center class=address><B>النسب المذكر المنصوب بلا تنوين</B></p></td>
				<td><p align=center class=address><B>النسب المؤنث المرفوع</B></p></td>
				<td><p align=center class=address><B>النسب المؤنث المجرور</B></p></td>
				<td><p align=center class=address><B>النسب المؤنث المنصوب</B></p></td>
				<td><p align=center class=address><B>النسب المؤنث المرفوع بلا تنوين</B></p></td>
				<td><p align=center class=address><B>النسب المؤنث المجرور بلا تنوين</B></p></td>
				<td><p align=center class=address><B>النسب المؤنث المنصوب بلا تنوين</B></p></td>
				
			</th>
			<%for(Mo3gamName mo3Name : mo3gamNames) { %>		
			<tr>
				<td></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=mo3Name.getBaseWord().getPrefix()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=mo3Name.getName()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=mo3Name.getBaseWord().getSuffix()%></Label></p></td>
				
				<td><p align=center> <Label class=tableText NAME=Text6><%=mo3Name.getRoot()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=mo3Name.getWazn_Sarfy()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=mo3Name.getWazn_Sawty()%></Label></p></td>
				
				<td><p align=center> <Label class=tableText NAME=Text6>
					<% for(String n : mo3Name.getType().getType()) { %>
					<%=n%> <BR>
					<%} %>
				</Label></p></td>
				
				<td><p align=center> <Label class=tableText NAME=Text6>
					<% for(String o : mo3Name.getOtherState().getOtherStates()) { %>
					<%=o%> <BR>
					<%} %>
				</Label></p></td>
				
				<td><p align=center> <Label class=tableText NAME=Text6>
					<% for(String num : mo3Name.getNumber().getNumber()) { %>
					<%=num%> <BR>
					<%} %>
				</Label></p></td>	
				
				<td><p align=center> <Label class=tableText NAME=Text6><%=mo3Name.getgM()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=mo3Name.getWazn_Sad()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=mo3Name.getWazn_3een()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=mo3Name.getgG()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=mo3Name.getWazn_Sad2()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=mo3Name.getWazn_3een2()%></Label></p></td>
				
				<td><p align=center> <Label class=tableText NAME=Text6><%=mo3Name.getNasab_Mozakar_Marfoo3()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=mo3Name.getNasab_Mozakar_Magroor()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=mo3Name.getNasab_Mozakar_Mansoob()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=mo3Name.getNasab_Mozakar_Marfoo3_without_Tanween()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=mo3Name.getNasab_Mozakar_Magroor_without_Tanween()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=mo3Name.getNasab_Mozakar_Mansoob_without_Tanween()%></Label></p></td>
				
				<td><p align=center> <Label class=tableText NAME=Text6><%=mo3Name.getNasab_Moaanath_Marfoo3()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=mo3Name.getNasab_Moaanath_Magroor()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=mo3Name.getNasab_Moaanath_Mansoob()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=mo3Name.getNasab_Moaanath_Marfoo3_without_Tanween()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=mo3Name.getNasab_Moaanath_Magroor_without_Tanween()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=mo3Name.getNasab_Moaanath_Mansoob_without_Tanween()%></Label></p></td>
			</tr>
			<%}%>			
		</table>
	</span>
	<%} %>
	
	<H1>المرحلة الثالثة: البحث فى الأسماء المشتقة</H1>
	<% ArrayList<Name> names = (ArrayList<Name>) request.getAttribute("Names");%>
	<%if (names != null) { %>
		<span id="LbLOutPut" style="display: inline-block; font-size: Large; width: 100%;">
		<TABLE	align=center id=MorphoTable border=2 cellPadding=0 cellSpacing=0 width=100% borderColor="#084888">
			<th>
				<td><p align=center class=address><B>السابقة</B></p></td>
				<td><p align=center class=address><B>الاسم</B></p></td>
				<td><p align=center class=address><B>اللاحقة</B></p></td>
				
				<td><p align=center class=address><B>الوزن</B></p></td>
				<td><p align=center class=address><B>الحالة</B></p></td>
				<td><p align=center class=address><B>النوع</B></p></td>
				<td><p align=center class=address><B>الحركة</B></p></td>
				<td><p align=center class=address><B>الباب الصرفى</B></p></td>
				<td><p align=center class=address><B>الوزن الصرفى</B></p></td>
				<td><p align=center class=address><B>الوزن الصوتى</B></p></td>
				
				<td><p align=center class=address><font color="Blue" size="13"><B>الجذر</B></font></p></td>
				
				<td><p align=center class=address><B>الماضي</B></p></td>
				<td><p align=center class=address><B>المضارع</B></p></td>
				<td><p align=center class=address><B>المصدر</B></p></td>
				<td><p align=center class=address><B>الوزن الصرفي</B></p></td>
				<td><p align=center class=address><B>الوزن الصوتي</B></p></td>
				<td><p align=center class=address><B>اللازم والمتعدي</B></p></td>
				<td><p align=center class=address><B>المشتق</B></p></td>
				
			</th>
			<%for(Name name : names) { %>		
			<tr>
				<td></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=name.getPrefix()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=name.getName()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=name.getSuffix() %></Label></p></td>
				
				<td><p align=center> <Label class=tableText NAME=Text6><%=name.getmName().getWazn()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=name.getmName().getState()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=name.getmName().getType()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=name.getmName().getHaraka()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=name.getmName().getBabSarfy()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=name.getmName().getWaznSarfy()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=name.getmName().getWaznSawty()%></Label></p></td>
				
				<td><p align=center> <Label class=tableText NAME=Text6><font color="Blue" size="13"> <%=name.getRoot()%> </font></Label></p></td>
				
				<td><p align=center> <Label class=tableText NAME=Text6><%=name.getmVerb().getMady()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=name.getmVerb().getModare3()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=name.getmVerb().getMasdar()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=name.getmVerb().getWazn_Sarfy()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=name.getmVerb().getWazn_Sawty()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=name.getmVerb().getLazem()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=name.getmVerb().getMoshtak()%></Label></p></td>
			</tr>
			<%}%>			
		</table>
	</span>
	<%} %>
	<H1>المرحلة الربعة (أ): البحث فى الفعل الماضى</H1>
	<% ArrayList<PastVerb> pVerbs = (ArrayList<PastVerb>) request.getAttribute("PastVerbs");%>
	<%if (pVerbs != null) { %>
	<span id="LbLOutPut" style="display: inline-block; font-size: Large; width: 100%;">
		<TABLE	align=center id=MorphoTable border=2 cellPadding=0 cellSpacing=0 width=100% borderColor="#084888">
			<th>
				<td><p align=center class=address><B>السابقة</B></p></td>
				<td><p align=center class=address><B>الفعل</B></p></td>
				<td><p align=center class=address><B>اللاحقة</B></p></td>
				
				<td><p align=center class=address><B>الوزن</B></p></td>
				<td><p align=center class=address><B>الحالة</B></p></td>
				<td><p align=center class=address><B>النوع</B></p></td>
				<td><p align=center class=address><B>الوزن الصرفى</B></p></td>
				<td><p align=center class=address><B>الوزن الصوتى</B></p></td>
				
				<td><p align=center class=address><font color="Blue" size="13"><B>الجذر</B></font></p></td>
				
				<td><p align=center class=address><B>الماضي</B></p></td>
				<td><p align=center class=address><B>المضارع</B></p></td>
				<td><p align=center class=address><B>المصدر</B></p></td>
				<td><p align=center class=address><B>الوزن الصرفي</B></p></td>
				<td><p align=center class=address><B>الوزن الصوتي</B></p></td>
				<td><p align=center class=address><B>اللازم والمتعدي</B></p></td>
				<td><p align=center class=address><B>المشتق</B></p></td>
				
			</th>
			<%for(PastVerb pVerb : pVerbs) { %>		
			<tr>
				<td></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getPrefix()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getVerb()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getSuffix() %></Label></p></td>
				
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getpVerb().getWazn()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getpVerb().getVerbState()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getpVerb().getVerbType()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getpVerb().getWaznSarfy()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getpVerb().getWaznSawty()%></Label></p></td>
				
				<td><p align=center> <Label class=tableText NAME=Text6><font color="Blue" size="13"> <%=pVerb.getRoot()%> </font></Label></p></td>
				
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getmVerb().getMady()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getmVerb().getModare3()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getmVerb().getMasdar()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getmVerb().getWazn_Sarfy()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getmVerb().getWazn_Sawty()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getmVerb().getLazem()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getmVerb().getMoshtak()%></Label></p></td>
			</tr>
			<%}%>			
		</table>
	</span>
	<%} %>
	
	<H1>المرحلة الربعة (ب): البحث فى الفعل المضارع</H1>
	<% ArrayList<PresentVerb> presentVerbs = (ArrayList<PresentVerb>) request.getAttribute("PresentVerbs");%>
	<%if (presentVerbs != null) { %>
	<span id="LbLOutPut" style="display: inline-block; font-size: Large; width: 100%;">
		<TABLE	align=center id=MorphoTable border=2 cellPadding=0 cellSpacing=0 width=100% borderColor="#084888">
			<th>
				<td><p align=center class=address><B>السابقة</B></p></td>
				<td><p align=center class=address><B>الفعل</B></p></td>
				<td><p align=center class=address><B>اللاحقة</B></p></td>
				
				<td><p align=center class=address><B>الوزن</B></p></td>
				<td><p align=center class=address><B>النوع</B></p></td>
				<td><p align=center class=address><B>الحركة</B></p></td>
				<td><p align=center class=address><B>الضمير</B></p></td>
				<td><p align=center class=address><B>نوع الضمير</B></p></td>
				<td><p align=center class=address><B>حالة الضمير </B></p></td>
				<td><p align=center class=address><B>الوزن الصرفى</B></p></td>
				<td><p align=center class=address><B>الوزن الصوتى</B></p></td>
				
				<td><p align=center class=address><font color="Blue" size="13"><B>الجذر</B></font></p></td>
				
				<td><p align=center class=address><B>الماضي</B></p></td>
				<td><p align=center class=address><B>المضارع</B></p></td>
				<td><p align=center class=address><B>المصدر</B></p></td>
				<td><p align=center class=address><B>الوزن الصرفي</B></p></td>
				<td><p align=center class=address><B>الوزن الصوتي</B></p></td>
				<td><p align=center class=address><B>اللازم والمتعدي</B></p></td>
				<td><p align=center class=address><B>المشتق</B></p></td>
				
			</th>
			<%for(PresentVerb pVerb : presentVerbs) { %>		
			<tr>
				<td></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getPrefix()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getVerb()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getSuffix() %></Label></p></td>
				
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getpVerb().getWazn()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getpVerb().getVerbType()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getpVerb().getHaraka()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getpVerb().getDameer3()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getpVerb().getDameer1()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getpVerb().getDameer2()%></Label></p></td>
				
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getpVerb().getWaznSarfy()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getpVerb().getWaznSawty()%></Label></p></td>
				
				<td><p align=center> <Label class=tableText NAME=Text6><font color="Blue" size="13"> <%=pVerb.getRoot()%> </font></Label></p></td>
				
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getmVerb().getMady()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getmVerb().getModare3()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getmVerb().getMasdar()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getmVerb().getWazn_Sarfy()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getmVerb().getWazn_Sawty()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getmVerb().getLazem()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getmVerb().getMoshtak()%></Label></p></td>
			</tr>
			<%}%>			
		</table>
	</span>
	<%} %>
	
	<H1>المرحلة الربعة (ج): البحث فى الفعل الأمر</H1>
	<% ArrayList<PresentVerb> commandVerbs = (ArrayList<PresentVerb>) request.getAttribute("CommandVerbs");%>
	<%if (commandVerbs != null) { %>
	<span id="LbLOutPut" style="display: inline-block; font-size: Large; width: 100%;">
		<TABLE	align=center id=MorphoTable border=2 cellPadding=0 cellSpacing=0 width=100% borderColor="#084888">
			<th>
				<td><p align=center class=address><B>السابقة</B></p></td>
				<td><p align=center class=address><B>الفعل</B></p></td>
				<td><p align=center class=address><B>اللاحقة</B></p></td>
				
				<td><p align=center class=address><B>الوزن</B></p></td>
				<td><p align=center class=address><B>النوع</B></p></td>
				<td><p align=center class=address><B>الحركة</B></p></td>
				<td><p align=center class=address><B>الضمير</B></p></td>
				<td><p align=center class=address><B>نوع الضمير</B></p></td>
				<td><p align=center class=address><B>حالة الضمير </B></p></td>
				<td><p align=center class=address><B>الوزن الصرفى</B></p></td>
				<td><p align=center class=address><B>الوزن الصوتى</B></p></td>
				
				<td><p align=center class=address><font color="Blue" size="13"><B>الجذر</B></font></p></td>
				
				<td><p align=center class=address><B>الماضي</B></p></td>
				<td><p align=center class=address><B>المضارع</B></p></td>
				<td><p align=center class=address><B>المصدر</B></p></td>
				<td><p align=center class=address><B>الوزن الصرفي</B></p></td>
				<td><p align=center class=address><B>الوزن الصوتي</B></p></td>
				<td><p align=center class=address><B>اللازم والمتعدي</B></p></td>
				<td><p align=center class=address><B>المشتق</B></p></td>
				
			</th>
			<%for(PresentVerb pVerb : commandVerbs) { %>		
			<tr>
				<td></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getPrefix()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getVerb()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getSuffix() %></Label></p></td>
				
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getpVerb().getWazn()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getpVerb().getVerbType()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getpVerb().getHaraka()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getpVerb().getDameer3()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getpVerb().getDameer1()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getpVerb().getDameer2()%></Label></p></td>
				
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getpVerb().getWaznSarfy()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getpVerb().getWaznSawty()%></Label></p></td>
				
				<td><p align=center> <Label class=tableText NAME=Text6><font color="Blue" size="13"> <%=pVerb.getRoot()%> </font></Label></p></td>
				
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getmVerb().getMady()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getmVerb().getModare3()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getmVerb().getMasdar()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getmVerb().getWazn_Sarfy()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getmVerb().getWazn_Sawty()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getmVerb().getLazem()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=pVerb.getmVerb().getMoshtak()%></Label></p></td>
			</tr>
			<%}%>			
		</table>
	</span>
	<%} %>
	
	<H1>المرحلة الخامسة: البحث فى الكلمات المهملة</H1>
	<% ArrayList<StopWord> stopWords = (ArrayList<StopWord>) request.getAttribute("StopWords");%>
	<%if (stopWords != null) { %>
	<span id="LbLOutPut" style="display: inline-block; font-size: Large; width: 100%;">
		<TABLE	align=center id=MorphoTable border=2 cellPadding=0 cellSpacing=0 width=100% borderColor="#084888">
			<th>
				<td><p align=center class=address><B>السابقة</B></p></td>
				<td><p align=center class=address><B>الكلمة</B></p></td>
				<td><p align=center class=address><B>اللاحقة</B></p></td>				
				<td><p align=center class=address><B>الجذر</B></p></td>
				<td><p align=center class=address><B>المهمل</B></p></td>
			</th>
			<%for(StopWord sWord : stopWords) { %>		
			<tr>
				<td></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=sWord.getBaseWord().getPrefix()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=sWord.getWord()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=sWord.getBaseWord().getSuffix()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=sWord.getRoot()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=sWord.getMohmal()%></Label></p></td>
			</tr>
			<%}%>			
		</table>
	</span>
	<%} %>
</body>
</html>