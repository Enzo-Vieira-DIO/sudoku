package br.com.dio.model;

public final class Space {
    private final int actual;
    private final boolean fixed;

    public Space(int actual, boolean fixed) {
        this.actual = actual;
        this.fixed = fixed;
    }

    public int getActual() {
        return actual;
    }

    public boolean isFixed() {
        return fixed;
    }
}