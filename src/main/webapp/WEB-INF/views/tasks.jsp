<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.sullivan.webtasklist.model.Task" %>
<%
    @SuppressWarnings("unchecked")
    List<Task> tasks = (List<Task>) request.getAttribute("tasks");
    String ctx = request.getContextPath();
%>
<%@ include file="/WEB-INF/views/header.jsp"%>

<head>
    <title>Tasks</title>
    <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>
<main>
    <h1>Tasks</h1>
    <section>
            <table>
            <tr>
                <th>Task ID</th>
                <th>Task Description</th>
                <th></th>
            </tr>
            <%
                if (tasks != null) {
                    for (Task t : tasks) {
            %>
            <tr>
                <td><%= t.getId() %></td>
                <td><%= t.getDescription() %></td>
                <td>
                    <form class="inline" action="<%= ctx %>/tasks" method="post">
                        <input type="hidden" name="action" value="delete"/>
                        <input type="hidden" name="id" value="<%= t.getId() %>" />
                        <button type="submit">Remove</button>
                    </form>
                </td>
            </tr>
            <%
                    }
                }
                else {
            %>
            <tr>
                <td></td>
                <td class="muted">
                    No tasks yet!
                </td>
            </tr>
            <%
                }
            %>
            <tr>
                <td>Add a Task</td>
                <td>
                    <form action="<%= ctx %>/tasks" method="post">
                        <input type="hidden" name="action" value="add"/>
                        <input name="description" type="text" placeholder="Task Description"/>
                        <button type="submit">Add</button>
                    </form>
                </td>
            </tr>
        </table>
    </section>
</main>
</body>
</html>
