/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.gui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ItemEvent;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JToggleButton;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;

/**
 *
 * @author USER
 */
public class MainFrame extends JFrame{
    private static final String[] PAGES = {"Produits", "Catégorie", "Clients", "Employés", "Achat"};

    private final CardLayout cartes = new CardLayout();
    private final JPanel contenu = new JPanel(cartes);

    public MainFrame() {
        super("Ma Boutique");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // une carte par rubrique ; seule « Produits » est développée pour l'instant
        contenu.add(new ProduitPanel(), PAGES[0]);
        for (int i = 1; i < PAGES.length; i++) {
            contenu.add(new PlaceholderPanel(PAGES[i]), PAGES[i]);
        }

        add(creerEntete(), BorderLayout.NORTH);
        add(creerMenu(), BorderLayout.WEST);
        add(contenu, BorderLayout.CENTER);

        setSize(1000, 720);
        setMinimumSize(new Dimension(820, 560));
        setLocationRelativeTo(null);
    }

    private JPanel creerEntete() {
        JLabel titre = new JLabel("Ma Boutique");
        titre.setFont(titre.getFont().deriveFont(Font.PLAIN, 42f));
        titre.setBorder(new EmptyBorder(0, 60, 0, 0));

        JPanel entete = new JPanel(new BorderLayout());
        entete.setBackground(Color.WHITE);
        entete.setBorder(new MatteBorder(0, 0, 1, 0, Color.BLACK));
        entete.add(titre, BorderLayout.CENTER);
        entete.add(new MeteoPanel(), BorderLayout.EAST);
        return entete;
    }

    private JPanel creerMenu() {
        JPanel menu = new JPanel();
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBackground(Theme.MENU);
        menu.setPreferredSize(new Dimension(200, 0));
        menu.setBorder(new EmptyBorder(4, 0, 0, 0));

        ButtonGroup groupe = new ButtonGroup();
        JToggleButton premier = null;
        for (String page : PAGES) {
            JToggleButton b = creerEntreeMenu(page);
            groupe.add(b);
            menu.add(b);
            if (premier == null) {
                premier = b;
            }
        }
        premier.setSelected(true);
        return menu;
    }

    private JToggleButton creerEntreeMenu(String page) {
        JToggleButton b = new JToggleButton(page);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setFocusPainted(false);
        b.setContentAreaFilled(false);
        b.setOpaque(true);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setAlignmentX(LEFT_ALIGNMENT);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        styler(b);
        b.addItemListener(e -> {
            styler(b);
            if (e.getStateChange() == ItemEvent.SELECTED) {
                cartes.show(contenu, page);
            }
        });
        return b;
    }

    /** Sélectionné : fond blanc, texte noir gras, barre noire à gauche (comme sur la maquette). */
    private static void styler(JToggleButton b) {
        boolean actif = b.isSelected();
        b.setBackground(actif ? Color.WHITE : Theme.MENU);
        b.setForeground(actif ? Color.BLACK : Theme.MENU_TEXTE);
        b.setFont(b.getFont().deriveFont(actif ? Font.BOLD : Font.PLAIN, 14f));
        b.setBorder(new CompoundBorder(
                BorderFactory.createMatteBorder(0, 4, 0, 0, actif ? Color.BLACK : Theme.MENU),
                new EmptyBorder(14, 22, 14, 14)));
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {
            // on garde le look par défaut
        }
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
