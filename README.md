# Sudoku Game - DIO Formação Java Fundamentals

Projeto do módulo "Programação Orientada Objetos e Estruturas de Dados com Java" - Aulas 50-57.

## Estrutura
```
sudoku/
├── pom.xml                          # Maven build
├── README.md
└── src/
    └── main/
        └── java/
            └── br/
                └── com/
                    └── dio/
                        ├── Main.java              # Entry point (CLI + GUI)
                        ├── model/
                        │   ├── Space.java         # Celula (actual, fixed)
                        │   ├── Board.java         # Wrapper List<List<Space>>
                        │   └── BoardTemplate.java # Constants + template string
                        ├── service/
                        │   └── BoardService.java  # Game logic + validation
                        ├── input/
                        │   ├── NumberTextLimit.java  # PlainDocument 1-9
                        │   └── NumberText.java       # JTextField customizado
                        └── ui/
                            └── MainScreen.java    # JFrame 3x3 sections
```

## Build & Run
```bash
# Compilar
mvn clean compile

# Executar terminal
java -cp target/classes br.com.dio.Main "0,0;4,true 1,0;7,false 2,0;2,true ..."

# Executar GUI
java -cp target/classes br.com.dio.Main "0,0;4,true 1,0;7,false" --gui
```

## Formato dos Argumentos
`linha,coluna;valor,fixo` separados por espaço
- linha/coluna: 0-8
- valor: 1-9
- fixo: true/false

Exemplo:
```
0,0;4,true  0,1;0,false  0,2;0,false  ...
```

## Aulas DIO (Módulo Sudoku)
| Aula | Título |
|------|--------|
| 50 | Projeto de Jogo do Sudoku |
| 51 | Esboçando Solução |
| 52 | Preparando o Ambiente do Projeto |
| 53 | Consumindo o Projeto |
| 54 | Construindo o CurrentGame |
| 55 | Adicionando Requisitos Adicionais e Explorando a Interface Gráfica |
| 56 | Construindo os Componentes do Projeto |
| 57 | Ajustando Detalhes Finais e Concluindo o Projeto |