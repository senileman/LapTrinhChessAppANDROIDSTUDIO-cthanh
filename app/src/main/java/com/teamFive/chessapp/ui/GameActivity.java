package com.teamFive.chessapp.ui;

import android.os.Bundle;
import android.util.Log; // Quan trọng để dùng được Log.d
import androidx.appcompat.app.AppCompatActivity;

import com.teamFive.chessapp.engine.GameEngine;
import com.teamFive.chessapp.model.Move;
import com.teamFive.chessapp.model.Position;

public class GameActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState); // ĐÚNG: Chỉ truyền tên biến savedInstanceStatesavedInstanceState);
        // setContentView(R.layout.activity_game); // Nếu bạn đã có file giao diện xml

        // --- ĐOẠN CODE TEST CỦA BẠN ---
        GameEngine engine = new GameEngine();

        // Test 1: pawn đi 1 ô
        boolean t1 = engine.makeMove(
                new Move(new Position(6, 0), new Position(5, 0))
        );

        // Test 2: pawn đi 2 ô (Lúc này là lượt của Đen)
        boolean t2 = engine.makeMove(
                new Move(new Position(1, 0), new Position(3, 0))
        );

        // Test 3: nước sai (đi xuyên quân) - Lúc này là lượt của Trắng
        boolean t3 = engine.makeMove(
                new Move(new Position(7, 0), new Position(5, 0)) // rook bị chặn
        );

        Log.d("TEST_CHESS", "Kết quả Test 1 (Pawn 1 ô): " + t1);
        Log.d("TEST_CHESS", "Kết quả Test 2 (Pawn 2 ô): " + t2);
        Log.d("TEST_CHESS", "Kết quả Test 3 (Rook xuyên quân): " + t3);
        // ------------------------------
    }
}