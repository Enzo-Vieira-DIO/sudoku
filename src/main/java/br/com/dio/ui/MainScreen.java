package br.com.dio.ui;

import br.com.dio.input.NumberText;
import br.com.dio.model.Space;
import br.com.dio.service.BoardService;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainScreen extends JFrame {
    private final BoardService boardService;
    private JPanel mainPanel;

    public MainScreen(BoardService boardService) {
        this.boardService = boardService;
        initComponents();
    }

    private void initComponents() {
        setTitle("Sudoku");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600, 600);
        setLocationRelativeTo(null);

        mainPanel = new JPanel(new GridLayout(3, 3, 2, 2));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        generateSections();
        add(mainPanel);
    }

    private void generateSections() {
        List<List<Space>> spaces = boardService.getSpaces();

        for (int rowBlock = 0; rowBlock < 9; rowBlock += 3) {
            for (int colBlock = 0; colBlock < 9; colBlock += 3) {
                JPanel sectionPanel = generateSection(spaces, rowBlock, colBlock);
                mainPanel.add(sectionPanel);
            }
        }
    }

    private JPanel generateSection(List<List<Space>> spaces, int startRow, int startCol) {
        JPanel panel = new JPanel(new GridLayout(3, 3, 1, 1));
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        for (int r = startRow; r < startRow + 3; r++) {
            for (int c = startCol; c < startCol + 3; c++) {
                Space space = spaces.get(r).get(c);
                NumberText field = new NumberText();

                if (space.isFixed()) {
                    field.setText(String.valueOf(space.getActual()));
                    field.setEnabled(false);
                    field.setBackground(Color.LIGHT_GRAY);
                }

                panel.add(field);
            }
        }
        return panel;
    }
}