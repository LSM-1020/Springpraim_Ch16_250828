<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>글 내용</title>
</head>
<body>
<h2> ${bDto.bnum}번 글 내용</h2>
	글 제목 : ${bDto.btitle }<br>
	글 내용 : ${bDto.bcontent }<br>
	글 작성자 : ${bDto.bname }<br>
	글 조회수 : ${bDto.bhit }<br>
	글 등록일 : ${bDto.bdate }<br>
	<hr>
	<input type="button" value="글 목록" onclic="javascript:window.location.href='boardlist'">
	</body>
</html>