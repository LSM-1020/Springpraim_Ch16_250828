package com.LSM.board.command;

import javax.servlet.http.HttpServletRequest;

import org.springframework.ui.Model;

public interface BCommand {

	public void execute(HttpServletRequest request, Model model);
}
