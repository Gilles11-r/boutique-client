/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.gui;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import tg.enp.dad.boutique.Produit;

/**
 *
 * @author USER
 */
final class ProduitTableModel extends AbstractTableModel{
    private static final String[] COLONNES = {"Libellé", "Prix unitaire", "Date de péremption", "Catégorie"};
    private List<Produit> produits = new ArrayList<>();

    void setProduits(List<Produit> liste) {
        this.produits = new ArrayList<>(liste);
        fireTableDataChanged();
    }

    Produit get(int ligne) {
        return produits.get(ligne);
    }

    @Override
    public int getRowCount() {
        return produits.size();
    }

    @Override
    public int getColumnCount() {
        return COLONNES.length;
    }

    @Override
    public String getColumnName(int colonne) {
        return COLONNES[colonne];
    }

    @Override
    public Object getValueAt(int ligne, int colonne) {
        Produit p = produits.get(ligne);
        return switch (colonne) {
            case 0 -> p.getLibelle();
            case 1 -> p.getPrixUnitaire();
            case 2 -> p.getDatePeremption();
            case 3 -> p.getCategorie();
            default -> null;
        };
    }
}
