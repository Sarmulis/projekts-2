package WEB;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;

import DAO.GramataDao;
import Paka.Gramata;

/**
 * Servlet implementation class GramataServlet
 */
public class GramataServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private GramataDao gramataDao;

    /**
     * Default constructor. 
     */
    public GramataServlet() {
        this.gramataDao = new GramataDao();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(javax.servlet.http.HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getServletPath();
		switch (action) {
		case "/new":
			showNewForm(request, response);
			break;
		case "/insert":
			insertGramata(request, response);
			break;
		case "/delete":
			deleteUser(request, response);
			break;
		case "/edit":
			showEdiForm(request, response);
			break;
		case "/update":
			updateGramata(request, response);
			break;
		default:
			listGramata(request, response);

			break;
		}
	}
	
	private void listGramata(javax.servlet.http.HttpServletRequest request, HttpServletResponse response)
			throws SQLException, IOException, ServletException {
		List<Gramata> listGramata = gramataDao.selectBook();
		request.setAttribute("listGramata",	listGramata);
		RequestDispatcher dispatcher = request.getRequestDispatcher("gramata-fors.jsp");
		dispatcher.forward(request, response);
	}
	
	private void showNewForm(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		RequestDispatcher dispatcher = request.getRequestDispatcher("gramata-fors.jsp");
		dispatcher.forward(request, response);
	}
	
	private void updateGramata (HttpServletRequest request, HttpServletResponse response)
			throws SQLException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		String title = request.getParameter("title");
		String author = request.getParameter("author");
		double price = request.getDouble("price");
		Gramata Gramata = new Gramata(title, author, price);
		gramataDao.updateBook(Gramata);
		response.sendRedirect("list");
		
	}
	
	private void showEdiForm(HttpServletRequest request, HttpServletResponse response)
			throws SQLException, ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		Gramata existingGramata = gramataDao.selectBook(id);
		RequestDispatcher dispatcher = request.getRequestDispatcher("gramata-fors.jsp");
		request.setAttribute("gramata", existingGramata);
		dispatcher.forward(request, response);
	}
	
	
	private void inserGramata(HttpServletRequest request, HttpServletResponse response) 
		throws SQLException, IOException {
		String title = request.getParameter("title");
		String author = request.getParameter("author");
		double price = request.getDouble("price");
		Gramata newGramata = new Gramata(title, author, price);
		gramataDao.insertBook(newGramata);
		response.sendRedirect("list");
					
	}
	
	private void deleteGramata((HttpServletRequest request, HttpServletResponse response) 
			throws SQLException, IOException {
		int id  = Integer.pareseInt(request.getParameter("id"));
		gramataDao.deleteBook(id);
		response.sendRedirect("list");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		this.doGet(request, response);
	}

}
