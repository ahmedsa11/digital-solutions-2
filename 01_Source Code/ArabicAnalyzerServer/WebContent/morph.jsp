<%@page import="com.eyaro.morphology.Result"%>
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
						<form name="analyzerForm" action="Morph.do"	method="post">
							<b>أدخل الكلمة</b> <br>
							<input size="64" type="text" name="word" id="word" autofocus>								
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
	<H1> نتيجة البحث</H1>
		
	<% ArrayList<Result> words = (ArrayList<Result>) request.getAttribute("Results");%>
	<%if(words != null){ %>

	
	<span id="LbLOutPut" style="display: inline-block; font-size:xx-large; width: 100%;">
		<TABLE	align=center id=MorphoTable border=4 cellPadding=0 cellSpacing=0 width=100% borderColor="#084888">
			<th>
				<td><p align=center class=address><B>مسلسل</B></p></td>
				<td><p align=center class=address><B>الكلمة</B></p></td>
				<td><p align=center class=address><B>الجذر</B></p></td>
				<td><p align=center class=address><B>السابقة</B></p></td>
				<td><p align=center class=address><B>المشتق</B></p></td>
				<td><p align=center class=address><B>اللاحقة</B></p></td>
				<td><p align=center class=address><B>النوع</B></p></td>
				<td><p align=center class=address><B>الوزن الصرفى</B></p></td>
				<td><p align=center class=address><B>الوزن الصوتى</B></p></td>
			</th>
			<%for(Result r : words) { %>		
			<tr>
				<td></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=r.getNum()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=r.getWord()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=r.getRoot()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=r.getPrefix()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=r.getMoshtak()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=r.getSuffix()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=r.getType()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=r.getWaznSarfy()%></Label></p></td>
				<td><p align=center> <Label class=tableText NAME=Text6><%=r.getWaznSawty()%></Label></p></td>
			</tr>
			<%}%>			
		</table>
	</span>

	<%} %>
</body>
</html>