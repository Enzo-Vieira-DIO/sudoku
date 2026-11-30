package br.com.dio.input;

import javax.swing.text.*;
import java.util.List;

public class NumberTextLimit extends PlainDocument {
    private static final List<String> NUMBERS = List.of("1","2","3","4","5","6","7","8","9");

    @Override
    public void insertString(int offs, String str, AttributeSet a) throws BadLocationException {
        if (str == null || !NUMBERS.contains(str)) return;
        if (getLength() + str.length() <= 1) {
            super.insertString(offs, str, a);
        }
    }
}