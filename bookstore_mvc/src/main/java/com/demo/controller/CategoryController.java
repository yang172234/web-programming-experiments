package com.demo.controller;

import com.demo.service.CategoryService;
import com.demo.vo.Category;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/category")
public class CategoryController extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
        try {
            CategoryService service = new CategoryService();
            List<Category> list = service.findAll();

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