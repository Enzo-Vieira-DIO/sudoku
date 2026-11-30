package br.com.dio.model;

public final class BoardTemplate {
    private BoardTemplate() {}

    public static final int INDEX_0 = 0;
    public static final int INDEX_1 = 1;
    public static final int INDEX_2 = 2;
    public static final int INDEX_3 = 3;
    public static final int INDEX_4 = 4;
    public static final int INDEX_5 = 5;
    public static final int INDEX_6 = 6;
    public static final int INDEX_7 = 7;
    public static final int INDEX_8 = 8;

    public static final String BOARD_TEMPLATE =
        " %s %s %s | %s %s %s | %s %s %s \n" +
        " %s %s %s | %s %s %s | %s %s %s \n" +
        " %s %s %s | %s %s %s | %s %s %s \n" +
        "-------+-------+-------\n" +
        " %s %s %s | %s %s %s | %s %s %s \n" +
        " %s %s %s | %s %s %s | %s %s %s \n" +
        " %s %s %s | %s %s %s | %s %s %s \n" +
        "-------+-------+-------\n" +
        " %s %s %s | %s %s %s | %s %s %s \n" +
        " %s %s %s | %s %s %s | %s %s %s \n" +
        " %s %s %s | %s %s %s | %s %s %s \n";
}