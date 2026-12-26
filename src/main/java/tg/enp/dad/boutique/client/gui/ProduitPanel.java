/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.MatteBorder;
import javax.swing.table.JTableHeader;
import tg.enp.dad.boutique.Produit;
import tg.enp.dad.boutique.client.rs.ProduitClient;

/**
 *
 * @author USER
 */
public class ProduitPanel extends PagePanel{
    private final ProduitClient service = ProduitClient.getInstance();
    private final ProduitTableModel modele = new ProduitTableModel();
    private final JTable table = new JTable(modele);
    private final JTextField libelle = new JTextField();
    private final JTextField prix = new JTextField();
    private final JLabel statut = new JLabel(" ");

    /** Produit sélectionné dans le tableau ; null = on crée un nouveau produit. */
    private Produit selection;

    public ProduitPanel() {
        super("Produits");
        JPanel contenu = new JPanel(new BorderLayout(0, 24));
        contenu.setOpaque(false);
        contenu.add(creerFormulaire(), BorderLayout.NORTH);
        contenu.add(creerTableau(), BorderLayout.CENTER);
        add(contenu, BorderLayout.CENTER);
        charger();
    }

    // ---------- construction de l'interface ----------

    private JPanel creerFormulaire() {
        JPanel champs = new JPanel(new GridBagLayout());
        champs.setOpaque(false);
        champs.setBorder(new EmptyBorder(16, 20, 16, 20));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 0, 6, 20);
        c.anchor = GridBagConstraints.WEST;

        ajouterLigne(champs, c, 0, "Libellé", libelle);
        ajouterLigne(champs, c, 1, "Prix unitaire", prix);
        c.gridx = 2;
        c.weightx = 1;
        champs.add(new JPanel() {{ setOpaque(false); }}, c);   // espace restant à droite

        JButton enregistrer = Theme.bouton("Enregistrer", Theme.VERT, Color.WHITE, Theme.VERT);
        JButton supprimer = Theme.bouton("Supprimer", Theme.ROUGE, Color.WHITE, Theme.ROUGE);
        JButton nettoyer = Theme.bouton("Nettoyer", Color.WHITE, Theme.TITRE, Theme.GRIS_BORDURE);
        enregistrer.addActionListener(e -> enregistrer());
        supprimer.addActionListener(e -> supprimer());
        nettoyer.addActionListener(e -> nettoyer());

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 12));
        actions.setOpaque(false);
        actions.setBorder(new MatteBorder(1, 0, 0, 0, Color.BLACK));
        actions.add(enregistrer);
        actions.add(supprimer);
        actions.add(nettoyer);

        JPanel boite = new JPanel(new BorderLayout());
        boite.setBackground(Theme.FOND_FORMULAIRE);
        boite.setBorder(new LineBorder(Color.BLACK, 1));
        boite.add(champs, BorderLayout.CENTER);
        boite.add(actions, BorderLayout.SOUTH);
        return boite;
    }

    private void ajouterLigne(JPanel panneau, GridBagConstraints c, int ligne, String texte, JTextField champ) {
        JLabel etiquette = new JLabel(texte);
        etiquette.setForeground(Theme.TITRE);
        etiquette.setFont(etiquette.getFont().deriveFont(15f));
        champ.setPreferredSize(new Dimension(260, 34));
        c.weightx = 0;
        c.gridy = ligne;
        c.gridx = 0;
        panneau.add(etiquette, c);
        c.gridx = 1;
        panneau.add(champ, c);
    }

    private JPanel creerTableau() {
        table.setRowHeight(28);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setFillsViewportHeight(true);
        table.setGridColor(Theme.GRIS_BORDURE);
        table.setShowVerticalLines(true);
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                synchroniserSelection();
            }
        });

        JTableHeader entete = table.getTableHeader();
        entete.setReorderingAllowed(false);
        entete.setBackground(Theme.ENTETE_TABLE);
        entete.setForeground(Theme.TITRE);
        entete.setFont(entete.getFont().deriveFont(Font.BOLD, 13f));
        entete.setPreferredSize(new Dimension(1, 36));

        JScrollPane defilement = new JScrollPane(table);
        defilement.setBorder(new LineBorder(Color.BLACK, 1));
        defilement.getViewport().setBackground(Color.WHITE);

        statut.setForeground(Theme.TITRE);

        JPanel panneau = new JPanel(new BorderLayout(0, 6));
        panneau.setOpaque(false);
        panneau.add(defilement, BorderLayout.CENTER);
        panneau.add(statut, BorderLayout.SOUTH);
        return panneau;
    }

    // ---------- actions ----------

    /** Recharge la liste depuis le service web. */
    public final void charger() {
        message("Chargement…", false);
        Async.run(service::lister,
                liste -> {
                    modele.setProduits(liste);
                    message(liste.size() + " produit(s)", false);
                },
                e -> message("Impossible de charger les produits : " + e.getMessage(), true));
    }

    private void enregistrer() {
        String lib = libelle.getText().trim();
        if (lib.isEmpty()) {
            erreur("Le libellé est obligatoire.");
            return;
        }
        double pu;
        try {
            pu = Double.parseDouble(prix.getText().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            erreur("Le prix unitaire doit être un nombre (ex. 1500 ou 99.50).");
            return;
        }
        if (pu < 0) {
            erreur("Le prix unitaire ne peut pas être négatif.");
            return;
        }

        boolean modification = selection != null;
        Produit p = modification ? selection : new Produit();
        p.setLibelle(lib);
        p.setPrixUnitaire(pu);

        Async.run(() -> {
                    if (modification) {
                        service.modifier(p);
                    } else {
                        service.ajouter(p);
                    }
                    return null;
                },
                v -> {
                    nettoyer();
                    charger();
                },
                this::echec);
    }

    private void supprimer() {
        if (selection == null) {
            erreur("Sélectionnez d'abord un produit dans le tableau.");
            return;
        }
        int choix = JOptionPane.showConfirmDialog(this,
                "Supprimer le produit « " + selection.getLibelle() + " » ?",
                "Confirmation", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (choix != JOptionPane.YES_OPTION) {
            return;
        }
        long id = selection.getId();
        Async.run(() -> {
                    service.supprimer(id);
                    return null;
                },
                v -> {
                    nettoyer();
                    charger();
                },
                this::echec);
    }

    private void nettoyer() {
        table.clearSelection();
        selection = null;
        libelle.setText("");
        prix.setText("");
        libelle.requestFocusInWindow();
    }

    private void synchroniserSelection() {
        int ligne = table.getSelectedRow();
        if (ligne < 0) {
            selection = null;
            return;
        }
        selection = modele.get(table.convertRowIndexToModel(ligne));
        libelle.setText(selection.getLibelle());
        prix.setText(String.valueOf(selection.getPrixUnitaire()));
    }

    // ---------- messages ----------

    private void message(String texte, boolean enErreur) {
        statut.setForeground(enErreur ? Theme.ROUGE : Theme.TITRE);
        statut.setText(texte);
    }

    private void erreur(String texte) {
        JOptionPane.showMessageDialog(this, texte, "Erreur", JOptionPane.ERROR_MESSAGE);
    }

    private void echec(Exception e) {
        erreur("Échec de la communication avec le service web :\n" + e.getMessage());
    }
}
