/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

/**
 *
 * @author USER
 */
public class PagePanel extends JPanel{
    protected PagePanel(String titre) {
        super(new BorderLayout(0, 24));
        setBackground(Theme.FOND_PAGE);
        setBorder(new EmptyBorder(24, 24, 24, 24));

        JLabel libelle = new JLabel(titre);
        libelle.setFont(libelle.getFont().deriveFont(Font.BOLD, 34f));
        libelle.setForeground(Theme.TITRE);

        JPanel trait = new JPanel();
        trait.setBackground(Color.BLACK);
        trait.setPreferredSize(new Dimension(1, 3));

        JPanel entete = new JPanel(new BorderLayout(0, 10));
        entete.setOpaque(false);
        entete.add(libelle, BorderLayout.NORTH);
        entete.add(trait, BorderLayout.SOUTH);
        add(entete, BorderLayout.NORTH);
    }
}
