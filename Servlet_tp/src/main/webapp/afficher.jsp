<%@ page import="java.util.*, Model.*" %>

<%
    List<Etudiant> list_etd = (List<Etudiant>) request.getAttribute("filliere");
%>

<h1 align="center">
    Liste des etudiants de la filiere :
    <%= request.getParameter("fi") %>
</h1>

<% if (list_etd != null && !list_etd.isEmpty()) { %>

<table border="1" align="center">
    <tr>
        <th>CNE</th>
        <th>Nom</th>
        <th>Prénom</th>
        <th>Filière</th>
    </tr>

<%
    for (Etudiant et : list_etd) {
%>
    <tr>
        <td><%= et.getCNE() %></td>
        <td><%= et.getNom() %></td>
        <td><%= et.getPrenom() %></td>
        <td><%= et.getFiliere() %></td>
    </tr>
<%
    }
%>
</table>

<% } else { %>
    <p align="center">Aucun étudiant trouvé.</p>
<% } %>
