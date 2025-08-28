package com.LSM.board.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.LSM.board.Dao.BoardDao;
import com.LSM.board.Dto.BoardDto;
import com.LSM.board.command.BCommand;
import com.LSM.board.command.BListCommand;
import com.LSM.board.command.BWriteCommand;
import com.LSM.board.command.BcontentViewCommand;

@Controller
public class BoardController {

	BCommand command = null; 
	
	
	@RequestMapping(value="/write_form") //글쓰기 양식을 출력하는 요청 처리
	public String write_form() {
		return "writeform";
	}

	@RequestMapping(value="/write") //유저가 쓴 글을 db에 삽입하는 요청 처리
	public String write(HttpServletRequest request, Model model) {
//		BoardDao boardDao = new BoardDao();
//		boardDao.write(request.getParameter("bname"), request.getParameter("btitle"), request.getParameter("bcontent"));

		BWriteCommand command = new BWriteCommand();
		command.execute(request,model);
		return "redirect:boardlist";
	}
	@RequestMapping(value="/boardlist") //글쓰기 양식을 출력하는 요청 처리
	public String boardlist(HttpServletRequest request, Model model) {
//		BoardDao boardDao = new BoardDao();
//		List<BoardDto> bDtos = boardDao.boardlist();
//		model.addAttribute("bDtos",bDtos);
		BListCommand command = new BListCommand();
		command.execute(request,model);
		return "boardlist";
	}
	@RequestMapping(value="/content_view") 
	public String content_view(HttpServletRequest request, Model model) {
//		String bnum = request.getParameter("bnum"); //유저가클릭한 글의 번호
//		BoardDao boardDao = new BoardDao();
//		BoardDto bDto = boardDao.contentView(bnum);
//		
//		model.addAttribute("bDto",bDto);
		BcontentViewCommand command = new BcontentViewCommand();
		command.execute(request, model);
		
		return "contentView";
	}
}
