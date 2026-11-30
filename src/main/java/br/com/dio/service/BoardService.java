package br.com.dio.service;

import br.com.dio.model.Board;
import br.com.dio.model.Space;

import java.util.List;

public class BoardService {
    private final Board board;

    public BoardService(Board board) {
        this.board = board;
    }

    public void startGame() {
        // Lógica para iniciar novo jogo
    }

    public void placeNumber(int row, int col, int value) {
        List<List<Space>> spaces = board.getSpaces();
        Space space = spaces.get(row).get(col);
        if (!space.isFixed()) {
            // Criar novo Space com o valor atualizado
            spaces.get(row).set(col, new Space(value, false));
        }
    }

    public void removeNumber(int row, int col) {
        List<List<Space>> spaces = board.getSpaces();
        Space space = spaces.get(row).get(col);
        if (!space.isFixed()) {
            spaces.get(row).set(col, new Space(0, false));
        }
    }

    public boolean isGameFinished() {
        List<List<Space>> spaces = board.getSpaces();
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (spaces.get(row).get(col).getActual() == 0) {
                    return false;
                }
            }
        }
        return isValidSolution();
    }

    private boolean isValidSolution() {
        List<List<Space>> spaces = board.getSpaces();

        // Verificar linhas
        for (int row = 0; row < 9; row++) {
            boolean[] seen = new boolean[10];
            for (int col = 0; col < 9; col++) {
                int val = spaces.get(row).get(col).getActual();
                if (val < 1 || val > 9 || seen[val]) return false;
                seen[val] = true;
            }
        }

        // Verificar colunas
        for (int col = 0; col < 9; col++) {
            boolean[] seen = new boolean[10];
            for (int row = 0; row < 9; row++) {
                int val = spaces.get(row).get(col).getActual();
                if (val < 1 || val > 9 || seen[val]) return false;
                seen[val] = true;
            }
        }

        // Verificar regiões 3x3
        for (int blockRow = 0; blockRow < 9; blockRow += 3) {
            for (int blockCol = 0; blockCol < 9; blockCol += 3) {
                boolean[] seen = new boolean[10];
                for (int r = blockRow; r < blockRow + 3; r++) {
                    for (int c = blockCol; c < blockCol + 3; c++) {
                        int val = spaces.get(r).get(c).getActual();
                        if (val < 1 || val > 9 || seen[val]) return false;
                        seen[val] = true;
                    }
                }
            }
        }

        return true;
    }

    public List<List<Space>> getSpaces() {
        return board.getSpaces();
    }
}