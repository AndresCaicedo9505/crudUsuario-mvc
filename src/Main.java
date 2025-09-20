import controlador.UsuarioController;
import modelo.UsuarioDAO;
import vista.UsuarioView;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UsuarioDAO dao = new UsuarioDAO();
            UsuarioView view = new UsuarioView();
            new UsuarioController(dao, view);
            view.setVisible(true);
        });
    }
}

