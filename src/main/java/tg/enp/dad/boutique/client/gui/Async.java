/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.gui;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;
import javax.swing.SwingWorker;

/**
 *
 * @author USER
 */
final class Async {
    private Async() { }

    static <T> void run(Callable<T> travail, Consumer<T> succes, Consumer<Exception> echec) {
        new SwingWorker<T, Void>() {
            @Override
            protected T doInBackground() throws Exception {
                return travail.call();
            }

            @Override
            protected void done() {
                try {
                    succes.accept(get());
                } catch (ExecutionException e) {
                    Throwable cause = e.getCause();
                    echec.accept(cause instanceof Exception ex ? ex : new Exception(cause));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }.execute();
    }
}
