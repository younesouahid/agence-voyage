<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
    // Redirect to login page when application starts
    response.sendRedirect(request.getContextPath() + "/login");
%>