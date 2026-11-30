package br.com.dio.input;

import javax.swing.*;
import java.awt.*;

public class NumberText extends JTextField {
    public NumberText() {
        setDocument(new NumberTextLimit());
        setHorizontalAlignment(CENTER);
        setFont(new Font("SansSerif", Font.BOLD, 24));
    }
}