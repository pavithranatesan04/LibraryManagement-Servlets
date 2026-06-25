package com.wipro.book.service;

import com.wipro.book.bean.BookBean;
import com.wipro.book.dao.AuthorDAO;
import com.wipro.book.dao.BookDAO;

public class Administrator {

	public String addBook(BookBean bookBean) {

		if (bookBean == null)
			return "INVALID";

		if (bookBean.getBookName() == null ||
				bookBean.getBookName().equals(""))
			return "INVALID";

		if (bookBean.getIsbn() == null ||
				bookBean.getIsbn().equals(""))
			return "INVALID";

		if (bookBean.getBookType() != 'G' &&
				bookBean.getBookType() != 'T')
			return "INVALID";

		if (bookBean.getCost() == 0)
			return "INVALID";

		if (bookBean.getAuthor() == null)
			return "INVALID";

		if (bookBean.getAuthor().getAuthorName() == null ||
				bookBean.getAuthor().getAuthorName().equals(""))
			return "INVALID";

		AuthorDAO authorDao = new AuthorDAO();

		if(authorDao.getAuthor(
				bookBean.getAuthor().getAuthorName()) == null)
			return "FAILURE";

		BookDAO dao = new BookDAO();

		int result = dao.createBook(bookBean);

		if (result == 1)
			return "SUCCESS";
		else
			return "FAILURE";
	}

	public BookBean viewBook(String isbn) {

		if (isbn == null || isbn.equals(""))
			return null;

		BookDAO dao = new BookDAO();

		return dao.fetchBook(isbn);
	}
}