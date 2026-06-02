<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Hangman</title>
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>
<body>
<h1>행맨 게임</h1>
<hr>
<h2 id="word"></h2>
<p>
남은 기회 :
<span id="life"></span>
</p>
<p>
입력한 문자 :
<span id="letters"></span>
</p>

<input type="text"
       id="letter"
       maxlength="1">

<button id="guessBtn">
추측하기
</button>
<div id="message"></div>

<script src="/js/main.js"></script>
</body>
</html>