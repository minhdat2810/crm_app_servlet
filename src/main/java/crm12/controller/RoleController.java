package crm12.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import crm12.entity.RoleEntity;
import crm12.services.RoleServices;

@WebServlet(name = "roleController", urlPatterns= {"/role","/role-add"})
public class RoleController extends HttpServlet {
	
	private RoleServices roleServices = new RoleServices();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String path = req.getServletPath();
		List<RoleEntity> listRoleEntities = roleServices.getAll();
		
		req.setAttribute("listRoles", listRoleEntities);
		if(path.equals("/role")) {
			req.getRequestDispatcher("role-table.jsp").forward(req,resp);
		} else if(path.equals("/role-add")) {
			req.getRequestDispatcher("role-add.jsp").forward(req, resp);
		}
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String path = req.getServletPath();
		if(path.equals("/role")) {
			
		} else if(path.equals("/role-add")) {
			RoleEntity roleEntity = new RoleEntity();
			roleEntity.setName(req.getParameter("name"));
			roleEntity.setDescription(req.getParameter("description"));
			boolean insertRoles = roleServices.insertRoles(roleEntity);
			req.getRequestDispatcher("role-add.jsp").forward(req, resp);
		}
	}
	
}
