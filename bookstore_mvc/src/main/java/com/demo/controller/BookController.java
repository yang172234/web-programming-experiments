package com.demo.controller;

import com.demo.service.BookService;
import com.demo.vo.Book;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/getBookByCategoryId")
public class BookController extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
        try {
            String idStr = request.getParameter("id");
            if (idStr == null) return;

            int categoryId = Integer.parseInt(idStr);
            BookService service = new BookService();
            List<Book> list = service.getBookByCategoryId(categoryId);

            ObjectMapper mapper = new ObjectMapper();
            String json = mapper.writeValueAsString(list);

            response.setContentType("application/json;charset=UTF-8");
            PrintWriter out = response.getWriter();
            out.write(json);
            out.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}