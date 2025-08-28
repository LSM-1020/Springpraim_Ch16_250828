package com.LSM.board.command;

import javax.servlet.http.HttpServletRequest;

import org.springframework.ui.Model;

import com.LSM.board.Dao.BoardDao;
import com.LSM.board.Dto.BoardDto;

public class BcontentViewCommand implements BCommand {

	@Override
	public void execute(HttpServletRequest request, Model model) {
		// TODO Auto-generated method stub

		String bnum = request.getParameter("bnum"); //유저가클릭한 글의 번호
		BoardDao boardDao = new BoardDao();
		BoardDto bDto = boardDao.contentView(bnum);
		
		model.addAttribute("bDto",bDto);
	}

}
