package org.example.project3.;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class BoardDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final String BOARD_INSERT = "insert into BOARD (firstname, lastname, age, gender, occupation) values (?, ?, ?, ?, ?)";
    private final String BOARD_LIST = "select * from BOARD order by id desc";
    private final String BOARD_DELETE = "delete from BOARD where id = ?";
    //private final String BOARD_SEARCH = "select * from BOARD where ? like %?%";


    public int deleteBoard(int id){
        return jdbcTemplate.update(BOARD_DELETE, new Object[]{id});
    }

    public int insertBoard(BoardVO vo){
        System.out.println("===> JDBC로 insertBoard() 기능 처리");

        return jdbcTemplate.update(BOARD_INSERT, new Object[]{vo.getFirstname(), vo.getLastname(), vo.getAge(),
                vo.getGender(), vo.getOccupation()});
    }

    public List<BoardVO> getBoardList(){
        return jdbcTemplate.query(BOARD_LIST, new RowMapper<BoardVO>(){

            @Override
            public BoardVO mapRow(ResultSet rs, int rowNum) throws SQLException {
                BoardVO board = new BoardVO();
                board.setId(rs.getInt("id"));
                board.setFirstname(rs.getString("firstname"));
                board.setLastname(rs.getString("lastname"));
                board.setAge(rs.getInt("age"));
                board.setGender(rs.getString("gender"));
                board.setOccupation(rs.getString("occupation"));
                return board;
            }
        });
    }

//    public int deleteByID(int id) {
//        //conn = JDBCUtil.getConnection();
//        int retval = 0;
//
//        try{
//            pstmt = conn.prepareStatement(BOARD_DELETE);
//            pstmt.setInt(1, id);
//            retval = pstmt.executeUpdate();
//            pstmt.close();
//        } catch (Exception e){
//            e.printStackTrace();
//        }
//        return retval;
//    }

//    public List<BoardVO> getBoardList(){
//        return getBoardList(null, null);
//    }
//
//    public List<BoardVO> getBoardList(String key, String keyword){
//        List<BoardVO> boardList = new ArrayList<BoardVO>();
//        System.out.println("===> JDBC로 getBoardList(search) 기능 처리");
//
//        String sql = "select * from BOARD";
//
//        boolean isSearch = false;
//
//        if(key != null && !key.isEmpty() && keyword != null && !keyword.isEmpty()){
//            if("lastname".equals(key) || "gender".equals(key) || "occupation".equals(key)) {
//                sql += " WHERE " + key + " LIKE ?";
//                isSearch = true;
//            }
//        }
//
//        sql += " order by id desc";
//
//        try {
//            //conn = JDBCUtil.getConnection();
//            pstmt = conn.prepareStatement(sql);
//
//            if(isSearch) {
//                pstmt.setString(1, "%" + keyword + "%");
//            }
//
//            rs = pstmt.executeQuery();
//            while(rs.next()){
//                BoardVO board = new BoardVO();
//                board.setId(rs.getInt("id"));
//                board.setFirstname(rs.getString("firstname"));
//                board.setLastname(rs.getString("lastname"));
//                board.setAge(rs.getInt("age"));
//                board.setGender(rs.getString("gender"));
//                board.setOccupation(rs.getString("occupation"));
//                board.setRegdate(rs.getDate("regdate"));
//                boardList.add(board);
//            }
//            rs.close();
//        }catch(Exception e){
//            e.printStackTrace();
//        }
//        return boardList;
//    }

//    public List<BoardVO> getBoardList(String key, String keyword){
//        List<BoardVO> boardList = new ArrayList<BoardVO>();
//        System.out.println("===> JDBC로 getBoardList() 기능 처리");
//
//        String sql = "select * from BOARD";
//
//        if(key != null && !key.isEmpty() && keyword != null && !keyword.isEmpty()){
//            // SQL Injection 방지를 위해 key값은 화이트리스트 체크 혹은 고정값 매핑을 권장하나,
//            // 여기서는 간단히 문자열 결합으로 처리하되 유효한 컬럼만 허용하도록 구성
//            if(key.equals("lastname") || key.equals("gender") || key.equals("occupation")) {
//                sql += " WHERE " + key + " LIKE '%" + keyword + "%'";
//            }
//        }
//
//        try {
//            conn = JDBCUtil.getConnection();
//            pstmt = conn.prepareStatement(BOARD_LIST);
//            rs = pstmt.executeQuery();
//            while(rs.next()){
//                BoardVO board = new BoardVO();
//                board.setId(rs.getInt("id"));
//                board.setFirstname(rs.getString("firstname"));
//                board.setLastname(rs.getString("lastname"));
//                board.setAge(rs.getInt("age"));
//                board.setGender(rs.getString("gender"));
//                board.setOccupation(rs.getString("occupation"));
//                board.setRegdate(rs.getDate("regdate"));
//                boardList.add(board);
//            }
//            rs.close();
//        }catch(Exception e){
//            System.out.println(e);
//        }
//        return boardList;
//    }

}