/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.gui;

import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

/**
 *
 * @author USER
 */
final class PlaceholderPanel extends PagePanel{
    PlaceholderPanel(String titre) {
        super(titre);
        JLabel message = new JLabel("Cette page sera disponible prochainement.", SwingConstants.CENTER);
        message.setForeground(Theme.TITRE);
        message.setFont(message.getFont().deriveFont(16f));
        add(message, BorderLayout.CENTER);
    }
}
