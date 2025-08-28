package com.LSM.board.command;

import javax.servlet.http.HttpServletRequest;

import org.springframework.ui.Model;

import com.LSM.board.Dao.BoardDao;

public class BWriteCommand implements BCommand{

	public void execute(HttpServletRequest request,Model model) {
		BoardDao boardDao = new BoardDao();
		boardDao.write(request.getParameter("bname"), request.getParameter("btitle"), request.getParameter("bcontent"));

	}
}
