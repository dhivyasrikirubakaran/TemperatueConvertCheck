package com.converter;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ConvertServlet") // maps this servlet to URL /ConvertServlet
public class ConvertServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            String celsiusStr = request.getParameter("celsius");
            double celsius = Double.parseDouble(celsiusStr);

            double fahrenheit = (celsius * 9 / 5) + 32;

            out.println("<h2>Temperature Conversion Result</h2>");
            out.println("<p>" + celsius + " &deg;C = " + fahrenheit + " &deg;F</p>");
            out.println("<a href='index.html'>Convert Again</a>");

        } catch (NumberFormatException e) {
            out.println("<p style='color:red;'>Please enter a valid number!</p>");
            out.println("<a href='index.html'>Try Again</a>");
        }

        out.close();
    }
}