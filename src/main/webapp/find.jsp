<%@page import="java.util.List"%>
<pre>
<%
  List l = (List) request.getAttribute("list");
%>
ID              Name            email           address
<%=l.get(0)%>   <%=l.get(1)%>  <%=l.get(2)%>   <%=l.get(3)%>
</pre>