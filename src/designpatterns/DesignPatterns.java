/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package designpatterns;

import controller.ImpostoController;
import model.Pis;
import view.TelaPis;

/**
 *
 * @author Ggmerda
 */
public class DesignPatterns {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Pis model  = new Pis();
        TelaPis tela = new TelaPis();
        model.addObserver(tela);

        ImpostoController controller = new ImpostoController(model, tela);
        tela.addController(controller);
        tela.setVisible(true);


    }
    
}
