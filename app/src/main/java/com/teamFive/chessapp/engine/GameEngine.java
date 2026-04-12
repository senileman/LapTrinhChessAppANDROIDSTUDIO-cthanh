package com.teamFive.chessapp.engine;
import com.teamFive.chessapp.model.*;

public class GameEngine {
    private BoardManager board;
    private PlayerColor turn = PlayerColor.WHITE;
    private boolean isGameOver = false;

    public GameEngine() {
        board = new BoardManager();
        board.initialize();
    }

    // 1. THÊM HÀM NÀY ĐỂ SỬA LỖI TRONG FILE TEST
    public BoardManager getBoard() {
        return board;
    }

    public boolean makeMove(Move move) {
        if (isGameOver) return false;

        // Kiểm tra nước đi có hợp lệ theo luật di chuyển không
        if (!MoveValidator.isValidMove(board, move, turn)) {
            return false;
        }

        // Lưu lại quân cờ tại vị trí đích để có thể Undo hoàn chỉnh
        Piece capturedPiece = board.getPiece(move.to);

        // Thực hiện đi thử
        board.movePiece(move);

        // 2. SỬA LOGIC UNDO: Nếu đi xong mà Vua vẫn bị chiếu thì phải trả lại trạng thái cũ
        if (CheckDetector.isKingInCheck(board, turn)) {
            // Hoàn tác nước đi
            board.movePiece(new Move(move.to, move.from));
            // Quan trọng: Phải đặt lại quân cờ đã bị ăn (nếu có)
            board.board[move.to.row][move.to.col] = capturedPiece;
            return false;
        }

        // Đổi lượt
        turn = (turn == PlayerColor.WHITE) ? PlayerColor.BLACK : PlayerColor.WHITE;

        // 3. Kiểm tra checkmate
        if (CheckDetector.isCheckmate(board, turn)) {
            isGameOver = true;
            System.out.println("CHECKMATE: " + turn + " thua");
        }

        return true;
    }

    public PlayerColor getTurn() {
        return turn;
    }

    public boolean isGameOver() {
        return isGameOver;
    }
}