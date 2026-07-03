package crm12.filter;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/*
 * Khi user muốn vào trang user-add: thì user phải có quyền ADMIN
 * Khi user muốn vào trang hiển thị danh sách user: thì user đó phải đăng nhập
 * 
 * - Trong trường hợp user không đăng nhập và không có quyền tương ứng thì sẽ đá ra trang login
 * 
 * 
 * Giải pháp:
 * - Tạo ra 1 cookie lưu lại tên quyền của user khi user đăng nhập thành công
 * - Dùng filter lấy ra cookie đã lưu tên quyền xem có giá trị hay không
 * - Nêú có <=> đã đăng nhập thành công, nếu không <=> user chưa có đăng nhập
 */

@WebFilter(filterName="demoFilter", urlPatterns = {"/demo"})
public class DemoFilter extends HttpFilter {

	@Override
	protected void doFilter(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
			throws IOException, ServletException {
		
		System.out.println("Kiemtra filter");
		
		//Cho đi tiếp
		chain.doFilter(req, res);
	}
}
