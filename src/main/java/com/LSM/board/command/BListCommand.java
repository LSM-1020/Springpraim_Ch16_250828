package com.LSM.board.command;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.ui.Model;

import com.LSM.board.Dao.BoardDao;
import com.LSM.board.Dto.BoardDto;

public class BListCommand implements BCommand{

	public void execute(HttpServletRequest request,Model model) {
		BoardDao boardDao = new BoardDao();
		List<BoardDto> bDtos = boardDao.boardlist();
		model.addAttribute("bDtos",bDtos);
	}
}
