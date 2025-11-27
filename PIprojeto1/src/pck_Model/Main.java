
package pck_Model;

import pck_View.LoginView;

public class Main {
  
    public static void main(String[] args) {
        
        // Cria a "instância" da tela
        LoginView tela = new LoginView();
        
        // Este comando centraliza a janela no meio do monitor (opcional, mas fica chique)
        tela.setLocationRelativeTo(null);
        
        // O comando MÁGICO que faz ela aparecer
        tela.setVisible(true);
    }
}

