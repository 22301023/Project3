package org.example.project3;


//import org.example.springproject.board.BoardService.java;
import org.example.project3.BoardDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class HomeController {

    @Autowired
    BoardDAO boardDAO;

    @RequestMapping(value="/add", method = RequestMethod.GET)
    public String addBoard() {
        return "write";
    }

    @RequestMapping(value="/delete_ok/{id}", method=RequestMethod.GET)
    public String deleteBoard(@PathVariable("id") int id) {
        int i = boardDAO.deleteBoard(id);
        if(i == 0){
            System.out.println("데이터 삭제 실패");
        }else{
            System.out.println("데이터 삭제 성공!");
        }

        return "redirect:../list";
    }

    @RequestMapping(value = "/list", method = RequestMethod.GET)
    public String list(Model model) {
        model.addAttribute("list", boardDAO.getBoardList());
        return "list";
    }

    @RequestMapping(value="/addok", method = RequestMethod.POST)
    public String add_ok(BoardVO boardVO) {
        int i = boardDAO.insertBoard(boardVO);
        if(i == 0){
            System.out.println("데이터 추가 실패 ");
        }else{
            System.out.println("데이터 추가 성공!!!");
        }

        return "redirect:list";
    }

//    @RequestMapping("/")
//    public String index() {
//
//        BoardService.java service = new BoardService.java();
//        ArrayList<BoardVO> list = service.getList();
//        return "index2";
//    }

    // Model을 파라미터로 추가해야 합니다.
    @RequestMapping("/")
    public String hello(Model model) {

        String serverTime = new java.util.Date().toString();
        model.addAttribute("serverTime", serverTime);

        return "index";
    }
}
