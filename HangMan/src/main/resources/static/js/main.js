$(function() {
    startGame();
    $("#guessBtn").click(function() {
        guessLetter();
    });
});

function startGame() {

    $.ajax({
        url : "/start",
        type : "GET",
        success : function(res) {
            updateScreen(res);
        }
    });

}

function guessLetter() {

    const letter = $("#letter").val();

    $.ajax({
        url : "/guess",
        type : "POST",
        contentType : "application/json",
        data : JSON.stringify({
            letter : letter
        }),
        success : function(res) {
            updateScreen(res);
            $("#letter").val("");
        }
    });

}

function updateScreen(game) {

    $("#word").text(game.currentWord);
    $("#life").text(game.remainLife);
    $("#letters").text(
        game.guessedLetters
    );
    $("#message").text(
        game.resultMessage
    );

}