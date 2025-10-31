package check;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import common.DB;

public class checkDAO {
	
	/* view option 확인*/
	public int vo() {
		int vo = 0;
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			conn = DB.dbConn();
			String sql = "select vo from view_option";
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			while(rs.next()) {
				vo = rs.getInt("vo");
			}
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			try {
				if (rs != null)
					rs.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
			try {
				if (conn != null)
					conn.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
			try {
				if (pstmt != null)
					pstmt.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		return vo;
	}
	
	/* view option 바꾸기 */
	public void changevo(int vo){
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB.dbConn();
			if(vo==0) {
				String sql = "update view_option set vo=1 where vo=0";
				pstmt = conn.prepareStatement(sql);
			}else {
				String sql = "update view_option set vo=0 where vo=1";
				pstmt = conn.prepareStatement(sql);
			}
			pstmt.executeUpdate();
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			try {
				if(pstmt != null)pstmt.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
			try {
				if(conn != null)conn.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
		}
	}
	
	public void changechvo(){
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB.dbConn();
			String sql = "update character set vo=0 where vo=1";
			pstmt = conn.prepareStatement(sql);
			pstmt.executeUpdate();
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			try {
				if(pstmt != null)pstmt.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
			try {
				if(conn != null)conn.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
		}
	}
	
	/* 기본 캐릭터 리스트 */
	public List<CharacterDTO> chlist1(){
		List<CharacterDTO> chitems = new ArrayList<CharacterDTO>();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			conn = DB.dbConn();
			String sql = "select job, occu, main_stat from character order by job";
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			while(rs.next()) {
				String job = rs.getString("job");
				String occu = rs.getString("occu");
				String main_stat = rs.getString("main_stat");
				CharacterDTO dto =  new CharacterDTO(job, occu, main_stat);
				chitems.add(dto);
			}
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			try {
				if(rs != null)rs.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
			try {
				if(pstmt != null)pstmt.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
			try {
				if(conn != null)conn.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
		}
		return chitems;
	}
	
	/* 체크된 캐릭터 리스트 */
	public List<CharacterDTO> chlist2(){
		List<CharacterDTO> chitems = new ArrayList<CharacterDTO>();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			conn = DB.dbConn();
			String sql = "select job, occu, main_stat from character where vo='1' order by job";
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			while(rs.next()) {
				String job = rs.getString("job");
				String occu = rs.getString("occu");
				String main_stat = rs.getString("main_stat");
				CharacterDTO dto =  new CharacterDTO(job, occu, main_stat);
				chitems.add(dto);
			}
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			try {
				if(rs != null)rs.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
			try {
				if(pstmt != null)pstmt.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
			try {
				if(conn != null)conn.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
		}
		return chitems;
	}
			
	/* 조건별 캐릭터 리스트 */
	public List<CharacterDTO> chlist3(String condition1, Object conditon2){
		List<CharacterDTO> chitems = new ArrayList<CharacterDTO>();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			conn = DB.dbConn();
			String sql = "select job, occu, main_stat from character where ? = ? order by job";
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, condition1);
			pstmt.setObject(2, conditon2);
			rs = pstmt.executeQuery();
			while(rs.next()) {
				String job = rs.getString("job");
				String occu = rs.getString("occu");
				String main_stat = rs.getString("main_stat");
				CharacterDTO dto =  new CharacterDTO(job, occu, main_stat);
				chitems.add(dto);
			}
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			try {
				if(rs != null)rs.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
			try {
				if(pstmt != null)pstmt.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
			try {
				if(conn != null)conn.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
		}
		return chitems;
	}
	
	/* 퀘스트 리스트 이름 중복 x */
	public List<QuestDTO> qlist(){
		List<QuestDTO> qitems = new ArrayList<QuestDTO>();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			conn = DB.dbConn();
			String sql = "select distinct name,type from quest order by name";
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			while(rs.next()) {
				String type = rs.getString("type");
				String name = rs.getString("name");
				QuestDTO dto =  new QuestDTO(type, name);
				qitems.add(dto);
			}
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			try {
				if(rs != null)rs.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
			try {
				if(pstmt != null)pstmt.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
			try {
				if(conn != null)conn.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
		}
		return qitems;
	}
	
	/* 캐릭터 추가 */
	public void insertch(CharacterDTO dto){
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB.dbConn();
			String sql = "insert into character (job, occu, main_stat) values (?,?,?)";
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, dto.getJob());
			pstmt.setString(2, dto.getOccu());
			pstmt.setString(3, dto.getMain_stat());
			pstmt.executeUpdate();
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			try {
				if(pstmt != null)pstmt.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
			try {
				if(conn != null)conn.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
		}
	}
	
	/* 캐릭터 삭제 */
	public void deletech(String job){
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB.dbConn();
			String sql = "delete from character where job=?";
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, job);
			pstmt.executeUpdate();
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			try {
				if(pstmt != null)pstmt.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
			try {
				if(conn != null)conn.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
		}
	}
	
	/* 퀘스트 추가 */
	public void insertq(QuestDTO dto){
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB.dbConn();
			String sql = "insert into quest (type, name) values (?,?)";
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, dto.getType());
			pstmt.setString(2, dto.getName());
			pstmt.executeUpdate();
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			try {
				if(pstmt != null)pstmt.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
			try {
				if(conn != null)conn.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
		}
	}
	
	/* 퀘스트 삭제 */
	public void deleteq(String name){
		Connection conn = null;
		PreparedStatement pstmt = null;
		try {
			conn = DB.dbConn();
			String sql = "delete from quest where name=?";
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, name);
			pstmt.executeUpdate();
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			try {
				if(pstmt != null)pstmt.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
			try {
				if(conn != null)conn.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
		}
	}
	
	/* 일간 퀘스트 수 */
	public int dcount() {
		int dcount = 0;
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			conn = DB.dbConn();
			String sql = "select count(distinct name) from quest where type='일간'";
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			while(rs.next()) {
				dcount = rs.getInt("count(distinctname)");
			}
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			try {
				if (rs != null)
					rs.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
			try {
				if (conn != null)
					conn.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
			try {
				if (pstmt != null)
					pstmt.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		return dcount;
	}
	
	/* 주간 퀘스트 수 */
	public int wcount() {
		int wcount = 0;
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			conn = DB.dbConn();
			String sql = "select count(distinct name) from quest where type='주간'";
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			while(rs.next()) {
				wcount = rs.getInt("count(distinctname)");
			}
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			try {
				if (rs != null)
					rs.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
			try {
				if (conn != null)
					conn.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
			try {
				if (pstmt != null)
					pstmt.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		return wcount;
	}
	
	/* 해당 퀘스트 시행 캐릭터 리스트 */
	public List<QuestDTO> doing(String name){
		name="일간2";
		List<QuestDTO> doitems = new ArrayList<QuestDTO>();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			conn = DB.dbConn();
			String sql="select job from quest where name=? order by name";
			pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, name);
			rs = pstmt.executeQuery();
			while(rs.next()) {
				String job = rs.getString("job");
				QuestDTO dodto =  new QuestDTO(job);
				doitems.add(dodto);
			}
			
			
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			try {
				if(rs != null)rs.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
			try {
				if(pstmt != null)pstmt.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
			try {
				if(conn != null)conn.close();
			}catch(Exception e2) {
				e2.printStackTrace();
			}
		}
		return doitems;
	}
	





}
