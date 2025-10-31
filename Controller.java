package check;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import jakarta.servlet.RequestDispatcher;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/check_servlet/*")
public class Controller extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String url = request.getRequestURI();
		String context = request.getContextPath();
		checkDAO dao = new checkDAO();	
		
		/* 체크리스트 */
		if(url.indexOf("list.do") != -1) {
			System.out.println("체크리스트");
			
			/* 보기 설정, 일간, 주간 수 정의 */
			int vo = dao.vo();
			int dcount = dao.dcount();
			int wcount = dao.wcount();
			request.setAttribute("vo", vo);
			request.setAttribute("dcount", dcount);
			request.setAttribute("wcount", wcount);
			
			/* 캐릭터, 퀘스트 리스트화 */
			Map<String, Object> map = new HashMap<String, Object>();
			
			List<QuestDTO> qlist = dao.qlist();
			map.put("qlist", qlist);
			map.put("count", qlist.size());
			request.setAttribute("qmap", map);
			
				if(vo == 0) {
					List<CharacterDTO> chlist = dao.chlist1();
					map.put("chlist", chlist);
					map.put("count", chlist.size());
					request.setAttribute("chmap", map);
				} else {
					List<CharacterDTO> chlist = dao.chlist2();
					map.put("chlist", chlist);
					map.put("count", chlist.size());
					request.setAttribute("chmap", map);
				}
	
						
			/* 체크리스트 이동 */
			String page = "/check/list_check.jsp";
			RequestDispatcher rd = request.getRequestDispatcher(page);
			rd.forward(request, response);
		}
		
		/* 캐릭터 리스트 */
		else if(url.indexOf("glc") != -1) {
			Map<String, Object> chmap = new HashMap<String, Object>();
			List<CharacterDTO> chlist = dao.chlist1();
			chmap.put("chlist", chlist);
			chmap.put("chcount", chlist.size());
			request.setAttribute("chmap", chmap);
			String page = "/check/list_ch.jsp";
			RequestDispatcher rd = request.getRequestDispatcher(page);
			rd.forward(request, response);
		}
		
		/* 캐릭터 추가 창 */
		else if(url.indexOf("gac") != -1) {
			 String page = "/check/add_ch.jsp"; 
			 RequestDispatcher rd = request.getRequestDispatcher(page); 
			 rd.forward(request, response);
		}
		
		/* 캐릭터 추가 */
		else if(url.indexOf("insertch") != -1){
			String job = request.getParameter("job");
			String occu = request.getParameter("occu");
			String main_stat = request.getParameter("main_stat");
			CharacterDTO dto = new CharacterDTO(job, occu, main_stat);
			dao.insertch(dto);
			response.sendRedirect(context + "/check_servlet/glc");
		}
		
		/* 캐릭터 삭제 */
		else if(url.indexOf("deletech") != -1){
			String job = request.getParameter("job");
			dao.deletech(job);
			response.sendRedirect(context + "/check_servlet/glc");
		}
		
		/* 퀘스트 리스트 */
		else if(url.indexOf("glq") != -1) {
			Map<String, Object> map = new HashMap<String, Object>();
			List<QuestDTO> qlist = dao.qlist();
			map.put("qlist", qlist);
			map.put("qcount", qlist.size());
			request.setAttribute("qmap", map);
			String page = "/check/list_q.jsp";
			RequestDispatcher rd = request.getRequestDispatcher(page);
			rd.forward(request, response);
		}
		
		/* 퀘스트 추가 창 */
		else if(url.indexOf("gaq") != -1) {
			String conditon1 = "occu";
			String condition2 = "전사";
			
			/*
			String[] condition2 = {"전사", "마법사", "궁수", "도적", "해적"};
			 * for(int i=0; i<=condition2.length; i++) { Map<String, Object> map = new
			 * HashMap<String, Object>(); List<CharacterDTO> chlist = dao.chlist3(conditon1,
			 * condition2[i]); map.put("chlist", chlist); map.put("count", chlist.size());
			 * request.setAttribute("chmap", map); }
			 */
			
			Map<String, Object> chmap = new HashMap<String, Object>();
			List<CharacterDTO> chlist = dao.chlist1();
			chmap.put("chlist", chlist);
			chmap.put("chcount", chlist.size());
			request.setAttribute("chmap", chmap);

			String page = "/check/add_q.jsp";
			RequestDispatcher rd = request.getRequestDispatcher(page);
			rd.forward(request, response);
		}
		
		/* 퀘스트 추가 */
		else if(url.indexOf("insertq") != -1){
			String name = request.getParameter("name");
			String type = request.getParameter("type");
			QuestDTO dto = new QuestDTO(type, name);
			dao.insertq(dto);
			response.sendRedirect(context + "/check_servlet/glq");
		}
		
		/* 퀘스트 삭제 */
		else if(url.indexOf("deleteq") != -1){
			String name = request.getParameter("name");
			/* dao.deleteq(name); */
			System.out.println(name);
			response.sendRedirect(context + "/check_servlet/glq");
		}
		
		/* view option 바꾸기 */
		else if(url.indexOf("changevo") != -1){
			int vo = dao.vo();
			dao.changevo(vo);
			
			response.sendRedirect(context + "/check_servlet/list.do");
		}

		
		
		

		
		/* 테스트 */
		else if(url.indexOf("gt") != -1) {
			Map<String, Object> map = new HashMap<String, Object>();
			List<QuestDTO> qlist = dao.qlist();
			map.put("qlist", qlist);
			map.put("qcount", qlist.size());
			request.setAttribute("qmap", map);
			
			String page = "/check/test.jsp";
			RequestDispatcher rd = request.getRequestDispatcher(page);
			rd.forward(request, response);
		}	
		else if(url.indexOf("gt2") != -1) {
			System.out.println("1");
			String[] names = request.getParameterValues("name");
			for(int i=0; i<=names.length; i++) { 
				System.out.println(names);
			}
			
		}	
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
