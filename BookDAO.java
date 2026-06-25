package com.wipro.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.bean.BookBean;
import com.wipro.book.util.DBUtil;

public class BookDAO {

	public BookBean fetchBook(String isbn) {

		BookBean book = null;

		try {

			Connection con = DBUtil.getDBConnection();

			PreparedStatement ps =
					con.prepareStatement(
							"select * from book_tbl where isbn=?");

			ps.setString(1, isbn);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {

				book = new BookBean();

				book.setIsbn(rs.getString(1));
				book.setBookName(rs.getString(2));
				
				book.setBookType(rs.getString(3).charAt(0));
				book.setCost(rs.getFloat(4));

				int authorCode = rs.getInt(5);

				AuthorDAO dao = new AuthorDAO();

				AuthorBean author =
						dao.getAuthor(authorCode);

				book.setAuthor(author);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return book;
	}

	public int createBook(BookBean bookBean) {

		int result = 0;

		try {

			Connection con = DBUtil.getDBConnection();

			PreparedStatement ps =
					con.prepareStatement(
							"insert into book_tbl values(?,?,?,?,?)");

			ps.setString(1, bookBean.getIsbn());
			ps.setString(2, bookBean.getBookName());
			ps.setString(3,
					String.valueOf(bookBean.getBookType()));

			AuthorDAO dao = new AuthorDAO();

			AuthorBean author =
			        dao.getAuthor(
			                bookBean.getAuthor().getAuthorName());

			ps.setFloat(4,
			        bookBean.getCost());

			ps.setInt(5,
			        author.getAuthorCode());

			result = ps.executeUpdate();

		} catch (Exception e) {
		    e.printStackTrace();
		    return 0;
		}

		return result;
	}
}