<%-- 
    Document   : search
    Created on : Oct 27, 2025, 4:28:04 PM
    Author     : Nhat ANh
--%>

<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c"  uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

    
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Search Employee (GET)</title>
  <style>
    body{font-family:Arial, sans-serif}
    table{border-collapse:collapse;margin-top:12px}
    th,td{border:1px solid #ccc;padding:6px 10px}
    form{margin-top:8px}
  </style>
</head>
<body>
  <h3>Search (GET)</h3>

  <form action="${pageContext.request.contextPath}/search" method="get">
    Name:
    <input type="text" name="name"
           value="${param.name != null ? fn:escapeXml(param.name) : ''}" />
    &nbsp; Mode:
    <label><input type="radio" name="mode" value="0" ${param.mode=='0'?'checked':''}/> contains</label>
    <label><input type="radio" name="mode" value="1" ${param.mode=='1'?'checked':''}/> startsWith</label>
    <label><input type="radio" name="mode" value="2" ${param.mode=='2'?'checked':''}/> endsWith</label>
    <button type="submit">Search</button>
  </form>

  <c:if test="${not empty error}">
    <p style="color:red">${error}</p>
  </c:if>

  <table>
    <tr><th>Id</th><th>Name</th></tr>
    <c:forEach var="e" items="${data}">
      <tr>
        <td>${e.eid}</td>
        <td>${fn:escapeXml(e.ename)}</td>
      </tr>
    </c:forEach>
  </table>

  
  
</body>
</html>
