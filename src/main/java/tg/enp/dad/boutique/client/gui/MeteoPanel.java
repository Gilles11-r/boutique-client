/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;

/**
 *
 * @author USER
 */
final class MeteoPanel extends JPanel{
     private static final String VILLE = "Lomé";
    private static final String URL =
            "https://api.open-meteo.com/v1/forecast?latitude=6.13&longitude=1.22&current_weather=true";
    private static final Pattern
            TEMPERATURE = Pattern.compile("\"temperature\"\\s*:\\s*(-?\\d+(?:\\.\\d+)?)");
    private static final Pattern CODE = Pattern.compile("\"weathercode\"\\s*:\\s*(\\d+)");

    private final HttpClient http = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build();
    private final JLabel detail = new JLabel("Chargement…");

    MeteoPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Theme.METEO_FOND);
        setBorder(new CompoundBorder(new MatteBorder(0, 1, 0, 0, Color.BLACK), new EmptyBorder(12, 20, 12, 20)));
        setPreferredSize(new Dimension(300, 95));

        JLabel titre = new JLabel("Météo");
        titre.setFont(titre.getFont().deriveFont(Font.BOLD, 30f));
        titre.setForeground(Theme.METEO_TEXTE);
        detail.setFont(detail.getFont().deriveFont(13f));
        detail.setForeground(Theme.METEO_TEXTE);

        add(javax.swing.Box.createVerticalGlue());
        add(titre);
        add(detail);
        add(javax.swing.Box.createVerticalGlue());

        actualiser();
        new Timer(15 * 60 * 1000, e -> actualiser()).start();
    }

    private void actualiser() {
        Async.run(this::lireMeteo, detail::setText, e -> detail.setText("Météo indisponible"));
    }

    private String lireMeteo() throws IOException, InterruptedException {
        HttpRequest requete = HttpRequest.newBuilder(URI.create(URL)).timeout(Duration.ofSeconds(8)).GET().build();
        HttpResponse<String> reponse = http.send(requete, HttpResponse.BodyHandlers.ofString());
        if (reponse.statusCode() != 200) {
            throw new IOException("HTTP " + reponse.statusCode());
        }
        Matcher t = TEMPERATURE.matcher(reponse.body());
        Matcher c = CODE.matcher(reponse.body());
        if (!t.find() || !c.find()) {
            throw new IOException("Réponse inattendue");
        }
        return VILLE + " · " + t.group(1) + " °C · " + libelle(Integer.parseInt(c.group(1)));
    }

    private static String libelle(int code) {
        if (code == 0) return "Ciel dégagé";
        if (code <= 3) return "Nuageux";
        if (code == 45 || code == 48) return "Brouillard";
        if (code >= 51 && code <= 67) return "Pluie";
        if (code >= 71 && code <= 77) return "Neige";
        if (code >= 80 && code <= 82) return "Averses";
        if (code >= 95) return "Orage";
        return "Variable";
    }
}
