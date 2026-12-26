/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.gui;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

/**
 *
 * @author USER
 */
public class Theme {
    static final Color MENU = new Color(0x1F3B4D);
    static final Color MENU_TEXTE = new Color(0xD6E0EA);
    static final Color FOND_PAGE = new Color(0xF5F6FB);
    static final Color FOND_FORMULAIRE = new Color(0xEFEDFF);
    static final Color TITRE = new Color(0x1B2547);
    static final Color VERT = new Color(0x1B7010);
    static final Color ROUGE = new Color(0xF20000);
    static final Color GRIS_BORDURE = new Color(0xD8D8E6);
    static final Color ENTETE_TABLE = new Color(0xEDF1F8);
    static final Color METEO_FOND = new Color(0xE3F4EC);
    static final Color METEO_TEXTE = new Color(0x1A5C4C);

    private Theme() { }

    static JButton bouton(String texte, Color fond, Color police, Color bordure) {
        JButton b = new JButton(texte);
        b.setBackground(fond);
        b.setForeground(police);
        b.setFont(b.getFont().deriveFont(Font.BOLD, 14f));
        b.setFocusPainted(false);
        b.setContentAreaFilled(false);
        b.setOpaque(true);
        b.setBorder(new CompoundBorder(new LineBorder(bordure, 1), new EmptyBorder(10, 28, 10, 28)));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }
}
