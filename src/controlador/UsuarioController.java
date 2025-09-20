package controlador;

import modelo.UsuarioDAO;
import modelo.Usuario;
import vista.UsuarioView;

import javax.swing.*;
import java.util.List;

public class UsuarioController {
    private final UsuarioDAO dao;
    private final UsuarioView view;

    public UsuarioController(UsuarioDAO dao, UsuarioView view) {
        this.dao = dao;
        this.view = view;
        initController();
        refreshTable();
    }

    private void initController() {
        view.getBtnCreate().addActionListener(e -> onCreate());
        view.getBtnUpdate().addActionListener(e -> onUpdate());
        view.getBtnDelete().addActionListener(e -> onDelete());
        view.getBtnClear().addActionListener(e -> view.clearForm());
        view.getBtnSearch().addActionListener(e -> onSearch());
        view.getTable().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) loadSelectedToForm();
        });
    }

    private void onCreate() {
        try {
            Usuario u = view.readForm();
            if (u.getNombre().isBlank() || u.getEmail().isBlank()) {
                JOptionPane.showMessageDialog(view, "Nombre y email son obligatorios");
                return;
            }
            dao.crearUsuario(u);
            refreshTable();
            view.clearForm();
            JOptionPane.showMessageDialog(view, "Usuario creado");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Error al crear usuario: " + ex.getMessage());
        }
    }

    private void onUpdate() {
        try {
            Usuario u = view.readForm();
            if (u.getId() == 0) {
                JOptionPane.showMessageDialog(view, "Seleccione un usuario para actualizar");
                return;
            }
            dao.actualizarUsuario(u);
            refreshTable();
            view.clearForm();
            JOptionPane.showMessageDialog(view, "Usuario actualizado");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Error al actualizar usuario: " + ex.getMessage());
        }
    }

    private void onDelete() {
        int id = view.getSelectedUserId();
        if (id == 0) {
            JOptionPane.showMessageDialog(view, "Seleccione un usuario para eliminar");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(view, "¿Eliminar usuario seleccionado?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            boolean ok = dao.eliminarUsuario(id);
            refreshTable();
            view.clearForm();
            if (ok) JOptionPane.showMessageDialog(view, "Usuario eliminado");
            else JOptionPane.showMessageDialog(view, "No se pudo eliminar");
        }
    }

    private void onSearch() {
        String q = view.getSearchText();
        List<Usuario> results = dao.search(q);
        view.setTableData(results);
    }

    private void loadSelectedToForm() {
        int id = view.getSelectedUserId();
        if (id == 0) return;
        Usuario opt = dao.obtenerUsuarioPorId(id);
        if(opt != null ){view.setFormFromUser(opt);}
    }

    private void refreshTable() {
        view.setTableData(dao.obtenerTodosLosUsuarios());
    }
}
