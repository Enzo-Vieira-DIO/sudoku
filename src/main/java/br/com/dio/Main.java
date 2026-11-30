package br.com.dio;

import br.com.dio.model.Board;
import br.com.dio.model.BoardTemplate;
import br.com.dio.model.Space;
import br.com.dio.service.BoardService;
import br.com.dio.ui.MainScreen;

import javax.swing.*;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static Board board;
    private static final int BOARD_LIMIT = 9;

    public static void main(String[] args) {
        if (args.length > 0) {
            initializeBoard(args);
        }

        if (isGuiMode(args)) {
            SwingUtilities.invokeLater(() -> {
                BoardService service = new BoardService(board);
                new MainScreen(service).setVisible(true);
            });
        } else {
            runTerminalMode();
        }
    }

    private static boolean isGuiMode(String[] args) {
        return Arrays.stream(args).anyMatch(arg -> arg.equals("--gui") || arg.equals("-g"));
    }

    private static void initializeBoard(String[] args) {
        List<int[]> positions = Arrays.stream(args)
                .map(arg -> arg.split(";"))
                .map(parts -> {
                    String[] coords = parts[0].split(",");
                    int value = Integer.parseInt(parts[1].split(",")[0]);
                    boolean fixed = Boolean.parseBoolean(parts[1].split(",")[1]);
                    return new int[]{
                            Integer.parseInt(coords[0]),
                            Integer.parseInt(coords[1]),
                            value,
                            fixed ? 1 : 0
                    };
                })
                .collect(Collectors.toList());

        List<List<Space>> spaces = new ArrayList<>();
        for (int i = 0; i < BOARD_LIMIT; i++) {
            spaces.add(new ArrayList<>());
            for (int j = 0; j < BOARD_LIMIT; j++) {
                spaces.get(i).add(new Space(0, false));
            }
        }

        for (int[] pos : positions) {
            if (pos[0] >= 0 && pos[0] < BOARD_LIMIT && pos[1] >= 0 && pos[1] < BOARD_LIMIT) {
                spaces.get(pos[0]).get(pos[1]) = new Space(pos[2], pos[3] == 1);
            }
        }

        board = new Board(spaces);
    }

    private static void runTerminalMode() {
        if (board == null) {
            System.out.println("Erro: Forneça os argumentos iniciais do jogo.");
            System.out.println("Formato: linha,coluna;valor,fixo (separados por espaço)");
            System.out.println("Exemplo: 0,0;4,true 1,0;7,false ...");
            return;
        }

        BoardService service = new BoardService(board);
        int option;

        do {
            showMenu();
            try {
                option = Integer.parseInt(scanner.nextLine());
                switch (option) {
                    case 1 -> startGame(service);
                    case 2 -> placeNumber(service);
                    case 3 -> removeNumber(service);
                    case 4 -> showGame(service);
                    case 5 -> checkStatus(service);
                    case 6 -> clearGame(service);
                    case 7 -> finishGame(service);
                    case 8 -> System.out.println("Saindo...");
                    default -> System.out.println("Opção inválida!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
                option = 0;
            }
        } while (option != 8);
    }

    private static void showMenu() {
        System.out.println("\n=== SUDOKU ===");
        System.out.println("1 - Iniciar novo jogo");
        System.out.println("2 - Colocar número");
        System.out.println("3 - Remover número");
        System.out.println("4 - Visualizar jogo");
        System.out.println("5 - Verificar status");
        System.out.println("6 - Limpar jogo");
        System.out.println("7 - Finalizar jogo");
        System.out.println("8 - Sair");
        System.out.print("Opção: ");
    }

    private static void startGame(BoardService service) {
        System.out.println("Jogo iniciado!");
        showGame(service);
    }

    private static void placeNumber(BoardService service) {
        System.out.print("Linha (0-8): ");
        int row = Integer.parseInt(scanner.nextLine());
        System.out.print("Coluna (0-8): ");
        int col = Integer.parseInt(scanner.nextLine());
        System.out.print("Valor (1-9): ");
        int value = Integer.parseInt(scanner.nextLine());

        if (isValidPosition(row, col) && value >= 1 && value <= 9) {
            service.placeNumber(row, col, value);
            System.out.println("Número colocado!");
        } else {
            System.out.println("Posição ou valor inválido!");
        }
    }

    private static void removeNumber(BoardService service) {
        System.out.print("Linha (0-8): ");
        int row = Integer.parseInt(scanner.nextLine());
        System.out.print("Coluna (0-8): ");
        int col = Integer.parseInt(scanner.nextLine());

        if (isValidPosition(row, col)) {
            service.removeNumber(row, col);
            System.out.println("Número removido!");
        } else {
            System.out.println("Posição inválida!");
        }
    }

    private static void showGame(BoardService service) {
        List<List<Space>> spaces = service.getSpaces();
        if (spaces == null || spaces.isEmpty()) {
            System.out.println("Jogo não iniciado!");
            return;
        }

        Object[] game = new Object[81];
        int index = 0;
        for (int row = 0; row < BOARD_LIMIT; row++) {
            for (int col = 0; col < BOARD_LIMIT; col++) {
                Space space = spaces.get(row).get(col);
                if (space.isFixed()) {
                    game[index] = space.getActual();
                } else {
                    game[index] = space.getActual() == 0 ? " " : space.getActual();
                }
                index++;
            }
        }

        System.out.printf(BoardTemplate.BOARD_TEMPLATE, game);
    }

    private static void checkStatus(BoardService service) {
        if (service.isGameFinished()) {
            System.out.println("Parabéns! Jogo completo e válido!");
        } else {
            System.out.println("Jogo em andamento...");
        }
    }

    private static void clearGame(BoardService service) {
        List<List<Space>> spaces = service.getSpaces();
        for (int row = 0; row < BOARD_LIMIT; row++) {
            for (int col = 0; col < BOARD_LIMIT; col++) {
                Space space = spaces.get(row).get(col);
                if (!space.isFixed()) {
                    spaces.get(row).set(col, new Space(0, false));
                }
            }
        }
        System.out.println("Jogo limpo! Apenas números fixos permanecem.");
    }

    private static void finishGame(BoardService service) {
        if (service.isGameFinished()) {
            System.out.println("Jogo finalizado com sucesso!");
        } else {
            System.out.println("Jogo incompleto ou inválido!");
        }
    }

    private static boolean isValidPosition(int row, int col) {
        return row >= 0 && row < BOARD_LIMIT && col >= 0 && col < BOARD_LIMIT;
    }
}