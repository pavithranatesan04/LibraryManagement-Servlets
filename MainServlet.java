package com.wipro.book.servlets;

import java.io.IOException;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.bean.BookBean;
import com.wipro.book.service.Administrator;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {

	public String addBook(HttpServletRequest request) {

		BookBean book = new BookBean();

		book.setIsbn(request.getParameter("isbn"));
		book.setBookName(request.getParameter("bookName"));

		String type = request.getParameter("bookType");

		if (type != null && !type.equals("")) {
			book.setBookType(type.charAt(0));
		}

		book.setCost(Float.parseFloat(request.getParameter("cost")));

		AuthorBean author = new AuthorBean();
		author.setAuthorName(request.getParameter("authorName"));

		book.setAuthor(author);

		Administrator admin = new Administrator();

		return admin.addBook(book);
	}

	public BookBean viewBook(String isbn) {

		Administrator admin = new Administrator();

		return admin.viewBook(isbn);
	}

	protected void doPost(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		String operation = request.getParameter("operation");

		if (operation.equals("AddBooks")) {

			String result = addBook(request);

			if (result.equals("SUCCESS")) {

				response.sendRedirect("menu.html");

			} else if (result.equals("FAILURE")) {

				response.sendRedirect("Failure.html");

			} else {

				response.sendRedirect("Invalid.html");
			}

		} else if (operation.equals("Search")) {

			String isbn = request.getParameter("isbn");

			BookBean bean = viewBook(isbn);

			if (bean == null) {

				response.sendRedirect("Invalid.html");

			} else {

				request.setAttribute("bookBean", bean);

				RequestDispatcher rd =
						request.getRequestDispatcher("View.jsp");

				rd.forward(request, response);
			}
		}
	}
}