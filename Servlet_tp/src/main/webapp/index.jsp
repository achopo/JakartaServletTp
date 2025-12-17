<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Choix d'une fillière</title>
</head>
<body>

<h1 align="center">Choix d'une fillière</h1>

<form action="ControlServlet" method="post">
    <table align="center" border="1" cellpadding="10">
        <tr>
            <td>Choisir la fillière :</td>
            <td>
                <select name="filliere">
                    <option value="math">Math</option>
                    <option value="info">Info</option>
                </select>
            </td>
        </tr>
        <tr>
            <td colspan="2" align="center">
                <input type="submit" name="envoyer" value="Envoyer">
            </td>
        </tr>
    </table>
</form>

</body>
</html>
